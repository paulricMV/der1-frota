package br.com.der1.frota.dao;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import br.com.der1.frota.model.Veiculo;

public class VeiculoDAO {

    private static final String URL = "jdbc:postgresql://localhost:5432/der1_frota";
    private static final String USER = "postgres";
    private static final String PASS = "postgres";

    public List<Veiculo> listarDisponiveis() {
        List<Veiculo> lista = new ArrayList<>();
        String sql = "SELECT id, placa, marca, modelo, km_atual, status, data_criacao "
                   + "FROM veiculo WHERE status = 'DISPONIVEL' ORDER BY id";

        try {
            Class.forName("org.postgresql.Driver");
            try (Connection conn = DriverManager.getConnection(URL, USER, PASS);
                 PreparedStatement ps = conn.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    Veiculo v = new Veiculo();
                    v.setId(rs.getInt("id"));
                    v.setPlaca(rs.getString("placa"));
                    v.setMarca(rs.getString("marca"));
                    v.setModelo(rs.getString("modelo"));
                    v.setKmAtual(rs.getInt("km_atual"));
                    v.setStatus(rs.getString("status"));

                    Timestamp ts = rs.getTimestamp("data_criacao");
                    if (ts != null) {
                        v.setDataCriacao(ts.toLocalDateTime());
                    }

                    lista.add(v);
                }
            }
        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
        }

        return lista;
    }
    
    public Veiculo buscarPorId(int id) {
        String sql = "SELECT id, placa, marca, modelo, km_atual, status, data_criacao "
                   + "FROM veiculo WHERE id = ?";

        try {
            Class.forName("org.postgresql.Driver");
            try (Connection conn = DriverManager.getConnection(URL, USER, PASS);
                 PreparedStatement ps = conn.prepareStatement(sql)) {

                // Preenche o 1º "?" do SQL com o parâmetro "id" recebido no método
                ps.setInt(1, id);

                try (ResultSet rs = ps.executeQuery()) {
                    // Usa "if" (e não "while") porque buscamos no máximo 1 veículo pelo ID
                    if (rs.next()) {
                        Veiculo v = new Veiculo();
                        v.setId(rs.getInt("id"));
                        v.setPlaca(rs.getString("placa"));
                        v.setMarca(rs.getString("marca"));
                        v.setModelo(rs.getString("modelo"));
                        v.setKmAtual(rs.getInt("km_atual"));
                        v.setStatus(rs.getString("status"));

                        Timestamp ts = rs.getTimestamp("data_criacao");
                        if (ts != null) {
                            v.setDataCriacao(ts.toLocalDateTime());
                        }
                        return v;
                    }
                }
            }
        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
        }

        return null;
    }
    
    public boolean atualizarStatusEKm(int id, String status, int kmAtual) {
        String sql = "UPDATE veiculo SET status = ?, km_atual = ? WHERE id = ?";

        try {
            Class.forName("org.postgresql.Driver");
            try (Connection conn = DriverManager.getConnection(URL, USER, PASS);
                 PreparedStatement ps = conn.prepareStatement(sql)) {

                // Ordem exata das "?" no SQL:
                // 1º "?" -> status (String)
                // 2º "?" -> km_atual (int)
                // 3º "?" -> id (int)
                ps.setString(1, status);
                ps.setInt(2, kmAtual);
                ps.setInt(3, id);

                // executeUpdate() devolve quantas linhas foram alteradas (ex.: 1)
                int linhasAfetadas = ps.executeUpdate();
                return linhasAfetadas > 0;
            }
        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
     
    
     
    public boolean inserir(Veiculo v) throws SQLException, PlacaDuplicadaException {
        String sql = "INSERT INTO veiculo (placa, marca, modelo, km_atual, status, data_criacao) "
                   + "VALUES (?, ?, ?, ?, ?, CURRENT_TIMESTAMP)";

        try {
            Class.forName("org.postgresql.Driver");
        } catch (ClassNotFoundException e) {
            throw new SQLException("Driver PostgreSQL não encontrado", e);
        }
            
        try (Connection conn = DriverManager.getConnection(URL, USER, PASS);
                 PreparedStatement ps = conn.prepareStatement(sql)) {

                ps.setString(1, v.getPlaca());
                ps.setString(2, v.getMarca());
                ps.setString(3, v.getModelo());
                ps.setInt(4, v.getKmAtual());
                ps.setString(5, v.getStatus());

                int linhasAfetadas = ps.executeUpdate();
                return linhasAfetadas > 0;
            
        } catch (SQLException e) {
            if ("23505".equals(e.getSQLState())) {
                throw new PlacaDuplicadaException("Já existe um veículo cadastrado com a placa " + v.getPlaca());
            }
            throw e;
        }
    }  
    
    
    public boolean excluir(int id) throws SQLException {
        String sql = "DELETE FROM veiculo WHERE id = ?";

        try {
            Class.forName("org.postgresql.Driver");
        } catch (ClassNotFoundException e) {
            throw new SQLException("Driver PostgreSQL não encontrado", e);
        }

        try (Connection conn = DriverManager.getConnection(URL, USER, PASS);
             PreparedStatement ps = conn.prepareStatement(sql)) {

            // Preenche o 1º "?" do SQL com o parâmetro "id" recebido no método
            ps.setInt(1, id);

            int linhasAfetadas = ps.executeUpdate();
            return linhasAfetadas > 0;
        }
    }
    
    
 }

