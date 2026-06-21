package view;

import model.Missao;
import service.MissaoService;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class TelaCadastroMissao extends JFrame {

    private MissaoService service = new MissaoService();

    private JTextField txtTitulo;
    private JTextField txtVilaOrigem;
    private JTextArea txtDescricao;
    private JComboBox<String> cbRank;
    private JComboBox<String> cbStatus;
    private JTable tabela;
    private DefaultTableModel modeloTabela;
    private int idSelecionado = -1;

    public TelaCadastroMissao() {
        setTitle("Cadastro de Missões");
        setSize(800, 550);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        // Painel do formulário
        JPanel painelForm = new JPanel(new GridLayout(6, 2, 5, 5));
        painelForm.setBorder(BorderFactory.createTitledBorder("Dados da Missão"));

        txtTitulo    = new JTextField();
        txtVilaOrigem= new JTextField();
        txtDescricao = new JTextArea(3, 20);
        txtDescricao.setLineWrap(true);
        cbRank   = new JComboBox<>(new String[]{"D", "C", "B", "A", "S"});
        cbStatus = new JComboBox<>(new String[]{"Aberta", "Em andamento", "Concluída", "Cancelada"});

        painelForm.add(new JLabel("Título:"));
        painelForm.add(txtTitulo);
        painelForm.add(new JLabel("Vila Origem:"));
        painelForm.add(txtVilaOrigem);
        painelForm.add(new JLabel("Rank:"));
        painelForm.add(cbRank);
        painelForm.add(new JLabel("Status:"));
        painelForm.add(cbStatus);
        painelForm.add(new JLabel("Descrição:"));
        painelForm.add(new JScrollPane(txtDescricao));

        // Painel dos botões
        JPanel painelBotoes= new JPanel(new FlowLayout());
        JButton btnNovo= new JButton("Novo");
        JButton btnSalvar= new JButton("Salvar");
        JButton btnEditar= new JButton("Editar");
        JButton btnExcluir= new JButton("Excluir");
        painelBotoes.add(btnNovo);
        painelBotoes.add(btnSalvar);
        painelBotoes.add(btnEditar);
        painelBotoes.add(btnExcluir);

        // Tabela
        String[] colunas = {"ID", "Título", "Rank", "Vila Origem", "Status"};
        modeloTabela = new DefaultTableModel(colunas, 0) {
            public boolean isCellEditable(int row, int col) {
                return false;
            }
        };

        tabela = new JTable(modeloTabela);
        tabela.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        JScrollPane scroll = new JScrollPane(tabela);

        // Painel topo
        JPanel painelTopo = new JPanel(new BorderLayout());
        painelTopo.add(painelForm, BorderLayout.CENTER);
        painelTopo.add(painelBotoes, BorderLayout.SOUTH);

        add(painelTopo, BorderLayout.NORTH);
        add(scroll, BorderLayout.CENTER);

        // Ações dos botões
        btnNovo.addActionListener(e -> limpar());
        btnSalvar.addActionListener(e -> salvar());
        btnEditar.addActionListener(e -> prepararEdicao());
        btnExcluir.addActionListener(e -> excluir());

        // Ao clicar na tabela preenche o formulário
        tabela.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                preencherFormulario();
            }
        });

        carregarTabela();
    }

    private void salvar() {
        try {
            Missao missao = new Missao();
            missao.setTitulo(txtTitulo.getText());
            missao.setVilaOrigem(txtVilaOrigem.getText());
            missao.setDescricao(txtDescricao.getText());
            missao.setRankMissao((String) cbRank.getSelectedItem());
            missao.setStatus((String) cbStatus.getSelectedItem());

            if (idSelecionado == -1) {
                service.cadastrar(missao);
                JOptionPane.showMessageDialog(this, "Missão cadastrada com sucesso!");
            } else {
                missao.setId(idSelecionado);
                service.atualizar(missao);
                JOptionPane.showMessageDialog(this, "Missão atualizada com sucesso!");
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
            JOptionPane.showMessageDialog(this, "Selecione uma missão na tabela.");
            return;
        }
        idSelecionado = (int) modeloTabela.getValueAt(linhaSelecionada, 0);
        JOptionPane.showMessageDialog(this, " Altere os campos da missao selecionada e clique em Salvar.");
    }

    private void excluir() {
        int linhaSelecionada = tabela.getSelectedRow();
        if (linhaSelecionada == -1) {
            JOptionPane.showMessageDialog(this, "Selecione uma missão na tabela.");
            return;
        }

        int confirmacao = JOptionPane.showConfirmDialog(this, "Deseja excluir esta missão?", "Confirmar", JOptionPane.YES_NO_OPTION);
        if (confirmacao == JOptionPane.YES_OPTION) {
            try {
                int id = (int) modeloTabela.getValueAt(linhaSelecionada, 0);
                service.excluir(id);
                JOptionPane.showMessageDialog(this, "Missão excluída!");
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

        txtTitulo.setText((String) modeloTabela.getValueAt(linhaSelecionada, 1));
        cbRank.setSelectedItem(modeloTabela.getValueAt(linhaSelecionada, 2));
        txtVilaOrigem.setText((String) modeloTabela.getValueAt(linhaSelecionada, 3));
        cbStatus.setSelectedItem(modeloTabela.getValueAt(linhaSelecionada, 4));

        // Busca a descrição completa no banco pois ela não aparece na tabela
        try {
            Missao missao = service.buscarPorId(idSelecionado);
            if (missao != null) {
                txtDescricao.setText(missao.getDescricao());
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void limpar() {
        idSelecionado = -1;
        txtTitulo.setText("");
        txtVilaOrigem.setText("");
        txtDescricao.setText("");
        cbRank.setSelectedIndex(0);
        cbStatus.setSelectedIndex(0);
        tabela.clearSelection();
    }

    private void carregarTabela() {
        modeloTabela.setRowCount(0);
        try {
            List<Missao> lista = service.listarTodas();
            for (Missao m : lista) {
                modeloTabela.addRow(new Object[]{
                        m.getId(),
                        m.getTitulo(),
                        m.getRankMissao(),
                        m.getVilaOrigem(),
                        m.getStatus()
                });
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }
}