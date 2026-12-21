<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    
 <%@ page import="br.com.der1.frota.model.Colaborador"%>
 <%  
 
     //1. Proteção de sessão (impede acesso direto sem login)
     Colaborador usuario = (Colaborador) session.getAttribute("usuarioLogado");
     if (usuario == null) {
    	 response.sendRedirect(request.getContextPath() + "/login.jsp");
     return;
     }
     
     
     //2. Identifica se o perfil é ADMIN
     boolean isAdmin = usuario.getPerfil() != null
         && "ADMIN".equalsIgnoreCase(usuario.getPerfil().trim());
 %>   
       
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>DER1 Frota - Início</title>
<link rel="stylesheet" href="<%= request.getContextPath() %>/css/home.css">
</head>
<body>

   <div class="home-container">
    <div class="topo">
    <h2>DER1 Frota - Painel Principal</h2>
    <p>Colaborador: <strong><%= usuario.getNome() %></strong> | Perfil: <strong><%= usuario.getPerfil() %></strong></p>
    </div>
    
    <hr>
         <!-- Conteúdo específico por perfil -->
    <% if (isAdmin) { %> 
    
         <h3>Painel Administrativo</h3>
         <p>Você tem acesso completo à gestão do sistema:</p>
         <ul class="menu-acoes">
            <li><a href="<%= request.getContextPath() %>/veiculos-disponiveis">Consultar Veículos Disponíveis</a></li>
            <li><a href="<%= request.getContextPath() %>/cadastrar-veiculo">Cadastrar Novo Veículo</a></li>
            <li><a href="<%= request.getContextPath() %>/atualizar-veiculo">Atualizar Status e Quilometragem</a></li>
            <li>Gerenciar Colaboradores (em breve)</li>
            <li>Gerenciar Setores (em breve)</li>
            <li>Relatório Geral de Movimentações (em breve)</li>
         </ul>
    
      <% } else { %>
    	  
    	 <h3>Painel do Colaborador</h3>
    	 <p>Selecione uma ação operacional:</p>
    	 <ul class="menu-acoes">
    	    <li><a href="<%= request.getContextPath() %>/veiculos-disponiveis">Consultar Veículos Disponíveis</a></li>
    	    <li>Registrar Saída / Retorno de Veículos (em breve)</li>
    	    <li>Minhas Movimentações (em breve)</li>
    	 </ul>  
    	  
     <% } %>
     
   
    
    <hr>
    <p><a class="btn-sair" href="<%= request.getContextPath() %>/logout">Sair</a></p>
    
   </div> 
</body>
</html>