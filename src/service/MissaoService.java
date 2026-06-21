package service;

import dao.MissaoDAO;
import model.Missao;
import java.sql.SQLException;
import java.util.List;

public class MissaoService {

    private MissaoDAO dao = new MissaoDAO();

    public void cadastrar(Missao missao) throws Exception {
        if (missao.getTitulo().isEmpty()) {
            throw new Exception("Título é obrigatório.");
        }
        if (missao.getVilaOrigem().isEmpty()) {
            throw new Exception("Vila de origem é obrigatória.");
        }
        dao.inserir(missao);
    }

    public void atualizar(Missao missao) throws Exception {
        if (missao.getTitulo().isEmpty()) {
            throw new Exception("Título é obrigatório.");
        }
        if (missao.getVilaOrigem().isEmpty()) {
            throw new Exception("Vila de origem é obrigatória.");
        }
        dao.atualizar(missao);
    }

    public void excluir(int id) throws SQLException {
        dao.excluir(id);
    }

    public List<Missao> listarTodas() throws SQLException {
        return dao.listarTodas();
    }

    public Missao buscarPorId(int id) throws SQLException {
        return dao.buscarPorId(id);
    }
}