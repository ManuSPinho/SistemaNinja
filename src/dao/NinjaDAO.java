package dao;

import Connection.Conexao;
import model.Ninja;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;


public class NinjaDAO {

    public void inserir(Ninja ninja)throws SQLException {
        String sql = "INSERT INTO tb_ninja (nome, vila, cla, rank_ninja, natureza_chakra,status)" +
                "VALUES (?,?,?,?,?,?)";

        Connection con = Conexao.getConexao();
        PreparedStatement ps = con.prepareStatement(sql);

        ps.setString(1, ninja.getNome());
        ps.setString(2, ninja.getVila());
        ps.setString(3, ninja.getCla());
        ps.setString(4, ninja.getRankNinja());
        ps.setString(5, ninja.getNaturezaChakra());
        ps.setString(6, ninja.getStatus());

        ps.executeUpdate();
        ps.close();
        con.close();
    }
    public void atualizar(Ninja ninja) throws SQLException{
        String sql= "UPDATE tb_ninja SET nome= ?, vila=?, cla=? rank_ninja=?, natureza_chakra=?, status=? " +
                    "WHERE id=?";

        Connection con= Conexao.getConexao();
        PreparedStatement ps = con.prepareStatement(sql);

        ps.setString(1, ninja.getNome());
        ps.setString(2, ninja.getVila());
        ps.setString(3, ninja.getCla());
        ps.setString(4, ninja.getRankNinja());
        ps.setString(5, ninja.getNaturezaChakra());
        ps.setString(6, ninja.getStatus());
        ps.setInt(7,ninja.getId());

        ps.executeUpdate();
        ps.close();
        con.close();

    }
    public void excluir(int id) throws SQLException {
        String sql = "DELETE FROM tb_ninja WHERE id=?";

        Connection con = Conexao.getConexao();
        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1,id);
        ps.executeUpdate();
        ps.close();
        con.close();
    }
    public List<Ninja> listarTodos() throws SQLException {
        List<Ninja> lista = new ArrayList<>();
        String sql = "SELECT * FROM tb_ninja ORDER BY nome";

        Connection con = Conexao.getConexao();
        PreparedStatement ps = con.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            Ninja ninja = new Ninja();
            ninja.setId(rs.getInt("id"));
            ninja.setNome(rs.getString("nome"));
            ninja.setVila(rs.getString("vila"));
            ninja.setCla(rs.getString("cla"));
            ninja.setRankNinja(rs.getString("rank_ninja"));
            ninja.setNaturezaChakra(rs.getString("natureza_chakra"));
            ninja.setStatus(rs.getString("status"));
            lista.add(ninja);
        }

        rs.close();
        ps.close();
        con.close();

        return lista;
    }
    public Ninja buscarPorId(int id) throws SQLException{
        String sql = "SELECT FROM tb_ninja WHERE id=?";

        Connection con= Conexao.getConexao();
        PreparedStatement ps= con.prepareStatement(sql);
        ps.setInt(1,id);
        ResultSet rs = ps.executeQuery();

        Ninja ninja = null;

        if(rs.next()){
            ninja.setId(rs.getInt("id"));
            ninja.setNome(rs.getString("nome"));
            ninja.setVila(rs.getString("vila"));
            ninja.setCla(rs.getString("cla"));
            ninja.setRankNinja(rs.getString("rank_ninja"));
            ninja.setNaturezaChakra(rs.getString("natureza_chakra"));
            ninja.setStatus(rs.getString("status"));
        }

        rs.close();
        ps.close();
        con.close();

        return ninja;
    }

}
