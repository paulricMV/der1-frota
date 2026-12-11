package br.com.der1.frota.web.servlet;

import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.annotation.WebServlet;

import java.io.IOException;

import br.com.der1.frota.dao.ColaboradorDAO;
import br.com.der1.frota.model.Colaborador;
import jakarta.servlet.*;
import jakarta.servlet.http.*;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {
   
	 private static final long serialVersionUID = 1L;
	 @Override
	 protected void doPost(HttpServletRequest request, HttpServletResponse response)
	           throws ServletException, IOException {
		 
		 request.setCharacterEncoding("UTF-8");
		 
		 String login = request.getParameter("login");
		 String senha = request.getParameter("senha");
		 
		 ColaboradorDAO dao = new ColaboradorDAO();
		 Colaborador colaborador = dao.autenticar(login, senha);
		 
		 if (colaborador != null) {
			 HttpSession sessao = request.getSession();
			 sessao.setAttribute("usuarioLogado", colaborador);
			 response.sendRedirect(request.getContextPath() + "/home.jsp");
			 } else {
			  request.setAttribute("erro", "Usuário ou senha inválidos.");
			  request.getRequestDispatcher("/login.jsp").forward(request, response);
			 }
		 
		 
		 
		 
		 
	 }
	 
	 
}
