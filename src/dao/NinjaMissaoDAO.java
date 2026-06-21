package dao;

import Connection.Conexao;
import model.NinjaMissao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Date;
import java.util.ArrayList;
import java.util.List;

public class NinjaMissaoDAO {

    public void inserir(NinjaMissao nm) throws SQLException {
        String sql = "INSERT INTO tb_ninja_missao (id_ninja, id_missao, funcao, data_participacao) VALUES (?,?,?,?)";

        Connection con = Conexao.getConexao();
        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, nm.getIdNinja());
        ps.setInt(2, nm.getIdMissao());
        ps.setString(3, nm.getFuncao());
        ps.setDate(4, Date.valueOf(nm.getDataParticipacao()));

        ps.executeUpdate();

        ps.close();
        con.close();
    }

    public boolean existeVinculo(int idNinja, int idMissao) throws SQLException {
        String sql = "SELECT COUNT(*) FROM tb_ninja_missao WHERE id_ninja=? AND id_missao=?";

        Connection con = Conexao.getConexao();
        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, idNinja);
        ps.setInt(2, idMissao);

        ResultSet rs = ps.executeQuery();

        boolean existe = false;

        if (rs.next()) {
            int quantidade = rs.getInt(1);
            if (quantidade > 0) {
                existe = true;
            }
        }

        rs.close();
        ps.close();
        con.close();

        return existe;
    }

    public List<Object[]> listarComDetalhes() throws SQLException {
        List<Object[]> lista = new ArrayList<>();

        String sql = "SELECT n.nome, n.rank_ninja, m.titulo, m.rank_missao, " +
                "nm.funcao, nm.data_participacao, m.status " +
                "FROM tb_ninja_missao nm " +
                "JOIN tb_ninja n ON n.id = nm.id_ninja " +
                "JOIN tb_missao m ON m.id = nm.id_missao " +
                "ORDER BY n.nome";

        Connection con = Conexao.getConexao();
        PreparedStatement ps = con.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            Object[] linha = new Object[7];
            linha[0] = rs.getString("nome");
            linha[1] = rs.getString("rank_ninja");
            linha[2] = rs.getString("titulo");
            linha[3] = rs.getString("rank_missao");
            linha[4] = rs.getString("funcao");
            linha[5] = rs.getDate("data_participacao");
            linha[6] = rs.getString("status");
            lista.add(linha);
        }

        rs.close();
        ps.close();
        con.close();

        return lista;
    }
}

