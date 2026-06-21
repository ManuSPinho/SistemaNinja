package dao;

import Connection.Conexao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class TotalizadorDAO {

    public void salvar(String descricao, int quantidade) throws SQLException {
        String sql = "INSERT INTO tb_totalizador_ninja (descricao, quantidade) VALUES (?,?)";

        Connection con = Conexao.getConexao();
        PreparedStatement ps = con.prepareStatement(sql);

        ps.setString(1, descricao);
        ps.setInt(2, quantidade);

        ps.executeUpdate();

        ps.close();
        con.close();
    }

    public List<Object[]> calcularTotalizadores() throws SQLException {
        List<Object[]> resultado = new ArrayList<>();

        Connection con = Conexao.getConexao();

        // 1. Ninjas por vila
        PreparedStatement ps = con.prepareStatement(
                "SELECT CONCAT('Ninjas da vila: ', vila), COUNT(*) FROM tb_ninja GROUP BY vila"
        );
        ResultSet rs = ps.executeQuery();
        while (rs.next()) {
            resultado.add(new Object[]{rs.getString(1), rs.getInt(2)});
        }
        rs.close();
        ps.close();

        // 2. Ninjas por rank
        ps = con.prepareStatement(
                "SELECT CONCAT('Ninjas rank: ', rank_ninja), COUNT(*) FROM tb_ninja GROUP BY rank_ninja"
        );
        rs = ps.executeQuery();
        while (rs.next()) {
            resultado.add(new Object[]{rs.getString(1), rs.getInt(2)});
        }
        rs.close();
        ps.close();

        // 3. Ninjas por natureza de chakra
        ps = con.prepareStatement(
                "SELECT CONCAT('Chakra: ', natureza_chakra), COUNT(*) FROM tb_ninja GROUP BY natureza_chakra"
        );
        rs = ps.executeQuery();
        while (rs.next()) {
            resultado.add(new Object[]{rs.getString(1), rs.getInt(2)});
        }
        rs.close();
        ps.close();

        // 4. Missões por rank
        ps = con.prepareStatement(
                "SELECT CONCAT('Missões rank: ', rank_missao), COUNT(*) FROM tb_missao GROUP BY rank_missao"
        );
        rs = ps.executeQuery();
        while (rs.next()) {
            resultado.add(new Object[]{rs.getString(1), rs.getInt(2)});
        }
        rs.close();
        ps.close();

        // 5. Missões por status
        ps = con.prepareStatement(
                "SELECT CONCAT('Missões status: ', status), COUNT(*) FROM tb_missao GROUP BY status"
        );
        rs = ps.executeQuery();
        while (rs.next()) {
            resultado.add(new Object[]{rs.getString(1), rs.getInt(2)});
        }
        rs.close();
        ps.close();

        // 6. Ninjas vinculados a missões
        ps = con.prepareStatement(
                "SELECT 'Ninjas vinculados a missões', COUNT(DISTINCT id_ninja) FROM tb_ninja_missao"
        );
        rs = ps.executeQuery();
        if (rs.next()) {
            resultado.add(new Object[]{rs.getString(1), rs.getInt(2)});
        }
        rs.close();
        ps.close();

        // 7. Missões sem nenhum ninja
        ps = con.prepareStatement(
                "SELECT 'Missões sem ninjas', COUNT(*) FROM tb_missao WHERE id NOT IN (SELECT DISTINCT id_missao FROM tb_ninja_missao)"
        );
        rs = ps.executeQuery();
        if (rs.next()) {
            resultado.add(new Object[]{rs.getString(1), rs.getInt(2)});
        }
        rs.close();
        ps.close();

        con.close();

        return resultado;
    }

    public List<Object[]> listarHistorico() throws SQLException {
        List<Object[]> lista = new ArrayList<>();
        String sql = "SELECT descricao, quantidade, data_geracao FROM tb_totalizador_ninja ORDER BY data_geracao DESC";

        Connection con = Conexao.getConexao();
        PreparedStatement ps = con.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            lista.add(new Object[]{
                    rs.getString(1),
                    rs.getInt(2),
                    rs.getTimestamp(3)
            });
        }

        rs.close();
        ps.close();
        con.close();

        return lista;
    }
}