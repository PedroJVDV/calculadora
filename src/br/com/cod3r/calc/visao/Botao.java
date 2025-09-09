package br.com.cod3r.calc.visao;

import javax.swing.*;
import java.awt.*;

public class Botao extends JButton {

    public Botao(String texto, Color cor) {
       setText(texto);
       setOpaque(true);
       setBackground(cor);
       setForeground(Color.WHITE);
       setFont(new Font("courrier",Font.PLAIN,25));
       setBorder(BorderFactory.createLineBorder(Color.BLACK));

    }
}
