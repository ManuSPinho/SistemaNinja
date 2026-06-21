package dao;

import Connection.Conexao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ViewsDAO {

    public String[] obterColunas(String nomeView) throws SQLException {
        String sql = "SELECT * FROM " + nomeView + " LIMIT 0";

        Connection con = Conexao.getConexao();
        PreparedStatement ps = con.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();

        ResultSetMetaData meta = rs.getMetaData();
        int totalColunas = meta.getColumnCount();

        String[] colunas = new String[totalColunas];
        for (int i = 0; i < totalColunas; i++) {
            colunas[i] = meta.getColumnLabel(i + 1);
        }

        rs.close();
        ps.close();
        con.close();

        return colunas;
    }

    public List<Object[]> consultarView(String nomeView) throws SQLException {
        List<Object[]> lista = new ArrayList<>();
        String sql = "SELECT * FROM " + nomeView;

        Connection con = Conexao.getConexao();
        PreparedStatement ps = con.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();

        ResultSetMetaData meta = rs.getMetaData();
        int totalColunas = meta.getColumnCount();

        while (rs.next()) {
            Object[] linha = new Object[totalColunas];
            for (int i = 0; i < totalColunas; i++) {
                linha[i] = rs.getObject(i + 1);
            }
            lista.add(linha);
        }

        rs.close();
        ps.close();
        con.close();

        return lista;
    }
}