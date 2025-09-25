package main;

import javax.swing.JButton;
import javax.swing.JFrame;
import java.awt.BorderLayout; // Importe a classe BorderLayout

public class BorderLayoutExemplo {
    public static void main(String[] args) {
        JFrame janela = new JFrame("BorderLayout");
        janela.setSize(800, 800);
        janela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // O JFrame já usa BorderLayout por padrão, mas é bom ser explícito
        janela.setLayout(new BorderLayout());

        // Adiciona um botão em cada região
        janela.add(new JButton("Norte"), BorderLayout.NORTH);
        janela.add(new JButton("Sul"), BorderLayout.SOUTH);
        janela.add(new JButton("Leste"), BorderLayout.EAST);
        janela.add(new JButton("Oeste"), BorderLayout.WEST);
        janela.add(new JButton("Centro"), BorderLayout.CENTER);

        janela.setVisible(true);
    }
}