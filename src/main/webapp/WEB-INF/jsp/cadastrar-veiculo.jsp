<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="pt-BR">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>DER1 Frota - Cadastrar Novo Veículo</title>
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
	max-width: 900px;
	margin: 0 auto;
}

.topo {
	display: flex;
	flex-wrap: wrap;
	justify-content: space-between;
	align-items: center;
	gap: 12px;
	margin-bottom: 16px;
}

h1 {
	margin: 0;
	font-size: 1.6rem;
}

.btn-voltar {
	display: inline-block;
	padding: 8px 14px;
	background-color: #fff;
	color: #1a73e8;
	border: 1px solid #1a73e8;
	text-decoration: none;
	border-radius: 5px;
	font-size: 0.9rem;
	font-weight: bold;
}

.btn-voltar:hover {
	background-color: #eef4fc;
}

.card-form {
	background: #fff;
	padding: 20px;
	border-radius: 8px;
	box-shadow: 0 1px 4px rgba(0, 0, 0, 0.08);
}

.card-form h3 {
	margin: 0 0 14px 0;
	font-size: 1.1rem;
}

.form-grid {
	display: flex;
	flex-wrap: wrap;
	gap: 12px;
	align-items: flex-end;
}

.campo {
	display: flex;
	flex-direction: column;
	flex: 1 1 180px;
}

.campo label {
	font-size: 0.85rem;
	font-weight: bold;
	margin-bottom: 4px;
	color: #444;
}

.campo input, .campo select {
	padding: 8px 10px;
	border: 1px solid #ccc;
	border-radius: 5px;
	font-size: 0.95rem;
	width: 100%;
}

.btn-salvar {
	padding: 10px 18px;
	background-color: #1a73e8;
	color: #fff;
	border: none;
	border-radius: 5px;
	font-size: 0.95rem;
	font-weight: bold;
	cursor: pointer;
	flex: 1 1 160px;
}

.btn-salvar:hover {
	background-color: #1557b0;
}
</style>
</head>
<body>
	<div class="container">
		<div class="topo">
			<h1>Cadastrar Novo Veículo</h1>
			<a href="<%=request.getContextPath()%>/veiculos-disponiveis" class="btn-voltar">← Voltar para Disponíveis</a>
		</div>

		<div class="card-form">
			<h3>Dados do Veículo</h3>
			<form action="<%=request.getContextPath()%>/cadastrar-veiculo" method="post" class="form-grid">
				<div class="campo">
					<label for="placa">Placa</label>
					<input type="text" id="placa" name="placa" maxlength="10" required />
				</div>

				<div class="campo">
					<label for="marca">Marca</label>
					<input type="text" id="marca" name="marca" required />
				</div>

				<div class="campo">
					<label for="modelo">Modelo</label>
					<input type="text" id="modelo" name="modelo" required />
				</div>

				<div class="campo">
					<label for="kmCadastro">KM Atual</label>
					<input type="number" id="kmCadastro" name="kmAtual" min="0" required />
				</div>

				<div class="campo">
					<label for="statusCadastro">Status Inicial</label>
					<select id="statusCadastro" name="status" required>
						<option value="DISPONIVEL">DISPONIVEL</option>
						<option value="EM_USO">EM_USO</option>
						<option value="MANUTENCAO">MANUTENCAO</option>
						<option value="PT">PT</option>
					</select>
				</div>

				<button type="submit" class="btn-salvar">Cadastrar Veículo</button>
			</form>
		</div>
	</div>
</body>
</html>