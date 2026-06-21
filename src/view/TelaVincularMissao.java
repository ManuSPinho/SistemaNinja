package view;

import model.Missao;
import model.Ninja;
import service.MissaoService;
import service.NinjaService;
import service.NinjaMissaoService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class TelaVincularMissao extends JFrame {

    private NinjaService ninjaService       = new NinjaService();
    private MissaoService missaoService     = new MissaoService();
    private NinjaMissaoService vincService  = new NinjaMissaoService();

    private JComboBox<Ninja> cbNinja;
    private JComboBox<Missao> cbMissao;
    private JComboBox<String> cbFuncao;
    private JTable tabela;
    private DefaultTableModel modeloTabela;

    public TelaVincularMissao() {
        setTitle("Vincular Ninja e Missão");
        setSize(800, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        // Painel do formulário
        JPanel painelForm = new JPanel(new GridLayout(3, 2, 5, 5));
        painelForm.setBorder(BorderFactory.createTitledBorder("Novo Vínculo"));

        cbNinja  = new JComboBox<>();
        cbMissao = new JComboBox<>();
        cbFuncao = new JComboBox<>(new String[]{
                "Líder", "Ataque", "Suporte", "Sensorial", "Médico", "Defesa"
        });

        painelForm.add(new JLabel("Ninja:"));
        painelForm.add(cbNinja);
        painelForm.add(new JLabel("Missão:"));
        painelForm.add(cbMissao);
        painelForm.add(new JLabel("Função:"));
        painelForm.add(cbFuncao);

        // Painel dos botões
        JPanel painelBotoes = new JPanel(new FlowLayout());
        JButton btnVincular  = new JButton("Vincular");
        JButton btnAtualizar = new JButton("Atualizar Lista");
        painelBotoes.add(btnVincular);
        painelBotoes.add(btnAtualizar);

        // Tabela
        String[] colunas = {"Ninja", "Rank Ninja", "Missão", "Rank Missão", "Função", "Data", "Status"};
        modeloTabela = new DefaultTableModel(colunas, 0) {
            public boolean isCellEditable(int row, int col) {
                return false;
            }
        };
        tabela = new JTable(modeloTabela);
        JScrollPane scroll = new JScrollPane(tabela);

        // Painel topo
        JPanel painelTopo = new JPanel(new BorderLayout());
        painelTopo.add(painelForm, BorderLayout.CENTER);
        painelTopo.add(painelBotoes, BorderLayout.SOUTH);

        add(painelTopo, BorderLayout.NORTH);
        add(scroll, BorderLayout.CENTER);

        // Ações dos botões
        btnVincular.addActionListener(e -> vincular());
        btnAtualizar.addActionListener(e -> {
            carregarCombos();
            carregarTabela();
        });

        carregarCombos();
        carregarTabela();
    }

    private void vincular() {
        Ninja ninja   = (Ninja)  cbNinja.getSelectedItem();
        Missao missao = (Missao) cbMissao.getSelectedItem();
        String funcao = (String) cbFuncao.getSelectedItem();

        if (ninja == null || missao == null) {
            JOptionPane.showMessageDialog(this, "Selecione um ninja e uma missão.");
            return;
        }

        try {
            vincService.vincular(ninja, missao, funcao);
            JOptionPane.showMessageDialog(this, "Vínculo realizado com sucesso!");
            carregarTabela();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Atenção", JOptionPane.WARNING_MESSAGE);
        }
    }

    private void carregarCombos() {
        try {
            cbNinja.removeAllItems();
            List<Ninja> ninjas = ninjaService.listarTodos();
            for (Ninja n : ninjas) {
                cbNinja.addItem(n);
            }

            cbMissao.removeAllItems();
            List<Missao> missoes = missaoService.listarTodas();
            for (Missao m : missoes) {
                cbMissao.addItem(m);
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void carregarTabela() {
        modeloTabela.setRowCount(0);
        try {
            List<Object[]> lista = vincService.listarComDetalhes();
            for (Object[] linha : lista) {
                modeloTabela.addRow(linha);
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }
}