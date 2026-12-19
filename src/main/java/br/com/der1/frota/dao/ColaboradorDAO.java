package br.com.der1.frota.dao;

import br.com.der1.frota.model.Colaborador;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;




public class ColaboradorDAO {
	


	    private static final String URL = "jdbc:postgresql://localhost:5432/der1_frota";
	    private static final String USER = "postgres";
	    private static final String PASS = "postgres";

	    public Colaborador autenticar(String login, String senha) {
	        String sql = "SELECT id, nome, login, perfil FROM colaborador WHERE login = ? AND senha = ? AND ativo = true";

	        try {
	            Class.forName("org.postgresql.Driver");
	        } catch (ClassNotFoundException e) {
	            throw new RuntimeException("Driver JDBC postgresql-42.7.15.jar não encontrado no classpath.", e);
	        }

	        try (Connection conn = DriverManager.getConnection(URL, USER, PASS);
	             PreparedStatement stmt = conn.prepareStatement(sql)) {

	            stmt.setString(1, login);
	            stmt.setString(2, senha);

	            try (ResultSet rs = stmt.executeQuery()) {
	                if (rs.next()) {
	                    Colaborador colaborador = new Colaborador();
	                    colaborador.setId(rs.getInt("id"));
	                    colaborador.setNome(rs.getString("nome"));
	                    colaborador.setLogin(rs.getString("login"));
	                    colaborador.setPerfil(rs.getString("perfil"));
	                    return colaborador;
	                }
	            }
	        } catch (SQLException e) {
	            throw new RuntimeException("Erro ao autenticar colaborador no banco der1_frota.", e);
	        }

	        return null;
	    }
	    
	    public List<Colaborador> listarAtivos() {
	        List<Colaborador> lista = new ArrayList<>();
	        String sql = "SELECT id, nome, login, perfil FROM colaborador WHERE ativo = true ORDER BY nome";

	        try {
	            Class.forName("org.postgresql.Driver");
	        } catch (ClassNotFoundException e) {
	            throw new RuntimeException("Driver JDBC postgresql-42.7.15.jar não encontrado no classpath.", e);
	        }

	        try (Connection conn = DriverManager.getConnection(URL, USER, PASS);
	             PreparedStatement stmt = conn.prepareStatement(sql);
	             ResultSet rs = stmt.executeQuery()) {

	            while (rs.next()) {
	                Colaborador colaborador = new Colaborador();
	                colaborador.setId(rs.getInt("id"));
	                colaborador.setNome(rs.getString("nome"));
	                colaborador.setLogin(rs.getString("login"));
	                colaborador.setPerfil(rs.getString("perfil"));
	                lista.add(colaborador);
	            }
	        } catch (SQLException e) {
	            throw new RuntimeException("Erro ao listar colaboradores ativos no banco der1_frota.", e);
	        }

	        return lista;
	    }
	    
	    
	    
	    
	    
	}
    
    	
   
    	
 

