package br.com.der1.frota.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import br.com.der1.frota.model.Movimentacao;

public class MovimentacaoDAO {

    private static final String URL = "jdbc:postgresql://localhost:5432/der1_frota";
    private static final String USER = "postgres";
    private static final String PASS = "postgres";

    public void registrarSaida(Movimentacao mov) {
        String sqlInsert = "INSERT INTO movimentacao "
                + "(colaborador_id, veiculo_id, autorizado_por_id, finalidade, status, data_saida, km_saida, observacao) "
                + "VALUES (?, ?, ?, ?, 'ABERTA', CURRENT_TIMESTAMP, ?, ?)";

        String sqlVeiculo = "UPDATE veiculo SET status = 'EM_USO' WHERE id = ?";

        try {
            Class.forName("org.postgresql.Driver");
        } catch (ClassNotFoundException e) {
            throw new RuntimeException("Driver JDBC postgresql-42.7.15.jar não encontrado no classpath.", e);
        }

        try (Connection conn = DriverManager.getConnection(URL, USER, PASS)) {
            conn.setAutoCommit(false);

            try (PreparedStatement psInsert = conn.prepareStatement(sqlInsert);
                 PreparedStatement psVeiculo = conn.prepareStatement(sqlVeiculo)) {

                psInsert.setInt(1, mov.getColaboradorId());
                psInsert.setInt(2, mov.getVeiculoId());

                if (mov.getAutorizadoPorId() != null) {
                    psInsert.setInt(3, mov.getAutorizadoPorId());
                } else {
                    psInsert.setNull(3, java.sql.Types.INTEGER);
                }

                psInsert.setString(4, mov.getFinalidade());
                psInsert.setInt(5, mov.getKmSaida());
                psInsert.setString(6, mov.getObservacao());
                psInsert.executeUpdate();

                psVeiculo.setInt(1, mov.getVeiculoId());
                psVeiculo.executeUpdate();

                conn.commit();
            } catch (SQLException e) {
            	e.printStackTrace(); 
                conn.rollback();
                throw new RuntimeException("Erro ao registrar saída da movimentação.", e);
            } finally {
                conn.setAutoCommit(true);
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro de conexão ao registrar saída no banco der1_frota.", e);
        }
    }
   
    public List<Movimentacao> listarMovimentacao() {
        return listarMovimentacao("TODAS");
    }

    public List<Movimentacao> listarMovimentacao(String status) {
        List<Movimentacao> lista = new ArrayList<>();

        String statusNormalizado = (status == null) ? "TODAS" : status.trim().toUpperCase();
        boolean filtrarStatus = "ABERTA".equals(statusNormalizado) || "FINALIZADA".equals(statusNormalizado);

        String sql = "SELECT id, colaborador_id, veiculo_id, autorizado_por_id, finalidade, status, "
                   + "data_saida, data_retorno, km_saida, km_retorno, observacao "
                   + "FROM movimentacao "
                   + (filtrarStatus ? "WHERE status = ? " : "")
                   + "ORDER BY data_saida DESC, id DESC";

        try {
            Class.forName("org.postgresql.Driver");
            try (Connection conn = DriverManager.getConnection(URL, USER, PASS);
                 PreparedStatement ps = conn.prepareStatement(sql)) {

                if (filtrarStatus) {
                    ps.setString(1, statusNormalizado);
                }

                try (ResultSet rs = ps.executeQuery()) {
                    while (rs.next()) {
                        Movimentacao m = new Movimentacao();
                        m.setId(rs.getInt("id"));
                        m.setColaboradorId(rs.getInt("colaborador_id"));
                        m.setVeiculoId(rs.getInt("veiculo_id"));
                        m.setAutorizadoPorId(rs.getInt("autorizado_por_id"));
                        m.setFinalidade(rs.getString("finalidade"));
                        m.setStatus(rs.getString("status"));
                        m.setKmSaida(rs.getInt("km_saida"));
                        m.setKmRetorno(rs.getObject("km_retorno", Integer.class));
                        m.setObservacao(rs.getString("observacao"));

                        Timestamp tsSaida = rs.getTimestamp("data_saida");
                        if (tsSaida != null) {
                            m.setDataSaida(tsSaida.toLocalDateTime());
                        }

                        Timestamp tsRetorno = rs.getTimestamp("data_retorno");
                        if (tsRetorno != null) {
                            m.setDataRetorno(tsRetorno.toLocalDateTime());
                        }

                        lista.add(m);
                    }
                }
            }
        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
        }

        return lista;
    }
    
    
    public List<Movimentacao> listarMovimentacaoPorColaborador(String status, int colaboradorId) {
        List<Movimentacao> lista = new ArrayList<>();

        String statusNormalizado = (status == null) ? "TODAS" : status.trim().toUpperCase();
        boolean filtrarStatus = "ABERTA".equals(statusNormalizado) || "FINALIZADA".equals(statusNormalizado);

        String sql = "SELECT id, colaborador_id, veiculo_id, autorizado_por_id, finalidade, status, "
                   + "data_saida, data_retorno, km_saida, km_retorno, observacao "
                   + "FROM movimentacao "
                   + "WHERE colaborador_id = ? "
                   + (filtrarStatus ? "AND status = ? " : "")
                   + "ORDER BY data_saida DESC, id DESC";

        try {
            Class.forName("org.postgresql.Driver");
            try (Connection conn = DriverManager.getConnection(URL, USER, PASS);
                 PreparedStatement ps = conn.prepareStatement(sql)) {

                ps.setInt(1, colaboradorId);
                if (filtrarStatus) {
                    ps.setString(2, statusNormalizado);
                }

                try (ResultSet rs = ps.executeQuery()) {
                    while (rs.next()) {
                        Movimentacao m = new Movimentacao();
                        m.setId(rs.getInt("id"));
                        m.setColaboradorId(rs.getInt("colaborador_id"));
                        m.setVeiculoId(rs.getInt("veiculo_id"));
                        m.setAutorizadoPorId(rs.getInt("autorizado_por_id"));
                        m.setFinalidade(rs.getString("finalidade"));
                        m.setStatus(rs.getString("status"));
                        m.setKmSaida(rs.getInt("km_saida"));
                        m.setKmRetorno(rs.getObject("km_retorno", Integer.class));
                        m.setObservacao(rs.getString("observacao"));

                        Timestamp tsSaida = rs.getTimestamp("data_saida");
                        if (tsSaida != null) {
                            m.setDataSaida(tsSaida.toLocalDateTime());
                        }

                        Timestamp tsRetorno = rs.getTimestamp("data_retorno");
                        if (tsRetorno != null) {
                            m.setDataRetorno(tsRetorno.toLocalDateTime());
                        }

                        lista.add(m);
                    }
                }
            }
        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
        }

        return lista;
    }


    
    public Movimentacao buscarPorId(int id) {
        String sql = "SELECT id, colaborador_id, veiculo_id, autorizado_por_id, finalidade, status, "
                + "data_saida, data_retorno, km_saida, km_retorno, observacao "
                + "FROM movimentacao WHERE id = ?";

        try {
            Class.forName("org.postgresql.Driver");
            try (Connection conn = DriverManager.getConnection(URL, USER, PASS);
                 PreparedStatement ps = conn.prepareStatement(sql)) {

                ps.setInt(1, id);

                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) {
                        Movimentacao m = new Movimentacao();
                        m.setId(rs.getInt("id"));
                        m.setColaboradorId(rs.getInt("colaborador_id"));
                        m.setVeiculoId(rs.getInt("veiculo_id"));
                        m.setAutorizadoPorId(rs.getInt("autorizado_por_id"));
                        m.setFinalidade(rs.getString("finalidade"));
                        m.setStatus(rs.getString("status"));
                        m.setKmSaida(rs.getInt("km_saida"));
                        m.setKmRetorno(rs.getObject("km_retorno", Integer.class));
                        m.setObservacao(rs.getString("observacao"));

                        Timestamp tsSaida = rs.getTimestamp("data_saida");
                        if (tsSaida != null) {
                            m.setDataSaida(tsSaida.toLocalDateTime());
                        }

                        Timestamp tsRetorno = rs.getTimestamp("data_retorno");
                        if (tsRetorno != null) {
                            m.setDataRetorno(tsRetorno.toLocalDateTime());
                        }

                        return m;
                    }
                }
            }
        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    
    public void registrarRetorno(int movimentacaoId, int kmRetorno, String observacao) {
        String sqlBusca = "SELECT veiculo_id, km_saida, status FROM movimentacao WHERE id = ? FOR UPDATE";
        String sqlAtualizaMov = "UPDATE movimentacao "
                + "SET status = 'FINALIZADA', data_retorno = CURRENT_TIMESTAMP, km_retorno = ?, observacao = ? "
                + "WHERE id = ? AND status = 'ABERTA'";
        String sqlAtualizaVeiculo = "UPDATE veiculo SET km_atual = ?, status = 'DISPONIVEL' WHERE id = ?";

        try {
            Class.forName("org.postgresql.Driver");
            try (Connection conn = DriverManager.getConnection(URL, USER, PASS)) {
                conn.setAutoCommit(false);

                try {
                    int veiculoId;
                    int kmSaida;

                    try (PreparedStatement psBusca = conn.prepareStatement(sqlBusca)) {
                        psBusca.setInt(1, movimentacaoId);
                        try (ResultSet rs = psBusca.executeQuery()) {
                            if (!rs.next()) {
                                throw new RuntimeException("Movimentação não encontrada.");
                            }
                            if (!"ABERTA".equals(rs.getString("status"))) {
                                throw new RuntimeException("Esta movimentação já foi finalizada.");
                            }
                            veiculoId = rs.getInt("veiculo_id");
                            kmSaida = rs.getInt("km_saida");
                        }
                    }

                    if (kmRetorno < kmSaida) {
                        throw new RuntimeException(
                                "KM de retorno não pode ser menor que o KM de saída (" + kmSaida + ").");
                    }

                    String obsLimpa = (observacao != null && !observacao.isBlank()) ? observacao.trim() : null;

                    try (PreparedStatement psMov = conn.prepareStatement(sqlAtualizaMov)) {
                        psMov.setInt(1, kmRetorno);
                        psMov.setString(2, obsLimpa);
                        psMov.setInt(3, movimentacaoId);
                        if (psMov.executeUpdate() == 0) {
                            throw new RuntimeException("Não foi possível finalizar a movimentação.");
                        }
                    }

                    try (PreparedStatement psVeic = conn.prepareStatement(sqlAtualizaVeiculo)) {
                        psVeic.setInt(1, kmRetorno);
                        psVeic.setInt(2, veiculoId);
                        if (psVeic.executeUpdate() == 0) {
                            throw new RuntimeException("Veículo vinculado não encontrado.");
                        }
                    }

                    conn.commit();
                } catch (Exception e) {
                    conn.rollback();
                    if (e instanceof RuntimeException) {
                        throw (RuntimeException) e;
                    }
                    throw new RuntimeException("Erro ao registrar retorno da movimentação.", e);
                } finally {
                    conn.setAutoCommit(true);
                }
            }
        } catch (ClassNotFoundException | SQLException e) {
            throw new RuntimeException("Falha de conexão ao registrar retorno.", e);
        }
    }

   
}