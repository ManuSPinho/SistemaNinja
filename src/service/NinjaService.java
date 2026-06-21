package service;

import dao.NinjaDAO;
import model.Ninja;

import java.sql.SQLException;
import java.util.List;

public class NinjaService {

    private NinjaDAO dao = new NinjaDAO();

    public void cadastrar(Ninja ninja) throws Exception {
        if (ninja.getNome().isEmpty()) {
            throw new Exception("Nome é obrigatório.");
        }
        if (ninja.getVila().isEmpty()) {
            throw new Exception("Vila é obrigatória.");
        }
        if (ninja.getCla().isEmpty()) {
            throw new Exception("Clã é obrigatório.");
        }
        dao.inserir(ninja);
    }

    public void atualizar(Ninja ninja) throws Exception {
        if (ninja.getNome().isEmpty()) {
            throw new Exception("Nome é obrigatório.");
        }
        if (ninja.getVila().isEmpty()) {
            throw new Exception("Vila é obrigatória.");
        }
        if (ninja.getCla().isEmpty()) {
            throw new Exception("Clã é obrigatório.");
        }
        dao.atualizar(ninja);
    }

    public void excluir(int id) throws SQLException {
        dao.excluir(id);
    }

    public List<Ninja> listarTodos() throws SQLException {
        return dao.listarTodos();
    }

    public Ninja buscarPorId(int id) throws SQLException {
        return dao.buscarPorId(id);
    }
}