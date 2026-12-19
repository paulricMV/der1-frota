package br.com.der1.frota.controller;

import java.io.IOException;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import br.com.der1.frota.dao.VeiculoDAO;
import br.com.der1.frota.model.Veiculo;

@WebServlet("/atualizar-veiculo")
public class AtualizarVeiculoServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        RequestDispatcher dispatcher = request.getRequestDispatcher("/WEB-INF/jsp/atualizar-veiculo.jsp");
        dispatcher.forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        try {
            int id = Integer.parseInt(request.getParameter("id"));
            String status = request.getParameter("status");
            int novoKm = Integer.parseInt(request.getParameter("kmAtual"));

            if (novoKm < 0) {
                response.sendRedirect(request.getContextPath() + "/veiculos-disponiveis?erro=km_negativo");
                return;
            }

            VeiculoDAO dao = new VeiculoDAO();
            Veiculo atual = dao.buscarPorId(id);

            if (atual == null) {
                response.sendRedirect(request.getContextPath() + "/veiculos-disponiveis?erro=nao_encontrado");
                return;
            }

            if (novoKm < atual.getKmAtual()) {
                response.sendRedirect(request.getContextPath() + "/veiculos-disponiveis?erro=km_menor");
                return;
            }

            boolean atualizou = dao.atualizarStatusEKm(id, status, novoKm);

            if (atualizou) {
                response.sendRedirect(request.getContextPath() + "/veiculos-disponiveis?sucesso=1");
            } else {
                response.sendRedirect(request.getContextPath() + "/veiculos-disponiveis?erro=falha_update");
            }

        } catch (NumberFormatException e) {
            response.sendRedirect(request.getContextPath() + "/veiculos-disponiveis?erro=formato_invalido");
        }
    }
}