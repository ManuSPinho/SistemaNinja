package view;

import dao.ViewsDAO;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class TelaConsultaViews extends JFrame {

    private ViewsDAO dao = new ViewsDAO();

    private JTable tabela;
    private DefaultTableModel modeloTabela;
    private JLabel lblQuantidade;

    public TelaConsultaViews() {
        setTitle("Consulta de Views");
        setSize(850, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        // Painel do topo
        JPanel painelTopo = new JPanel(new FlowLayout(FlowLayout.LEFT));

        JLabel lblView = new JLabel("Selecione a view:");
        JComboBox<String> cbViews = new JComboBox<>(new String[]{
                "Ninjas e suas missoes",
                "Total de ninjas por vila",
                "Total de missoes por rank",
                "Missoes sem ninjas"
        });
        JButton btnConsultar = new JButton("Consultar");
        lblQuantidade = new JLabel("");

        painelTopo.add(lblView);
        painelTopo.add(cbViews);
        painelTopo.add(btnConsultar);
        painelTopo.add(lblQuantidade);

        // Tabela
        modeloTabela = new DefaultTableModel() {
            public boolean isCellEditable(int row, int col) {
                return false;
            }
        };
        tabela = new JTable(modeloTabela);
        JScrollPane scroll = new JScrollPane(tabela);

        add(painelTopo, BorderLayout.NORTH);
        add(scroll, BorderLayout.CENTER);

        // Ação do botão
        btnConsultar.addActionListener(e -> {
            int indice = cbViews.getSelectedIndex();
            String[] views = {
                    "vw_ninja_missoes",
                    "vw_total_ninjas_por_vila",
                    "vw_total_missoes_por_rank",
                    "vw_missoes_sem_ninjas"
            };
            consultarView(views[indice]);
        });
    }

    private void consultarView(String nomeView) {
        modeloTabela.setRowCount(0);
        modeloTabela.setColumnCount(0);

        try {
            // Busca os nomes das colunas da view
            String[] colunas = dao.obterColunas(nomeView);
            for (String coluna : colunas) {
                modeloTabela.addColumn(coluna);
            }

            // Busca os dados da view
            List<Object[]> linhas = dao.consultarView(nomeView);
            for (Object[] linha : linhas) {
                modeloTabela.addRow(linha);
            }

            lblQuantidade.setText("(" + linhas.size() + " registros encontrados)");

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }
}