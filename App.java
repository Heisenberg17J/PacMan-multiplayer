import javax.swing.*;

public class App{
        private Mapa mapa;
        private int vidas = 4;
        private boolean modoSupervivencia;
 
        private final Timer timer;
        private int Index = 0;
        @SuppressWarnings("unused")
        public App(boolean modoSupervivencia){  

        this.modoSupervivencia = modoSupervivencia;
        mapa = new Mapa(1200, 400,Index, modoSupervivencia);

        ConfigurarVentana();

        timer = new Timer(135, e -> {
            mapa.actualizar(); // Llama al método para actualizar la posición de Pacman
            mapa.repaint(); // Vuelve a dibujar el mapa y Pacman
            if(mapa.getGameOver()){
                Perdiste(Index);
            }
            if(Ganaste(mapa.getMapa(), 2)){
                if (Index + 1 == 5) {
                    JOptionPane.showMessageDialog(null, "¡ERES LA BESTIA!");
                    System.exit(0);
                }
                cambiarNivel();
                mapa.setMapa(Index);
            }
        });
        timer.start();
    }

    public static void main(String[] args) {
        new App(true);
    }

    public final void ConfigurarVentana(){
        JFrame ventana = new JFrame();
        ventana.setTitle("Atrapame Si Puedes");
        ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        ventana.add(mapa);
        ventana.pack();
        ventana.setResizable(false);
        ventana.setLocationRelativeTo(null);
        ventana.setVisible(true);
    }

    public boolean Ganaste( int[][] mapa, int target){
        for (int fila = 0; fila < mapa.length; fila++) {
            for (int columna = 0; columna < mapa[fila].length; columna++){
                if (mapa[fila][columna] == target) {
                    return false;
                }
                }
        }
            return true;
        }
        public void setVidasPacman(){
            vidas--;
        }
        public void cambiarNivel(){
            Index ++;
        }
    //Acabar el juego
    public void Perdiste(int Index){
        timer.stop();

        int option = JOptionPane.showConfirmDialog(null, "¿Quieres intentarlo de nuevo", "intentar",JOptionPane.YES_NO_OPTION);
        
        if (option == JOptionPane.YES_OPTION){
            
            if (vidas != 0) {
                setVidasPacman();
                mapa.setMapa(Index);
                mapa.reiniciar();
                timer.start();
                
            }else{
                new App(true);
            }
        }else{
            System.exit(0);
        }
    }
}
