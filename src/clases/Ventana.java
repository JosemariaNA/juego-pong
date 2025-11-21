package clases;

import javax.swing.JFrame;

public class Ventana {
    final static int ANCHO = 800;
    final static int ALTO = 500;
    
    public Ventana(){
    JFrame ventana = new JFrame();
    ventana.setTitle("PONG");
    ventana.setSize(ANCHO, ALTO);
    ventana.setBounds(0,0,ANCHO,ALTO);
    ventana.setVisible(true);
    ventana.setResizable(false);
    ventana.setLocationRelativeTo(null);
    ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    
    Gameplay gameplay = new Gameplay();
    ventana.add(gameplay);
    }
}
