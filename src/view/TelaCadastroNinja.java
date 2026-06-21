package view;

import model.Ninja;
import service.NinjaService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class TelaCadastroNinja extends JFrame {

    private NinjaService service = new NinjaService();

    private JTextField txtNome;
    private JTextField txtVila;
    private JTextField txtCla;
    private JComboBox<String> cbRank;
    private JComboBox<String> cbChakra;
    private JComboBox<String> cbStatus;
    private JTable tabela;
    private DefaultTableModel modeloTabela;
    private int idSelecionado = -1;

    public TelaCadastroNinja() {
        setTitle("Cadastro de Ninjas");
        setSize(800, 550);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        // Painel do formulário
        JPanel painelForm = new JPanel(new GridLayout(6, 2, 5, 5));
        painelForm.setBorder(BorderFactory.createTitledBorder("Dados do Ninja"));

        txtNome= new JTextField();
        txtVila= new JTextField();
        txtCla= new JTextField();
        cbRank= new JComboBox<>(new String[]{"Genin", "Chunin", "Jounin", "Kage"});
        cbChakra= new JComboBox<>(new String[]{"Vento", "Raio", "Terra", "Fogo", "Água", "Areia"});
        cbStatus= new JComboBox<>(new String[]{"Ativo", "Inativo"});

        painelForm.add(new JLabel("Nome:"));
        painelForm.add(txtNome);
        painelForm.add(new JLabel("Vila:"));
        painelForm.add(txtVila);
        painelForm.add(new JLabel("Clã:"));
        painelForm.add(txtCla);
        painelForm.add(new JLabel("Rank:"));
        painelForm.add(cbRank);
        painelForm.add(new JLabel("Chakra:"));
        painelForm.add(cbChakra);
        painelForm.add(new JLabel("Status:"));
        painelForm.add(cbStatus);

        // Painel dos botões
        JPanel painelBotoes= new JPanel(new FlowLayout());
        JButton btnSalvar= new JButton("Salvar");
        JButton btnEditar= new JButton("Editar");
        JButton btnExcluir= new JButton("Excluir");
        JButton btnNovo= new JButton("Novo");
        painelBotoes.add(btnNovo);
        painelBotoes.add(btnSalvar);
        painelBotoes.add(btnEditar);
        painelBotoes.add(btnExcluir);

        // Tabela
        String[] colunas = {"ID", "Nome", "Vila", "Clã", "Rank", "Chakra", "Status"};
        modeloTabela = new DefaultTableModel(colunas, 0) {
            public boolean isCellEditable(int row, int col) {
                return false;
            }
        };
        tabela= new JTable(modeloTabela);
        tabela.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        JScrollPane scroll = new JScrollPane(tabela);

        // Painel topo (formulário + botões)
        JPanel painelTopo = new JPanel(new BorderLayout());
        painelTopo.add(painelForm, BorderLayout.CENTER);
        painelTopo.add(painelBotoes, BorderLayout.SOUTH);

        // Adiciona tudo na janela
        add(painelTopo, BorderLayout.NORTH);
        add(scroll, BorderLayout.CENTER);

        // Ações dos botões
        btnSalvar.addActionListener(e -> salvar());
        btnNovo.addActionListener(e -> limpar());
        btnEditar.addActionListener(e -> prepararEdicao());
        btnExcluir.addActionListener(e -> excluir());

        // Ao clicar na tabela, preenche o formulário
        tabela.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                preencherFormulario();
            }
        });

        carregarTabela();
    }

    private void salvar() {
        try {
            Ninja ninja = new Ninja();
            ninja.setNome(txtNome.getText());
            ninja.setVila(txtVila.getText());
            ninja.setCla(txtCla.getText());
            ninja.setRankNinja((String) cbRank.getSelectedItem());
            ninja.setNaturezaChakra((String) cbChakra.getSelectedItem());
            ninja.setStatus((String) cbStatus.getSelectedItem());

            if (idSelecionado == -1) {
                service.cadastrar(ninja);
                JOptionPane.showMessageDialog(this, "Ninja cadastrado!");
            } else {
                ninja.setId(idSelecionado);
                service.atualizar(ninja);
                JOptionPane.showMessageDialog(this, "Ninja atualizado!");
            }

            limpar();
            carregarTabela();

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void prepararEdicao() {
        int linhaSelecionada = tabela.getSelectedRow();
        if (linhaSelecionada == -1) {
            JOptionPane.showMessageDialog(this, "Selecione um ninja na tabela.");
            return;
        }
        idSelecionado = (int) modeloTabela.getValueAt(linhaSelecionada, 0);
        JOptionPane.showMessageDialog(this,
                "Altere os campos do ninja que deseja alterar e clique em Salvar.");
    }

    private void excluir() {
        int linhaSelecionada = tabela.getSelectedRow();
        if (linhaSelecionada == -1) {
            JOptionPane.showMessageDialog(this,
                    "Selecione um ninja na tabela.");
            return;
        }

        int confirmacao = JOptionPane.showConfirmDialog(this, "Deseja excluir este ninja?", "Confirmar", JOptionPane.YES_NO_OPTION);
        if (confirmacao == JOptionPane.YES_OPTION) {
            try {
                int id = (int) modeloTabela.getValueAt(linhaSelecionada, 0);
                service.excluir(id);
                JOptionPane.showMessageDialog(this, "Ninja excluído!");
                limpar();
                carregarTabela();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void preencherFormulario() {
        int linhaSelecionada = tabela.getSelectedRow();
        if (linhaSelecionada == -1) return;

        txtNome.setText((String)modeloTabela.getValueAt(linhaSelecionada, 1));
        txtVila.setText((String)modeloTabela.getValueAt(linhaSelecionada, 2));
        txtCla.setText((String)modeloTabela.getValueAt(linhaSelecionada, 3));
        cbRank.setSelectedItem(modeloTabela.getValueAt(linhaSelecionada, 4));
        cbChakra.setSelectedItem(modeloTabela.getValueAt(linhaSelecionada, 5));
        cbStatus.setSelectedItem(modeloTabela.getValueAt(linhaSelecionada, 6));
    }

    private void limpar() {
        idSelecionado = -1;
        txtNome.setText("");
        txtVila.setText("");
        txtCla.setText("");
        cbRank.setSelectedIndex(0);
        cbChakra.setSelectedIndex(0);
        cbStatus.setSelectedIndex(0);
        tabela.clearSelection();
    }

    private void carregarTabela() {
        modeloTabela.setRowCount(0);
        try {
            List<Ninja> lista = service.listarTodos();
            for (Ninja n : lista) {
                modeloTabela.addRow(new Object[]{
                        n.getId(),
                        n.getNome(),
                        n.getVila(),
                        n.getCla(),
                        n.getRankNinja(),
                        n.getNaturezaChakra(),
                        n.getStatus()
                });
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Erro",
                    JOptionPane.ERROR_MESSAGE);
        }
    }
}