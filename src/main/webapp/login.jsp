<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>DER1 Frota - Login</title>
<link rel="stylesheet" href="<%= request.getContextPath() %>/css/login.css">
</head>
<body>
   <div class="login-box">
   <h2>Acesso ao Sistema - DER1 Frota</h2>
   
   <%
   String erro = (String) request.getAttribute("erro");
   if (erro != null) {
   %>
   
    <p class="mensagem-erro"><%= erro %></p>
   <%    
   }
   %>
   <form action="<%= request.getContextPath() %>/login" method="post">
   <div class="campo">
      <label for="login">Login:</label>
      <input type="text" id="login" name="login" required>
   </div>
   <div class="campo  "> 
       <label for="senha">Senha:</label>
       <input type="password" id="senha" name="senha" required>
   </div>
   <button type="submit" class="btn-entrar">Entrar</button>
   </form>
  </div>
</body>
</html>