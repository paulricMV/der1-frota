package br.com.der1.frota.controller;

import java.io.IOException;
import java.util.List;

import br.com.der1.frota.dao.MovimentacaoDAO;
import br.com.der1.frota.model.Colaborador;
import br.com.der1.frota.model.Movimentacao;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/movimentacao/saida")
public class MovimentacaoServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        Colaborador usuarioLogado = (session != null)
                ? (Colaborador) session.getAttribute("usuarioLogado")
                : null;

        if (usuarioLogado == null) {
            response.sendRedirect(request.getContextPath() + "/login.jsp");
            return;
        }
        
        boolean isAdmin = usuarioLogado.getPerfil() != null
                && "ADMIN".equalsIgnoreCase(usuarioLogado.getPerfil().trim());

        String acao = request.getParameter("acao");
        MovimentacaoDAO dao = new MovimentacaoDAO();

        if ("listar".equals(acao)) {
            String status = request.getParameter("status");
            if (status == null || status.trim().isEmpty()) {
                status = "TODAS";
            } else {
                status = status.trim().toUpperCase();
            }

            List<Movimentacao> lista = isAdmin
                    ? dao.listarMovimentacao(status)
                    : dao.listarMovimentacaoPorColaborador(status, usuarioLogado.getId());

            if ("1".equals(request.getParameter("sucessoRetorno"))) {
                request.setAttribute("sucessoMovimentacao", "Retorno registrado com sucesso.");
            }

            request.setAttribute("movimentacoes", lista);
            request.setAttribute("statusFiltro", status);
            request.getRequestDispatcher("/WEB-INF/jsp/movimentacoes.jsp").forward(request, response);
            return;
        }

        if ("retorno".equals(acao)) {
            String idParam = request.getParameter("id");
            if (idParam == null || idParam.isBlank()) {
                request.setAttribute("erroMovimentacao", "Informe o ID da movimentação para registrar o retorno.");
                carregarListagem(request, dao, "ABERTA", usuarioLogado, isAdmin);
                request.getRequestDispatcher("/WEB-INF/jsp/movimentacoes.jsp").forward(request, response);
                return;
            }

            try {
                int id = Integer.parseInt(idParam.trim());
                Movimentacao mov = dao.buscarPorId(id);

                if (mov == null) {
                    request.setAttribute("erroMovimentacao", "Movimentação #" + id + " não encontrada.");
                    carregarListagem(request, dao, "ABERTA", usuarioLogado, isAdmin);
                    request.getRequestDispatcher("/WEB-INF/jsp/movimentacoes.jsp").forward(request, response);
                    return;
                }
                
                if (!isAdmin && mov.getColaboradorId() != usuarioLogado.getId()) {
                    request.setAttribute("erroMovimentacao",
                            "Você não tem permissão para registrar o retorno da movimentação #" + id + ".");
                    carregarListagem(request, dao, "ABERTA", usuarioLogado, isAdmin);
                    request.getRequestDispatcher("/WEB-INF/jsp/movimentacoes.jsp").forward(request, response);
                    return;
                }
                
                

                if (!"ABERTA".equals(mov.getStatus())) {
                    request.setAttribute("erroMovimentacao", "A movimentação #" + id + " já foi finalizada.");
                    carregarListagem(request, dao, "TODAS",  usuarioLogado, isAdmin);
                    request.getRequestDispatcher("/WEB-INF/jsp/movimentacoes.jsp").forward(request, response);
                    return;
                }

                request.setAttribute("movimentacao", mov);
                request.getRequestDispatcher("/WEB-INF/jsp/retorno-veiculo.jsp").forward(request, response);
                return;

            } catch (NumberFormatException e) {
                request.setAttribute("erroMovimentacao", "ID de movimentação inválido.");
                carregarListagem(request, dao, "ABERTA", usuarioLogado, isAdmin);
                request.getRequestDispatcher("/WEB-INF/jsp/movimentacoes.jsp").forward(request, response);
                return;
            }
        }

        request.getRequestDispatcher("/WEB-INF/jsp/saida-veiculo.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        HttpSession session = request.getSession(false);
        Colaborador usuarioLogado = (session != null) ? (Colaborador) session.getAttribute("usuarioLogado") : null;

        if (usuarioLogado == null) {
            response.sendRedirect(request.getContextPath() + "/login.jsp");
            return;
        }
        
        boolean isAdmin = usuarioLogado.getPerfil() != null
                && "ADMIN".equalsIgnoreCase(usuarioLogado.getPerfil().trim());


        String acao = request.getParameter("acao");
        MovimentacaoDAO dao = new MovimentacaoDAO();

        if ("retorno".equals(acao)) {
            processarRetorno(request, response, dao, usuarioLogado, isAdmin);
            return;
        }

        try {
          
            int veiculoId = Integer.parseInt(request.getParameter("veiculoId"));
            int kmSaida = Integer.parseInt(request.getParameter("kmSaida"));

            int colaboradorId;
            if (isAdmin) {
                colaboradorId = Integer.parseInt(request.getParameter("colaboradorId"));
            } else {
                colaboradorId = usuarioLogado.getId();
            }
            
            String finalidade = request.getParameter("finalidade");
            String observacao = request.getParameter("observacao");

            if (finalidade == null || finalidade.trim().isEmpty() || kmSaida < 0) {
                request.setAttribute("erro", "Informe uma finalidade e uma quilometragem de saída válida.");
                request.getRequestDispatcher("/WEB-INF/jsp/saida-veiculo.jsp").forward(request, response);
                return;
            }



            

            Movimentacao mov = new Movimentacao();
            mov.setVeiculoId(veiculoId);
            mov.setColaboradorId(colaboradorId);
            mov.setAutorizadoPorId(usuarioLogado.getId());
            mov.setKmSaida(kmSaida);
            mov.setFinalidade(finalidade.trim());
            mov.setObservacao(observacao != null ? observacao.trim() : null);

            dao.registrarSaida(mov);

            response.sendRedirect(request.getContextPath() + "/movimentacao/saida?sucesso=1");

        } catch (NumberFormatException e) {
            request.setAttribute("erro", "Verifique os campos numéricos (veículo, colaborador ou km).");
            request.getRequestDispatcher("/WEB-INF/jsp/saida-veiculo.jsp").forward(request, response);
        } catch (RuntimeException e) {
            request.setAttribute("erro", e.getMessage());
            request.getRequestDispatcher("/WEB-INF/jsp/saida-veiculo.jsp").forward(request, response);
        }
    }

    private void processarRetorno(HttpServletRequest request, HttpServletResponse response,
            MovimentacaoDAO dao, Colaborador usuarioLogado, boolean isAdmin)
            throws ServletException, IOException {

        String idParam = request.getParameter("id");
        String kmParam = request.getParameter("kmRetorno");
        String observacao = request.getParameter("observacao");

        int id = 0;
        try {
            id = Integer.parseInt(idParam.trim());
            int kmRetorno = Integer.parseInt(kmParam.trim());

            Movimentacao mov = dao.buscarPorId(id);
            if (mov == null) {
                request.setAttribute("erroMovimentacao", "Movimentação #" + id + " não encontrada.");
                carregarListagem(request, dao, "ABERTA", usuarioLogado, isAdmin);
                request.getRequestDispatcher("/WEB-INF/jsp/movimentacoes.jsp").forward(request, response);
                return;
            }

            if (!isAdmin && mov.getColaboradorId() != usuarioLogado.getId()) {
                request.setAttribute("erroMovimentacao",
                        "Você não tem permissão para finalizar a movimentação #" + id + ".");
                carregarListagem(request, dao, "ABERTA", usuarioLogado, isAdmin);
                request.getRequestDispatcher("/WEB-INF/jsp/movimentacoes.jsp").forward(request, response);
                return;
            }

            dao.registrarRetorno(id, kmRetorno, observacao);

            response.sendRedirect(
                    request.getContextPath() + "/movimentacao/saida?acao=listar&status=ABERTA&sucessoRetorno=1");

        } catch (NumberFormatException e) {
            request.setAttribute("erroMovimentacao", "Informe um KM de retorno numérico válido.");
            if (id > 0) {
                request.setAttribute("movimentacao", dao.buscarPorId(id));
            }
            request.getRequestDispatcher("/WEB-INF/jsp/retorno-veiculo.jsp").forward(request, response);
        } catch (RuntimeException e) {
            request.setAttribute("erroMovimentacao", e.getMessage());
            if (id > 0) {
                request.setAttribute("movimentacao", dao.buscarPorId(id));
            }
            request.getRequestDispatcher("/WEB-INF/jsp/retorno-veiculo.jsp").forward(request, response);
        }
    }


    private void carregarListagem(HttpServletRequest request, MovimentacaoDAO dao,
            String statusPadrao, Colaborador usuarioLogado, boolean isAdmin) {
        String status = request.getParameter("status");
        if (status == null || status.isBlank()) {
            status = statusPadrao;
        } else {
            status = status.trim().toUpperCase();
        }

        List<Movimentacao> lista = isAdmin
                ? dao.listarMovimentacao(status)
                : dao.listarMovimentacaoPorColaborador(status, usuarioLogado.getId());

        request.setAttribute("movimentacoes", lista);
        request.setAttribute("statusFiltro", status);
    }

}

