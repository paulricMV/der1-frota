<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="br.com.der1.frota.model.Movimentacao"%>
<!DOCTYPE html>
<html lang="pt-BR">
<head>
<meta charset="UTF-8">
<title>Registrar Retorno - DER1 Frota</title>
<style>
    body {
        font-family: Arial, sans-serif;
        margin: 24px;
    }
    .campo {
        margin-bottom: 12px;
    }
    label {
        display: block;
        font-weight: bold;
        margin-bottom: 4px;
    }
    input[type="number"], textarea {
        width: 320px;
        padding: 6px;
    }
    .erro {
        color: #b00020;
        background: #fdecea;
        border: 1px solid #f5c2c7;
        padding: 8px 12px;
        margin-bottom: 16px;
        max-width: 420px;
    }
    .resumo {
        background: #f6f8fa;
        border: 1px solid #d0d7de;
        padding: 12px;
        margin-bottom: 16px;
        max-width: 420px;
    }
    .acoes {
        margin-top: 16px;
    }
</style>
</head>
<body>
    <h1>Registrar Retorno de Veículo</h1>

    <p>
        <a href="<%= request.getContextPath() %>/movimentacao/saida?acao=listar">Voltar para movimentações</a>
    </p>

    <%
    String erroMovimentacao = (String) request.getAttribute("erroMovimentacao");
    if (erroMovimentacao != null && !erroMovimentacao.isBlank()) {
    %>
        <div class="erro"><%= erroMovimentacao %></div>
    <%
    }

    Movimentacao mov = (Movimentacao) request.getAttribute("movimentacao");
    if (mov != null) {
    %>
        <div class="resumo">
            <p><strong>Movimentação:</strong> #<%= mov.getId() %></p>
            <p><strong>Veículo ID:</strong> <%= mov.getVeiculoId() %></p>
            <p><strong>Colaborador ID:</strong> <%= mov.getColaboradorId() %></p>
            <p><strong>Status:</strong> <%= mov.getStatus() %></p>
            <p><strong>KM de Saída:</strong> <%= mov.getKmSaida() %></p>
            <p><strong>Data de Saída:</strong> <%= mov.getDataSaida() %></p>
        </div>

     <form action="<%= request.getContextPath() %>/movimentacao/saida" method="post" onsubmit="return confirmarKm();">
       <input type="hidden" name="acao" value="retorno">
            <input type="hidden" name="id" value="<%= mov.getId() %>">

            <div class="campo">
                <label for="kmRetorno">KM de Retorno (mínimo: <%= mov.getKmSaida() %>)</label>
                <input type="number"
                       id="kmRetorno"
                       name="kmRetorno"
                       min="<%= mov.getKmSaida() %>"
                       value="<%= mov.getKmSaida() %>"
                       required>
            </div>

            <div class="campo">
                <label for="observacao">Observação</label>
                <textarea id="observacao" name="observacao" rows="3" placeholder="Opcional"><%= mov.getObservacao() != null ? mov.getObservacao() : "" %></textarea>
            </div>

            <div class="acoes">
                <button type="submit">Confirmar Retorno</button>
            </div>
        </form>
        
        <script>
    function confirmarKm() {
        var kmSaida = <%= mov.getKmSaida() %>;
        var kmRetorno = Number(document.getElementById("kmRetorno").value);
        var diferenca = kmRetorno - kmSaida;

        if (diferenca > 2000) {
            return confirm(
                "Atenção: diferença de " + diferenca + " km " +
                "(saída: " + kmSaida + " -> retorno: " + kmRetorno + "). Confirmar mesmo?"
            );
        }
        return true;
    }
</script>
        
        
        
        
        
        
    <%
    } else {
    %>
        <p>Movimentação não encontrada.</p>
    <%
    }
    %>
</body>
</html>
