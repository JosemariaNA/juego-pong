package clases;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Rectangle;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import javax.swing.JPanel;
import javax.swing.Timer;

public class Gameplay extends JPanel implements KeyListener, ActionListener{
    
    //Variables para iniciar y parar el juego
    private boolean juego = false;
    public boolean gameover = false;
    
    //Variables para los puntajes
    private int score1 = 0;
    private int score2 = 0;
    
    //Tiempo de actualizacion al "pintar" la pantalla
    private Timer timer;
    private int tiempo = 7;
    
    //Variables de los jugadores (Raquetas)
    private int jugador1X = Ventana.ANCHO -35;
    private int jugador1Y = Ventana.ALTO/2 -75;
    private int jugador2X = 5;
    private int jugador2Y = Ventana.ALTO/2 -75;
    
    //Variables de la bola
    private int bolaX= 380;
    private int bolaY= 220;
    private int dirBolaX = 4;
    private int dirBolaY = 5;
    
    //Variables para el uso de teclado
    private boolean up1 = false;
    private boolean up2 = false;
    private boolean down1 = false;
    private boolean down2 = false;
    
    public Gameplay(){
        timer = new Timer(tiempo, this);
        timer.start();
        setFocusable(true);
        addKeyListener(this);
    }
    
    public void paint(Graphics g){
        
        moverBola();
        moverjugadores();
        colisiones();
        
        //Fondo
        g.setColor(Color.BLACK);
        g.fillRect(0, 0, Ventana.ANCHO, Ventana.ANCHO);
        
        //Jugador 1
        g.setColor(Color.WHITE);
        g.fillRect(jugador1X, jugador1Y, 15, 100);
        
        //Jugador 2
        g.setColor(Color.WHITE);
        g.fillRect(jugador2X, jugador2Y, 15, 100);
        
        //LINEA CENTRAL
        g.setColor(Color.WHITE);
        for (int linea=-25; linea<460; linea++){
            linea+=30;
        g.fillRect(389,linea, 1, 15);
        }
        
        //Bola
        g.setColor(Color.RED);
        g.fillOval(bolaX, bolaY, 20, 20);
        
        //Puntuación
        g.setColor(Color.GREEN);
        g.setFont(new Font("Consola", Font.PLAIN, 22));
        g.drawString("SCORE: " + score1, 30, 20);
        g.drawString("SCORE: " + score2, 660, 20);
        
        //Mensaje inicio
        if (!juego && !gameover){
            g.drawString("Presione ENTER para iniciar", 265, 400);
        }
        //Mensaje cuando acaba el juego
        if(gameover){
            if (score1>score2){
                g.drawString("JUGADOR 1 HA GANADO", 265,100);
                g.drawString("Presione ENTER para reiniciar", 240,400);
            }else{
                g.drawString("JUGADOR 2 HA GANADO", 265,100);
                g.drawString("Presione ENTER para reiniciar", 240,400);
            }
        }
    }
    public void moverBola(){
        if (juego){
            bolaX += dirBolaX;
            bolaY += dirBolaY;
            if(bolaX > 800-30){
                dirBolaX = -dirBolaX; //Rebote la bola si choca el borde
                score1++; //Aumente el contador de puntuación
                bolaX= 380;
                bolaY= 220;
                if (score1==5){ //Si llega a 5 acaba el juego
                gameover();
                }
            }
            if(bolaX < 0){ 
                dirBolaX = -dirBolaX; //Rebote la bola si choca el borde
                score2++; //Aumenete el contador de puntuación
                bolaX= 380;
                bolaY= 220;
                if (score2==5){ //Si llega a 5 acaba el juego
                gameover();
                }
            }
            if(bolaY < 0){ 
                dirBolaY= -dirBolaY; //Rebote la bola si choca el borde
            }
            if(bolaY > 500-50){ 
                dirBolaY = -dirBolaY; //Rebote la bola si choca el borde
            }
        }
    }
    
    public void moverjugadores(){
        if(juego){
            if(up1){
                if(jugador1Y <10){
                    jugador1Y = 10;
                }else{
                    jugador1Y -=3;
                }
            }
            if(down1){
                if(jugador1Y >360){
                    jugador1Y = 360;
                }else{
                    jugador1Y +=3;
                }
            }
            if(up2){
                if(jugador2Y <10){
                    jugador2Y = 10;
                }else{
                    jugador2Y -=3;
                }
            }
            if(down2){
                if(jugador2Y >360){
                    jugador2Y = 360;
                }else{
                    jugador2Y +=3;
                }
            }
            
        }
    }
    
    //Si la pelota choca con alguna raqueta rebote
    public void colisiones(){
        if(new Rectangle(bolaX, bolaY, 20,20).intersects(new Rectangle(jugador1X, jugador1Y, 15,100))){
            dirBolaX = -dirBolaX; 
        }
        if(new Rectangle(bolaX, bolaY, 20,20).intersects(new Rectangle(jugador2X, jugador2Y, 15,100))){
            dirBolaX = -dirBolaX;
        }
    }
    
    
    //Reinicia el juego a sus valores iniciales
    public void reiniciar(){
    juego = true;
    gameover = false;
    
    score1 = 0;
    score2 = 0;
    
    jugador1X = Ventana.ANCHO -35;
    jugador1Y = Ventana.ALTO/2 -75;
    jugador2X = 5;
    jugador2Y = Ventana.ALTO/2 -75;
    
    bolaX= 380;
    bolaY= 220;
    
    dirBolaX = 4;
    dirBolaY = 5;

    up1 = false;
    up2 = false;
    down1 = false;
    down2 = false;
    
    timer.start();
    }
    
    //Acaba el juego
    public void gameover(){
        gameover = true;
        juego = false;
        timer.stop();
    }
    
    @Override
    public void actionPerformed(ActionEvent e) {
        repaint();
        timer.start();
    }
    
    //Si se presiona una tecla se ejecute una acción
    @Override
    public void keyPressed(KeyEvent e) {
        if(e.getKeyCode() == KeyEvent.VK_UP){
            up1 = true;
        }
        if(e.getKeyCode() == KeyEvent.VK_DOWN){
            down1 = true;
        }
        if(e.getKeyCode() == KeyEvent.VK_W){
            up2 = true;
        }
        if(e.getKeyCode() == KeyEvent.VK_S){
            down2 = true;
        }
        if(e.getKeyCode() == KeyEvent.VK_ENTER){
            juego = true;
            if (gameover){
                reiniciar();
            }
        }
    }
    
    //Si se deje de presionar una tecla se detenga la acción
    @Override
    public void keyReleased(KeyEvent e) {
        if(e.getKeyCode() == KeyEvent.VK_UP){
            up1 = false;
        }
        if(e.getKeyCode() == KeyEvent.VK_DOWN){
            down1 = false;
        }
        if(e.getKeyCode() == KeyEvent.VK_W){
            up2 = false;
        }
        if(e.getKeyCode() == KeyEvent.VK_S){
            down2 = false;
        }
    }
    
    @Override
    public void keyTyped(KeyEvent e) {}

}
