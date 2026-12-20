<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" isErrorPage="true" %>
<!DOCTYPE html>
<html lang="pt-BR">
<head>
    <meta charset="UTF-8">
    <title>Acesso negado - DER1 Frota</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/login.css">
</head>
<body>
    <main>
        <h1>403 - Acesso negado</h1>
        <p>Seu perfil não tem permissão para acessar esta funcionalidade.</p>
        <p>
            <a href="${pageContext.request.contextPath}/veiculos-disponiveis">Voltar para veículos disponíveis</a>
            |
            <a href="${pageContext.request.contextPath}/logout">Sair</a>
        </p>
    </main>
</body>
</html>
