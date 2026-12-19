package br.com.der1.frota.controller;

import java.io.IOException;
import java.sql.SQLException;

import br.com.der1.frota.dao.VeiculoDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class ExcluirVeiculoServlet
 */
@WebServlet("/ExcluirVeiculoServlet")
public class ExcluirVeiculoServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	public ExcluirVeiculoServlet() {
		super();
	}

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		response.sendRedirect(request.getContextPath() + "/veiculos-disponiveis");
	}

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		request.setCharacterEncoding("UTF-8");
		String idParam = request.getParameter("id");

		if (idParam == null || idParam.isBlank()) {
			response.sendRedirect(request.getContextPath() + "/veiculos-disponiveis?erro=id_invalido");
			return;
		}

		try {
			int id = Integer.parseInt(idParam.trim());

			VeiculoDAO dao = new VeiculoDAO();
			boolean excluido = dao.excluir(id);

			if (excluido) {
				response.sendRedirect(request.getContextPath() + "/veiculos-disponiveis?sucesso=excluido");
			} else {
				response.sendRedirect(request.getContextPath() + "/veiculos-disponiveis?erro=nao_encontrado");
			}

		} catch (NumberFormatException e) {
			response.sendRedirect(request.getContextPath() + "/veiculos-disponiveis?erro=id_invalido");
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
}
