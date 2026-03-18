package dao;

import java.sql.*;
import model.Produto;

public class ProdutoDAO {
    protected Connection conexao;

    public boolean conectar() {
        String driverName = "org.postgresql.Driver";
        String serverName = "localhost";
        String serverPort = "5432";
        String myDbName = "ti2_spark_db"; 
        String url = "jdbc:postgresql://" + serverName + ":" + serverPort + "/" + myDbName;
        String user = "postgres";
        String password = "2007"; 
        
        try {
            Class.forName(driverName);
            conexao = DriverManager.getConnection(url, user, password);
            return (conexao != null);
        } catch (Exception e) {
            System.err.println("Erro: " + e.getMessage());
            return false;
        }
    }

    public boolean inserir(Produto produto) {
        try {
            String sql = "INSERT INTO produto (nome, preco, quantidade) VALUES (?, ?, ?)";
            PreparedStatement st = conexao.prepareStatement(sql);
            st.setString(1, produto.getNome());
            st.setFloat(2, produto.getPreco());
            st.setInt(3, produto.getQuantidade());
            st.executeUpdate();
            st.close();
            return true;
        } catch (SQLException e) {
            System.err.println(e.getMessage());
            return false;
        }
    }
}