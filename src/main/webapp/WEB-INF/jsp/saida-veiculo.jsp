<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="br.com.der1.frota.model.Colaborador"%>   
<% 
    Colaborador  usuarioLogado = (Colaborador) session.getAttribute("usuarioLogado");
    if (usuarioLogado == null) {
    	response.sendRedirect(request.getContextPath() + "/login.jsp");
    	return;
    	}

    String erro = (String) request.getAttribute("erro");
    String sucesso = request.getParameter("sucesso");
 %>
<!DOCTYPE html>
<html lang="pt-BR">
<head>
<meta charset="UTF-8">
<meta charset="UTF-8">
<title>DER1 Frota — Registrar Saída</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 24px; max-width: 520px; }
        .campo { margin-bottom: 12px; }
        label { display: block; font-weight: bold; margin-bottom: 4px; }
        input, textarea { width: 100%; padding: 8px; box-sizing: border-box; }
        .erro { color: #991b1b; background: #fee2e2; padding: 10px; margin-bottom: 14px; }
        .sucesso { color: #166534; background: #dcfce7; padding: 10px; margin-bottom: 14px; }
        button { padding: 10px 16px; cursor: pointer; }
    </style>
</head>
<body>

    <h2>Registrar Saída de Veículo</h2>
    <p>Operador na sessão: <strong>ID <%= usuarioLogado.getId() %></strong></p>

    <% if (erro != null) { %>
        <div class="erro"><%= erro %></div>
    <% } %>

    <% if ("1".equals(sucesso)) { %>
        <div class="sucesso">Saída registrada com sucesso!</div>
    <% } %>

    <form action="<%= request.getContextPath() %>/movimentacao/saida" method="post">
        <div class="campo">
            <label for="veiculoId">ID do Veículo</label>
            <input type="number" id="veiculoId" name="veiculoId" required min="1">
        </div>

        <div class="campo">
            <label for="colaboradorId">ID do Colaborador (motorista)</label>
            <input type="number" id="colaboradorId" name="colaboradorId" required min="1">
        </div>

        <div class="campo">
            <label for="kmSaida">KM de Saída</label>
            <input type="number" id="kmSaida" name="kmSaida" required min="0">
        </div>

        <div class="campo">
            <label for="finalidade">Finalidade</label>
            <input type="text" id="finalidade" name="finalidade" maxlength="200" required>
        </div>

        <div class="campo">
            <label for="observacao">Observação (opcional)</label>
            <textarea id="observacao" name="observacao" rows="3"></textarea>
        </div>

        <button type="submit">Registrar Saída</button>
    </form>

    <p><a href="<%= request.getContextPath() %>/home.jsp">Voltar ao início</a></p>

</body>
</html>







