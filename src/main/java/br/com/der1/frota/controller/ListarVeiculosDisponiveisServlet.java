package br.com.der1.frota.controller;

import java.io.IOException;

import br.com.der1.frota.dao.VeiculoDAO;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.util.List;
import br.com.der1.frota.dao.VeiculoDAO;
import br.com.der1.frota.model.Veiculo;


@WebServlet("/veiculos-disponiveis")
public class ListarVeiculosDisponiveisServlet extends HttpServlet {
      private static final long serialVersionUID = 1L;

      @Override
      protected void doGet (HttpServletRequest request, HttpServletResponse response) 
      throws ServletException, IOException { 
    	    
    	        VeiculoDAO dao = new VeiculoDAO();
    	        List<Veiculo> lista = dao.listarDisponiveis();
    	       
    	        request.setAttribute("veiculosDisponiveis", lista);
    	        
    	        RequestDispatcher dispatcher = request.getRequestDispatcher("/WEB-INF/jsp/veiculos-disponiveis.jsp");
    	        dispatcher.forward(request, response);
             

      }

}
