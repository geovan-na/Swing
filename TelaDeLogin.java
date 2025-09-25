package main;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class TelaDeLogin {
    public static void main(String[] args) {
        JFrame janela = new JFrame("Login");
        janela.setSize(300, 200);
        janela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        janela.setLayout(new BorderLayout());

        JPanel painelCampos = new JPanel(new GridLayout(2, 2, 5, 5));
        JLabel labelUsuario = new JLabel("Usuário:");
        JTextField campoUsuario = new JTextField(15);
        JLabel labelSenha = new JLabel("Senha:");
        JPasswordField campoSenha = new JPasswordField(15);
        painelCampos.add(labelUsuario);
        painelCampos.add(campoUsuario);
        painelCampos.add(labelSenha);
        painelCampos.add(campoSenha);

        JPanel painelBotoes = new JPanel(new FlowLayout());
        JButton botaoLogin = new JButton("Login");
        JButton botaoCancelar = new JButton("Cancelar");
        painelBotoes.add(botaoLogin);
        painelBotoes.add(botaoCancelar);

        // --- AQUI COMEÇA O TRATAMENTO DE EVENTOS ---
        
        // Adiciona um ActionListener ao botão de Login
        botaoLogin.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Código que será executado ao clicar no botão
                String usuario = campoUsuario.getText();
                String senha = new String(campoSenha.getPassword());
                
                // Exibe uma caixa de diálogo (JOptionPane) com os dados
                JOptionPane.showMessageDialog(janela, 
                    "Usuário: " + usuario + "\nSenha: " + senha,
                    "Dados do Login", 
                    JOptionPane.INFORMATION_MESSAGE);
            }
        });
        
        // Adiciona uma ação para o botão Cancelar
        botaoCancelar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Limpa os campos de texto
                campoUsuario.setText("");
                campoSenha.setText("");
            }
        });

        // --- FIM DO TRATAMENTO DE EVENTOS ---

        janela.add(painelCampos, BorderLayout.CENTER);
        janela.add(painelBotoes, BorderLayout.SOUTH);
        janela.setVisible(true);
    }
}