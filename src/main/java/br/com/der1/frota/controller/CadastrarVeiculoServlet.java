package br.com.der1.frota.controller;

import java.io.IOException;
import java.sql.SQLException;
import br.com.der1.frota.dao.VeiculoDAO;
import br.com.der1.frota.model.Veiculo;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import br.com.der1.frota.dao.PlacaDuplicadaException;


@WebServlet("/cadastrar-veiculo")
public class CadastrarVeiculoServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        RequestDispatcher dispatcher = request.getRequestDispatcher("/WEB-INF/jsp/cadastrar-veiculo.jsp");
        dispatcher.forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        String placa = request.getParameter("placa");
        String marca = request.getParameter("marca");
        String modelo = request.getParameter("modelo");
        String kmStr = request.getParameter("kmAtual");
        String status = request.getParameter("status");

        if (placa == null || placa.trim().isEmpty()
                || marca == null || marca.trim().isEmpty()
                || modelo == null || modelo.trim().isEmpty()
                || status == null || status.trim().isEmpty()
                || kmStr == null || kmStr.trim().isEmpty()) {
            response.sendRedirect(request.getContextPath() + "/veiculos-disponiveis?erro=campos_obrigatorios");
            return;
        }

        int kmAtual;
        try {
            kmAtual = Integer.parseInt(kmStr.trim());
        } catch (NumberFormatException e) {
            response.sendRedirect(request.getContextPath() + "/veiculos-disponiveis?erro=formato_invalido");
            return;
        }

        if (kmAtual < 0) {
            response.sendRedirect(request.getContextPath() + "/veiculos-disponiveis?erro=km_negativo");
            return;
        }

        Veiculo novoVeiculo = new Veiculo();
        novoVeiculo.setPlaca(placa.trim().toUpperCase());
        novoVeiculo.setMarca(marca.trim());
        novoVeiculo.setModelo(modelo.trim());
        novoVeiculo.setKmAtual(kmAtual);
        novoVeiculo.setStatus(status.trim());

        VeiculoDAO dao = new VeiculoDAO();
        
    try {
        boolean inserido = dao.inserir(novoVeiculo);

        if (inserido) {
            response.sendRedirect(request.getContextPath() + "/veiculos-disponiveis?sucesso=cadastrado");
        } else {
            response.sendRedirect(request.getContextPath() + "/veiculos-disponiveis?erro=falha_cadastro");
        }
    } catch (PlacaDuplicadaException e) {
        response.sendRedirect(request.getContextPath() + "/veiculos-disponiveis?erro=placa_duplicada");
    } catch (SQLException e) {
        e.printStackTrace();
        response.sendRedirect(request.getContextPath() + "/veiculos-disponiveis?erro=falha_cadastro");
    }
      
 }
    
}
