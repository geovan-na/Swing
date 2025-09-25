package main;

import javax.swing.JButton;
import javax.swing.JFrame;
import java.awt.FlowLayout; // Importe a classe FlowLayout

public class FlowLayoutExemplo {
    public static void main(String[] args) {
        JFrame janela = new JFrame("FlowLayout");
        janela.setSize(700,900);
        janela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Define o Layout da janela para FlowLayout
        janela.setLayout(new FlowLayout());

        // Adiciona vários botões
        janela.add(new JButton("Botão 1"));
        janela.add(new JButton("Botão 2"));
        janela.add(new JButton("Botão 3"));
        janela.add(new JButton("Botão 4"));
        janela.add(new JButton("Botão 5"));

        janela.setVisible(true);
    }
}
