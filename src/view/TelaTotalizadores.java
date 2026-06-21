package view;

import dao.TotalizadorDAO;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class TelaTotalizadores extends JFrame {

    private TotalizadorDAO dao = new TotalizadorDAO();

    private DefaultTableModel modeloAtual;
    private DefaultTableModel modeloHistorico;
    private JTable tabelaAtual;
    private JTable tabelaHistorico;

    public TelaTotalizadores() {
        setTitle("Totalizadores do Sistema");
        setSize(650, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        // Botão de gerar
        JButton btnGerar = new JButton("Gerar e Salvar Totalizadores");
        JPanel painelTopo = new JPanel(new FlowLayout());
        painelTopo.add(btnGerar);

        // Tabela resultado atual
        modeloAtual = new DefaultTableModel(new String[]{"Descrição", "Quantidade"}, 0) {
            public boolean isCellEditable(int row, int col) {
                return false;
            }
        };
        tabelaAtual = new JTable(modeloAtual);

        // Tabela histórico
        modeloHistorico = new DefaultTableModel(new String[]{"Descrição", "Quantidade", "Data/Hora"}, 0) {
            public boolean isCellEditable(int row, int col) {
                return false;
            }
        };
        tabelaHistorico = new JTable(modeloHistorico);

        // Abas
        JTabbedPane abas = new JTabbedPane();
        abas.addTab("Resultado Atual", new JScrollPane(tabelaAtual));
        abas.addTab("Histórico Salvo", new JScrollPane(tabelaHistorico));

        add(painelTopo, BorderLayout.NORTH);
        add(abas, BorderLayout.CENTER);

        // Ação do botão
        btnGerar.addActionListener(e -> gerarTotalizadores());

        carregarHistorico();
    }

    private void gerarTotalizadores() {
        modeloAtual.setRowCount(0);
        try {
            List<Object[]> dados = dao.calcularTotalizadores();

            for (Object[] linha : dados) {
                // Exibe na tabela
                modeloAtual.addRow(linha);

                // Salva cada linha no banco
                dao.salvar((String) linha[0], (Integer) linha[1]);
            }

            JOptionPane.showMessageDialog(this, "Totalizadores gerados e salvos com sucesso!");
            carregarHistorico();

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void carregarHistorico() {
        modeloHistorico.setRowCount(0);
        try {
            List<Object[]> lista = dao.listarHistorico();
            for (Object[] linha : lista) {
                modeloHistorico.addRow(linha);
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }
}
