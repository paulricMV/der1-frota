<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="java.util.List"%>
<%@ page import="br.com.der1.frota.model.Movimentacao"%>
<!DOCTYPE html>
<html lang="pt-BR">
<head>
<meta charset="UTF-8">
<title>Movimentações - DER1 Frota</title>
<style>
    table {
        border-collapse: collapse;
    }
    th, td {
        border: 1px solid #333;
        padding: 6px;
    }
</style>
</head>
<body>
    <h1>Movimentações de Veículos</h1>
    
    <%
    Object sucessoAttr = request.getAttribute("sucessoMovimentacao");
    Object erroAttr = request.getAttribute("erroMovimentacao");
    String sucessoMsg = sucessoAttr != null ? sucessoAttr.toString() : null;
    String erroMsg = erroAttr != null ? erroAttr.toString() : null;

    if (sucessoMsg != null && !sucessoMsg.isBlank()) {
%>
    <p style="color: green;"><%= sucessoMsg %></p>
<%
    }
    if (erroMsg != null && !erroMsg.isBlank()) {
%>
    <p style="color: #b00020;"><%= erroMsg %></p>
<%
    }
%>
    
    
    <p>
    <a href="<%= request.getContextPath() %>/movimentacao/saida">Voltar para saída de veículo</a>
</p>

        <%
        String statusFiltro = (String) request.getAttribute("statusFiltro");
        if (statusFiltro == null || statusFiltro.isBlank()) {
            statusFiltro = "TODAS";
        }
    %>
    <div style="margin: 12px 0;">
        <a href="<%= request.getContextPath() %>/movimentacao/saida?acao=listar&status=TODAS">Todas</a> |
        <a href="<%= request.getContextPath() %>/movimentacao/saida?acao=listar&status=ABERTA">Abertas</a> |
        <a href="<%= request.getContextPath() %>/movimentacao/saida?acao=listar&status=FINALIZADA">Finalizadas</a>
        <span>(Filtro atual: <strong><%= statusFiltro %></strong>)</span>
    </div>
    






    <%
    List<Movimentacao> lista = (List<Movimentacao>) request.getAttribute("movimentacoes");
    if (lista != null && !lista.isEmpty()) {
    %>
        <table>
            <thead>
                <tr>
                    <th>ID</th>
                    <th>Veículo ID</th>
                    <th>Colaborador ID</th>
                    <th>Status</th>
                    <th>KM Saída</th>
                    <th>KM Retorno</th>
                    <th>Data Saída</th>
                    <th>Data Retorno</th>
                    <th>Ação</th>
                </tr>
            </thead>
            <tbody>
            <%
            for (Movimentacao m : lista) {
            %>
                <tr>
                    <td><%= m.getId() %></td>
                    <td><%= m.getVeiculoId() %></td>
                    <td><%= m.getColaboradorId() %></td>
                    <td><%= m.getStatus() %></td>
                    <td><%= m.getKmSaida() %></td>
                    <td><%= m.getKmRetorno() != null ? m.getKmRetorno() : "—" %></td>
                    <td><%= m.getDataSaida() %></td>
                    <td><%= m.getDataRetorno() != null ? m.getDataRetorno() : "Em aberto" %></td>
                    <td>
    <% if ("ABERTA".equals(m.getStatus())) { %>
        <a href="<%= request.getContextPath() %>/movimentacao/saida?acao=retorno&id=<%= m.getId() %>">Registrar retorno</a>
    <% } else { %>
        —
    <% } %>
</td>
                    
                </tr>
            <%
            }
            %>
            </tbody>
        </table>
    <%
    } else {
    %>
        <p>Nenhuma movimentação encontrada.</p>
    <%
    }
    %>
</body>
</html>
