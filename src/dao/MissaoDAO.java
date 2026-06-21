package dao;

import Connection.Conexao;
import model.Missao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class MissaoDAO {
    public void inserir(Missao missao) throws SQLException {
        String sql = "INSERT INTO tb_missao (titulo, descricao, rank_missao, vila_origem, status)" +
                "VALUES (?,?,?,?,?)";

        Connection con = Conexao.getConexao();
        PreparedStatement ps = con.prepareStatement(sql);

        ps.setString(1, missao.getTitulo());
        ps.setString(2, missao.getDescricao());
        ps.setString(3, missao.getRankMissao());
        ps.setString(4, missao.getVilaOrigem());
        ps.setString(5, missao.getStatus());

        ps.executeUpdate();
        ps.close();
        con.close();
    }
    public void atualizar(Missao missao) throws SQLException {
        String sql= "UPDATE tb_missao SET titulo=? descricao=?, rank_missao=?, vila_origem=?, status=?" +
                "WHERE id=?";

        Connection con = Conexao.getConexao();
        PreparedStatement ps = con.prepareStatement(sql);

        ps.setString(1, missao.getTitulo());
        ps.setString(2, missao.getDescricao());
        ps.setString(3, missao.getRankMissao());
        ps.setString(4, missao.getVilaOrigem());
        ps.setString(5, missao.getStatus());
        ps.setInt(6, missao.getId());

        ps.executeUpdate();
        ps.close();
        con.close();

    }
    public void excluir(int id) throws SQLException {
        String sql = "DELETE FROM tb_missao WHERE id=?";

        Connection con = Conexao.getConexao();
        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, id);

        ps.executeUpdate();
        ps.close();
        con.close();
    }
    public List<Missao> listarTodas() throws  SQLException{
        List<Missao> lista = new ArrayList<>();
        String sql = "SELECT * FROM tb_missao ORDER BY titulo";

        Connection con= Conexao.getConexao();
        PreparedStatement ps= con.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();

        while(rs.next()){
            Missao missao = new Missao();
            missao.setId(rs.getInt("id"));
            missao.setTitulo(rs.getString("titulo"));
            missao.setDescricao(rs.getString("descricao"));
            missao.setRankMissao(rs.getString("rank_missao"));
            missao.setVilaOrigem(rs.getString("vila_origem"));
            missao.setStatus(rs.getString("status"));
            lista.add(missao);
        }
        rs.close();
        ps.close();
        con.close();

        return lista;
    }
    public Missao buscarPorId(int id) throws  SQLException{
        String sql = "SELECT * FROM tb_missao WHERE id=?";

        Connection con = Conexao.getConexao();
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1,id);
        ResultSet rs = ps.executeQuery();

        Missao missao = null;

        if(rs.next()){
            missao = new Missao();
            missao.setId(rs.getInt("id"));
            missao.setTitulo(rs.getString("titulo"));
            missao.setDescricao(rs.getString("descricao"));
            missao.setRankMissao(rs.getString("rank_missao"));
            missao.setVilaOrigem(rs.getString("vila_origem"));
            missao.setStatus(rs.getString("status"));
        }
        rs.close();
        ps.close();
        con.close();

        return missao;
    }
}
