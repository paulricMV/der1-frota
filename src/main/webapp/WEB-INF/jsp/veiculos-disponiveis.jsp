<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="br.com.der1.frota.model.Veiculo" %>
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
        .card-form {
            background: #fff;
            padding: 16px 20px;
            border-radius: 8px;
            box-shadow: 0 1px 4px rgba(0,0,0,0.08);
            margin-bottom: 20px;
        }
        .card-form h3 {
            margin: 0 0 12px 0;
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
            padding: 9px 18px;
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
        .tabela-wrapper {
            background: #fff;
            border-radius: 8px;
            box-shadow: 0 1px 4px rgba(0,0,0,0.08);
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
        String sucesso = request.getParameter("sucesso");
        String erro = request.getParameter("erro");
    %>
   
   <% if ("1".equals(sucesso)) { %>
        <div class="alerta alerta-sucesso">Veículo atualizado com sucesso!</div>
    <% } else if ("cadastrado".equals(sucesso)) { %>
        <div class="alerta alerta-sucesso">Novo veículo cadastrado com sucesso!</div>
    <% } else if ("km_menor".equals(erro)) { %>
        <div class="alerta alerta-erro">Erro: a nova quilometragem não pode ser menor que a quilometragem atual.</div>
    <% } else if ("nao_encontrado".equals(erro)) { %>
        <div class="alerta alerta-erro">Erro: veículo não encontrado.</div>
    <% } else if ("formato_invalido".equals(erro)) { %>
        <div class="alerta alerta-erro">Erro: informe números válidos para ID e KM.</div>
    <% } else if ("falha_update".equals(erro)) { %>
        <div class="alerta alerta-erro">Erro ao atualizar o veículo no banco de dados.</div>
    <% } else if ("campos_obrigatorios".equals(erro)) { %>
        <div class="alerta alerta-erro">Erro: preencha todos os campos obrigatórios do veículo.</div>
    <% } else if ("km_negativo".equals(erro)) { %>
        <div class="alerta alerta-erro">Erro: a quilometragem inicial não pode ser negativa.</div>
    <% } else if ("falha_cadastro".equals(erro)) { %>
        <div class="alerta alerta-erro">Erro ao cadastrar o veículo no banco de dados.</div>
    <% } %>
   
   
    <div class="card-form">
        <h3>Atualizar Status e Quilometragem</h3>
        <form action="<%= request.getContextPath() %>/atualizar-veiculo" method="post" class="form-grid">
            <div class="campo">
                <label for="id">ID do Veículo</label>
                <input type="number" id="id" name="id" required />
            </div>

            <div class="campo">
                <label for="status">Novo Status</label>
                <select id="status" name="status" required>
                    <option value="DISPONIVEL">DISPONIVEL</option>
                    <option value="EM_USO">EM_USO</option>
                    <option value="MANUTENCAO">MANUTENCAO</option>
                    <option value="PT">PT</option>
                </select>
            </div>

            <div class="campo">
                <label for="kmAtual">Novo KM Atual</label>
                <input type="number" id="kmAtual" name="kmAtual" required />
            </div>

            <button type="submit" class="btn-salvar">Salvar Atualização</button>
        </form>
    </div>
    
    <div class="card-form">
        <h3>Cadastrar Novo Veículo</h3>
        <form action="<%= request.getContextPath() %>/cadastrar-veiculo" method="post" class="form-grid">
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
    
    
    
    
    
    
    
    
    
    

    <%
        List<Veiculo> veiculosDisponiveis = (List<Veiculo>) request.getAttribute("veiculosDisponiveis");
        if (veiculosDisponiveis == null || veiculosDisponiveis.isEmpty()) {
    %>
        <p>Nenhum veículo disponível no momento.</p>
    <% } else { %>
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
                    </tr>
                </thead>
                <tbody>
                    <% for (Veiculo v : veiculosDisponiveis) { %>
                        <tr>
                            <td><%= v.getId() %></td>
                            <td><%= v.getPlaca() != null ? v.getPlaca() : "" %></td>
                            <td><%= v.getMarca() != null ? v.getMarca() : "" %></td>
                            <td><%= v.getModelo() != null ? v.getModelo() : "" %></td>
                            <td><%= v.getKmAtual() %></td>
                            <td><%= v.getStatus() != null ? v.getStatus() : "" %></td>
                        </tr>
                    <% } %>
                </tbody>
            </table>
        </div>
    <% } %>
</div>
</body>
</html>