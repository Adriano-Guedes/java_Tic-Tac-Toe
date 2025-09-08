package dominio;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import modelo.Jogador;

public class DBConnection {
	private static final String URL = "jdbc:sqlite:bin/banco/bdJogoVelha"; // Caminho do banco
	private static Connection connection;

	public static Connection getConnection() throws SQLException {
	    if (connection == null || connection.isClosed()) {
	        connection = DriverManager.getConnection(URL);
	        verificarBancoETabela();
	    }
	    return connection;
	}

	private static void verificarBancoETabela() throws SQLException {
	    // Verifica se a tabela HISTORICO_GAME existe, se não, cria ela
	    String sqlTabelaHistorico  = "CREATE TABLE IF NOT EXISTS HISTORICO_GAME (MATRICULA INT PRIMARY KEY NOT NULL, NOME NVARCHAR(100) NOT NULL, QTD_VITORIAS INT NOT NULL DEFAULT 0)";
	    String sqlTabelaVitoriaIA = "CREATE TABLE IF NOT EXISTS VITORIA_IA (ID INTEGER PRIMARY KEY AUTOINCREMENT, QTD_VITORIAS INT NOT NULL DEFAULT 0)";	    
	    String createRegistroIA = "INSERT INTO VITORIA_IA (ID, QTD_VITORIAS) VALUES (1, 0)";
	    
	    try (Statement stmt = connection.createStatement()) {
	        // Cria a tabela se não existir
	        stmt.executeUpdate(sqlTabelaHistorico );
	        stmt.executeUpdate(sqlTabelaVitoriaIA );
	        String checkQuery = "SELECT COUNT(*) FROM VITORIA_IA";
	        try (ResultSet rs = stmt.executeQuery(checkQuery)) {
	            if (rs.next() && rs.getInt(1) == 0) {
	                // Se não houver registros, cria o registro da IA
	                stmt.executeUpdate(createRegistroIA);
	            }
	        }
	    } catch (SQLException e) {
	        System.out.println("Erro ao verificar ou criar a tabela: " + e.getMessage());
	        throw e;
	    }
	}

    public static void closeConnection() throws SQLException {
        if (connection != null && !connection.isClosed()) {
            connection.close();
        }
    }
    
    public static void criarBanco() throws SQLException{
    	try (Connection conn = DBConnection.getConnection()) {
    		//criar tabela
	    	String criarTabelaSQL = "CREATE TABLE HISTORICO_GAME ( MATRICULA INT PRIMARY KEY NOT NULL, NOME NVARCHAR(100) NOT NULL, QTD_VITORIAS INT NOT NULL DEFAULT 0);";
	    	try (PreparedStatement stmt = conn.prepareStatement(criarTabelaSQL)) {
	            boolean executou = stmt.execute(); // Executando o INSERT
	            //System.out.println("tabela foi criada: " + executou);
	        } catch (SQLException e) {
	            //System.out.println("Falha ao criar tabela: " + e.getMessage());
	        }
    	} catch (SQLException e) {
            //System.out.println("Falha na conexão com o banco: " + e.getMessage());
        }
    }
    
    public static List<Jogador> consultarHistoricoCompleto() throws SQLException {
    	List<Jogador> jogadores = new ArrayList<>();
        try (Connection conn = DBConnection.getConnection()) {
            // Consultando os dados da tabela HISTORICO_GAME
            String selectSQL = "SELECT * FROM HISTORICO_GAME ORDER BY QTD_VITORIAS DESC";
            try (PreparedStatement stmt = conn.prepareStatement(selectSQL);
                 ResultSet rs = stmt.executeQuery()) {

                while (rs.next()) {
                    int matricula = rs.getInt("MATRICULA");
                    String nome = rs.getString("NOME");
                    int qtdVitorias = rs.getInt("QTD_VITORIAS");

                    // Criando o objeto Jogador e adicionando à lista
                    Jogador jogador = new Jogador(matricula, nome, qtdVitorias);
                    jogadores.add(jogador);
                }
            } catch (SQLException e) {
                //System.out.println("Falha na consulta: " + e.getMessage());
            }

        } catch (SQLException e) {
            //System.out.println("Falha na conexão com o banco: " + e.getMessage());
        }
        return jogadores;
    }

    public static void cadastrarJogador(int matricula, String nome) throws SQLException {
        try (Connection conn = DBConnection.getConnection()) {
            String insertSQL = "INSERT INTO HISTORICO_GAME (MATRICULA, NOME) VALUES (?, ?)";

            try (PreparedStatement stmt = conn.prepareStatement(insertSQL)) {
                stmt.setInt(1, matricula);
                stmt.setString(2, nome);

                int rowsAffected = stmt.executeUpdate();
                //System.out.println("Jogador inserido com sucesso: matricula: " + matricula + " nome: " + nome );
            } catch (SQLException e) {
                //System.out.println("Falha ao inserir dados: " + e.getMessage());
                throw e;
            }
        } catch (SQLException e) {
            //System.out.println("Falha na conexão com o banco: " + e.getMessage());
            throw e;
        }
    }

    public static void salvarVitoriaJogador(int matricula) throws SQLException {
        try (Connection conn = DBConnection.getConnection()) {
            String updateSQL = "UPDATE HISTORICO_GAME SET QTD_VITORIAS = QTD_VITORIAS + 1 WHERE MATRICULA = ?";

            try (PreparedStatement stmt = conn.prepareStatement(updateSQL)) {
                stmt.setInt(1, matricula);
                int rowsAffected = stmt.executeUpdate();
                if (rowsAffected > 0) {
                    System.out.println("VITÓRIA CONTABILIZADA");
                } else {
                    System.out.println("Nenhum jogador encontrado com a matrícula fornecida.");
                }
            } catch (SQLException e) {
                System.out.println("Falha ao atualizar dados: " + e.getMessage());
                throw e;
            }
        } catch (SQLException e) {
            System.out.println("Falha na conexão com o banco: " + e.getMessage());
            throw e;
        }
    }

    public static void salvarVitoriaIA() throws SQLException {
        try (Connection conn = DBConnection.getConnection()) {
            String updateSQL = "UPDATE VITORIA_IA SET QTD_VITORIAS = QTD_VITORIAS + 1 WHERE ID = 1";
            
            try (PreparedStatement stmt = conn.prepareStatement(updateSQL)) {
                int rowsAffected = stmt.executeUpdate();
                if (rowsAffected > 0) {
                    System.out.println("VITÓRIA DA IA CONTABILIZADA");
                } else {
                    System.out.println("Nenhuma vitória contabilizada.");
                }
            } catch (SQLException e) {
                System.out.println("Falha ao atualizar dados: " + e.getMessage());
                throw e;
            }
        } catch (SQLException e) {
            System.out.println("Falha na conexão com o banco: " + e.getMessage());
            throw e;
        }
    }
    
    public static int consultarVitoriasIA() throws SQLException {
    	int qtdVitorias = 0;
        try (Connection conn = DBConnection.getConnection()) {
            // Consultando os dados da tabela HISTORICO_GAME
            String selectSQL = "SELECT QTD_VITORIAS FROM VITORIA_IA";
            try (PreparedStatement stmt = conn.prepareStatement(selectSQL);
                 ResultSet rs = stmt.executeQuery()) {

                qtdVitorias = rs.getInt("QTD_VITORIAS");
            } catch (SQLException e) {
                //System.out.println("Falha na consulta: " + e.getMessage());
            }

        } catch (SQLException e) {
            //System.out.println("Falha na conexão com o banco: " + e.getMessage());
        }
        return qtdVitorias;
    }

}
