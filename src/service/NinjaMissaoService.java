package service;

import dao.NinjaMissaoDAO;
import model.Missao;
import model.Ninja;
import model.NinjaMissao;

import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;

public class NinjaMissaoService {

    private NinjaMissaoDAO dao = new NinjaMissaoDAO();

    public void vincular(Ninja ninja, Missao missao, String funcao) throws Exception {


        String rankNinja  = ninja.getRankNinja();
        String rankMissao = missao.getRankMissao();

        if (rankNinja.equals("Genin")) {
            if (!rankMissao.equals("D") && !rankMissao.equals("C")) {
                throw new Exception("Genin só pode realizar missões D ou C.");
            }
        } else if (rankNinja.equals("Chunin")) {
            if (!rankMissao.equals("D") && !rankMissao.equals("C") && !rankMissao.equals("B")) {
                throw new Exception("Chunin só pode realizar missões D, C ou B.");
            }
        } else if (rankNinja.equals("Kage")) {
            if (!rankMissao.equals("A") && !rankMissao.equals("S")) {
                throw new Exception("Kage só pode realizar missões A ou S.");
            }
        }

        boolean jaVinculado = dao.existeVinculo(ninja.getId(), missao.getId());
        if (jaVinculado) {
            throw new Exception("Este ninja já está vinculado a esta missão.");
        }

        // Se passou nas duas validações, cria o vínculo
        NinjaMissao nm = new NinjaMissao();
        nm.setIdNinja(ninja.getId());
        nm.setIdMissao(missao.getId());
        nm.setFuncao(funcao);
        nm.setDataParticipacao(LocalDate.now());

        dao.inserir(nm);
    }

    public List<Object[]> listarComDetalhes() throws SQLException {
        return dao.listarComDetalhes();
    }
}
