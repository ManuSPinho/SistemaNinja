package view;

import javax.swing.*;
import java.awt.*;

public class TelaPrincipal extends JFrame {

    public TelaPrincipal() {
        setTitle("Sistema de Ninjas");
        setSize(500, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        // Painel principal
        JPanel painel = new JPanel();
        painel.setLayout(new GridLayout(3, 2, 10, 10));
        painel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Botões
        JButton btnNinjas= new JButton("Cadastro de Ninjas");
        JButton btnMissoes= new JButton("Cadastro de Missões");
        JButton btnVincular= new JButton("Vincular Ninja/Missão");
        JButton btnTotalizador= new JButton("Totalizadores");
        JButton btnViews= new JButton("Consulta de Views");
        JButton btnSair= new JButton("Sair");

        painel.add(btnNinjas);
        painel.add(btnMissoes);
        painel.add(btnVincular);
        painel.add(btnTotalizador);
        painel.add(btnViews);
        painel.add(btnSair);

        add(painel);

        // Ações dos botões
        btnNinjas.addActionListener(e -> {
            TelaCadastroNinja tela = new TelaCadastroNinja();
            tela.setVisible(true);
        });

        btnMissoes.addActionListener(e -> {
            TelaCadastroMissao tela = new TelaCadastroMissao();
            tela.setVisible(true);
        });

        btnVincular.addActionListener(e -> {
            TelaVincularMissao tela = new TelaVincularMissao();
            tela.setVisible(true);
        });

        btnTotalizador.addActionListener(e -> {
            TelaTotalizadores tela= new TelaTotalizadores();
            tela.setVisible(true);
        });

        btnViews.addActionListener(e -> {
            TelaConsultaViews tela = new TelaConsultaViews();
            tela.setVisible(true);
        });

        btnSair.addActionListener(e -> {
            System.exit(0);
        });
    }

    public static void main(String[] args) {
        TelaPrincipal tela = new TelaPrincipal();
        tela.setVisible(true);
    }
}