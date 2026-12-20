<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ page import="java.util.List"%>
<%@ page import="br.com.der1.frota.model.Veiculo"%>
<%@ page import="br.com.der1.frota.model.Colaborador"%>
<%
	Colaborador usuarioLogado = (Colaborador) session.getAttribute("usuarioLogado");
	boolean isAdmin = usuarioLogado != null
			&& usuarioLogado.getPerfil() != null
			&& "ADMIN".equalsIgnoreCase(usuarioLogado.getPerfil().trim());
%>
<!DOCTYPE html>
<html lang="pt-BR">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>DER1 Frota - Veículos Disponíveis</title>
<style>
* {
	box-sizing: border-box;
	font-family: Arial, Helvetica, sans-serif;
}

body {
	margin: 0;
	padding: 20px;
	background-color: #f4f6f9;
	color: #222;
}

.container {
	max-width: 1100px;
	margin: 0 auto;
}

h1 {
	margin-top: 0;
	font-size: 1.6rem;
}

.btn-link {
	display: inline-block;
	padding: 8px 14px;
	background-color: #1a73e8;
	color: #fff;
	text-decoration: none;
	border-radius: 5px;
	font-size: 0.9rem;
	font-weight: bold;
}

.btn-link:hover {
	background-color: #1557b0;
}

.btn-link-secundario {
	background-color: #fff;
	color: #1a73e8;
	border: 1px solid #1a73e8;
}

.btn-link-secundario:hover {
	background-color: #eef4fc;
}

.alerta {
	padding: 12px 16px;
	border-radius: 6px;
	margin-bottom: 16px;
	font-weight: bold;
}

.alerta-sucesso {
	background-color: #e6f4ea;
	color: #137333;
	border: 1px solid #ceead6;
}

.alerta-erro {
	background-color: #fce8e6;
	color: #c5221f;
	border: 1px solid #f6aea9;
}

.tabela-wrapper {
	background: #fff;
	border-radius: 8px;
	box-shadow: 0 1px 4px rgba(0, 0, 0, 0.08);
	overflow-x: auto;
}

table {
	width: 100%;
	border-collapse: collapse;
	min-width: 600px;
}

th, td {
	padding: 12px 14px;
	text-align: left;
	border-bottom: 1px solid #e0e0e0;
}

th {
	background-color: #f1f3f4;
	font-weight: bold;
}

tr:hover {
	background-color: #f9fafb;
}
</style>
</head>
<body>
	<div class="container">

		<h1>Veículos Disponíveis</h1>

		<%
		String erro = request.getParameter("erro");
		String sucesso = request.getParameter("sucesso");

		if ("1".equals(sucesso)) {
		%>
		<div class="alerta alerta-sucesso">Veículo atualizado com sucesso!</div>
		<%
		} else if ("cadastrado".equals(sucesso)) {
		%>
		<div class="alerta alerta-sucesso">Novo veículo cadastrado com sucesso!</div>
		<%
		} else if ("excluido".equals(sucesso)) {
		%>
		<div class="alerta alerta-sucesso">Veículo excluído com sucesso!</div>
		<%
		} else if ("placa_duplicada".equals(erro)) {
		%>
		<div class="alerta alerta-erro">Erro: já existe um veículo cadastrado com essa placa.</div>
		<%
		} else if ("falha_cadastro".equals(erro)) {
		%>
		<div class="alerta alerta-erro">Erro: não foi possível concluir o cadastro do veículo.</div>
		<%
		} else if ("km_menor".equals(erro)) {
		%>
		<div class="alerta alerta-erro">Erro: a nova quilometragem não pode ser menor que a quilometragem atual.</div>
		<%
		} else if ("nao_encontrado".equals(erro)) {
		%>
		<div class="alerta alerta-erro">Erro: veículo não encontrado.</div>
		<%
		} else if ("formato_invalido".equals(erro)) {
		%>
		<div class="alerta alerta-erro">Erro: informe números válidos para ID e KM.</div>
		<%
		} else if ("falha_update".equals(erro)) {
		%>
		<div class="alerta alerta-erro">Erro ao atualizar o veículo no banco de dados.</div>
		<%
		} else if ("campos_obrigatorios".equals(erro)) {
		%>
		<div class="alerta alerta-erro">Erro: preencha todos os campos obrigatórios do veículo.</div>
		<%
		} else if ("km_negativo".equals(erro)) {
		%>
		<div class="alerta alerta-erro">Erro: a quilometragem inicial não pode ser negativa.</div>
		<%
		} else if ("id_invalido".equals(erro)) {
		%>
		<div class="alerta alerta-erro">Erro: identificador de veículo inválido para exclusão.</div>
		<%
		} else if ("erro_bd".equals(erro)) {
		%>
		<div class="alerta alerta-erro">Erro no banco de dados ao tentar excluir o veículo.</div>
		<%
		}
		%>

		<% if (isAdmin) { %>
		<div class="acoes-topo" style="margin-bottom: 14px; display: flex; gap: 10px; flex-wrap: wrap;">
			<a href="<%=request.getContextPath()%>/cadastrar-veiculo" class="btn-link">+ Cadastrar Novo Veículo</a>
			<a href="<%=request.getContextPath()%>/atualizar-veiculo" class="btn-link btn-link-secundario">Atualizar Status / KM</a>
		</div>
		<% } %>

		<%
		@SuppressWarnings("unchecked")
		List<Veiculo> veiculosDisponiveis = (List<Veiculo>) request.getAttribute("veiculosDisponiveis");
		if (veiculosDisponiveis == null || veiculosDisponiveis.isEmpty()) {
		%>
		<p>Nenhum veículo disponível no momento.</p>
		<%
		} else {
		%>
		<div class="tabela-wrapper">
			<table>
				<thead>
					<tr>
						<th>ID</th>
						<th>Placa</th>
						<th>Marca</th>
						<th>Modelo</th>
						<th>KM Atual</th>
						<th>Status</th>
						<% if (isAdmin) { %>
						<th>Ações</th>
						<% } %>
					</tr>
				</thead>
				<tbody>
					<% for (Veiculo v : veiculosDisponiveis) { %>
					<tr>
						<td><%=v.getId()%></td>
						<td><%=v.getPlaca() != null ? v.getPlaca() : ""%></td>
						<td><%=v.getMarca() != null ? v.getMarca() : ""%></td>
						<td><%=v.getModelo() != null ? v.getModelo() : ""%></td>
						<td><%=v.getKmAtual()%></td>
						<td><%=v.getStatus() != null ? v.getStatus() : ""%></td>
						<% if (isAdmin) { %>
						<td>
							<form action="<%=request.getContextPath()%>/excluir-veiculo" method="post" style="display: inline;" onsubmit="return confirm('Tem certeza que deseja excluir o veículo ID <%=v.getId()%> (Placa: <%=v.getPlaca() != null ? v.getPlaca() : ""%>)?');">
								<input type="hidden" name="id" value="<%=v.getId()%>">
								<button type="submit" class="btn-excluir">Excluir</button>
							</form>
						</td>
						<% } %>
					</tr>
					<% } %>
				</tbody>
			</table>
		</div>
		<%
		}
		%>
	</div>
</body>
</html>
