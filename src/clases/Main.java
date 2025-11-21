package clases;

public class Main {
    
   public static void main(String[]args){
       /*
       Se hace el llamado a la clase de Menu para que se abra primero
       */
       Menu menu = new Menu();
       menu.setTitle("PONG");
       menu.setResizable(false);
       menu.setVisible(true);
       menu.setLocationRelativeTo(null);
   }
}