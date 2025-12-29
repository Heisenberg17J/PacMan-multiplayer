import java.awt.*;
import java.util.ArrayList;
import javax.swing.JPanel;

public class Mapa extends JPanel{
    private final int ANCHO;
    private final int LARGO;
    private final PacMan pacman1;
    private PacMan pacman2;
    private final ControladorPacman controles;
    private final ArrayList<Fantasma> fantasmas;
    private final Mapas mapas;
    private int[][] mapa;
    private Boolean GameOver = false;
    private int puntuacion = 0;
            
    public Mapa(int ancho, int largo, int mapaIndex, boolean modoJuego){
            this.ANCHO = ancho;
            this.LARGO = largo;
            this.setPreferredSize(new Dimension(ANCHO,LARGO));
            this.setBackground(Color.BLACK);
            mapas = new Mapas();
            this.mapa = mapas.getMapa(mapaIndex);
    
            pacman1 = new PacMan(1, 1, 40);
            pacman2 = new PacMan(1, 3,40);
            controles = new ControladorPacman(pacman1, pacman2);
            
            fantasmas = new ArrayList<>();
    
            inicializarFantasmas();
    
            setFocusable(true);
            addKeyListener(controles);
        }
    
        private void inicializarFantasmas() {
            // Crear fantasmas en posiciones iniciales y agregarlos a la lista
            fantasmas.add(new Fantasma(26, 3, Color.RED, mapa, pacman1));
            fantasmas.add(new Fantasma(26, 3, Color.GREEN, mapa, pacman2));

        }
        public void setMapa(int index){
            mapa = mapas.getMapa(index);
            if (0 == index) {
                fantasmas.set(0,new Fantasma(27, 3, Color.RED, mapa, pacman1));
                fantasmas.set(1,new Fantasma(26, 6, Color.GREEN, mapa, pacman2));
                pacman1.setPacman(0, 0);
                pacman2.setPacman(0, 2);
            }
            if(1 == index) {
                fantasmas.set(0, new Fantasma(15, 5, Color.GRAY, mapa, pacman1));
                fantasmas.set(1,new Fantasma(16, 5, Color.GREEN, mapa, pacman2));
                pacman1.setPacman(0, 0);
                pacman2.setPacman(0, 2);
            }
            if(2 == index){
                fantasmas.set(0, new Fantasma(26, 3, Color.MAGENTA, mapa, pacman1));
                fantasmas.set(1, new Fantasma(26, 3, Color.RED, mapa, pacman2));
                pacman1.setPacman(0, 0);
                pacman2.setPacman(0, 2);
            }
            if(3 == index){
                fantasmas.set(0, new Fantasma(26, 5, Color.WHITE, mapa, pacman1));
                fantasmas.set(1, new Fantasma(26, 5, Color.CYAN, mapa, pacman2));
                pacman1.setPacman(0, 0);
                pacman2.setPacman(0, 2);
            }
            if(4 == index){
                fantasmas.set(0, new Fantasma(14, 8, Color.ORANGE, mapa, pacman1));
                fantasmas.set(1, new Fantasma(28, 8, Color.RED, mapa, pacman2));
                pacman1.setPacman(0, 0);
                pacman2.setPacman(15, 0);
            }
        }

        public void reiniciar(){
            this.GameOver = false;
        }

        public boolean getGameOver() {
            return GameOver;
        }
    
        public void actualizar() {
            pacman1.actualizarPosicion(mapa); 
            pacman2.actualizarPosicion(mapa);
            verificarColisiones();
    
            for (Fantasma fantasma : fantasmas) {
                fantasma.mover(); // Movimiento aleatorio
            }
    
            for (Fantasma fantasma : fantasmas) {
                if (fantasma.getX() == pacman1.getX() && fantasma.getY() == pacman1.getY()) {
                    GameOver = true;
            }
             // Pacman Colisiona con fantasma
        }
        for (Fantasma fantasma : fantasmas) {
            if (fantasma.getX() == pacman2.getX() && fantasma.getY() == pacman2.getY()) {
                GameOver = true;
        }
         // Pacman Colisiona con fantasma
    }
    }

    public int [][] getMapa(){
        return mapa;
    }

    public void verificarColisiones(){
        if (mapa[pacman1.getY()][pacman1.getX()] == 2 ){
            mapa[pacman1.getY()][pacman1.getX()] = 0;
            puntuacion ++;
            setPuntuacion(puntuacion);
        }
        if (mapa[pacman2.getY()][pacman2.getX()] == 2 ){
            mapa[pacman2.getY()][pacman2.getX()] = 0;
            puntuacion ++;
            setPuntuacion(puntuacion);
        }
    }

    public void dibujarMapa(Graphics g){
        for (int fila = 0; fila < mapa.length; fila++) {
            for (int columna = 0; columna < mapa[fila].length; columna++) {
                int valor = mapa[fila][columna];
                switch (valor) {
                    case 1 -> {
                        g.setColor(Color.BLUE);
                        g.fillRect(columna * 40, fila * 40, 40, 40);
                    }
                    case 2 -> {
                        g.setColor(AMARILLO_CLARO);
                        g.fillOval(columna * 40 + 10, fila * 40 + 10, 20, 20);
                    }
                    default -> {
                        g.setColor(Color.BLACK);
                        g.fillRect(columna * 40, fila * 40, 40, 40);
                    }
                }
            }
        }
    }

    public void dibujarPacman(Graphics g) {
        int x = pacman1.getX() * 40;
        int y = pacman1.getY() * 40;
        int direccion = pacman1.getDireccion();
        
        g.setColor(Color.YELLOW);
    
        // Ajustar el arco según la dirección (posición inicial y amplitud de la boca)
        switch (direccion) {
            case 0 -> g.fillArc(x, y, 40, 40, 30, 300);    // Derecha
            case 90 -> g.fillArc(x, y, 40, 40, 120, 300);   // Arriba
            case 180 -> g.fillArc(x, y, 40, 40, 210, 300);  // Izquierda
            case 270 -> g.fillArc(x, y, 40, 40, 300, 300);  // Abajo
        }
    }

    public void dibujarPacman2(Graphics g) {
        int x = pacman2.getX() * 40;
        int y = pacman2.getY() * 40;
        int direccion = pacman2.getDireccion();
        
        g.setColor(Color.PINK);
    
        // Ajustar el arco según la dirección (posición inicial y amplitud de la boca)
        switch (direccion) {
            case 0 -> g.fillArc(x, y, 40, 40, 30, 300);    // Derecha
            case 90 -> g.fillArc(x, y, 40, 40, 120, 300);   // Arriba
            case 180 -> g.fillArc(x, y, 40, 40, 210, 300);  // Izquierda
            case 270 -> g.fillArc(x, y, 40, 40, 300, 300);  // Abajo
        }
    }

    private void dibujarPuntuacion(Graphics g){

        String puntos= puntuacion+" Puntos";
        Font fuente=new Font("Serif", Font.BOLD, 24);
        g.setFont(fuente);
        g.setColor(Color.WHITE);
        g.drawString(puntos,(ANCHO-100) , 20);
    }
    public void setPuntuacion(int puntos){
        puntuacion=puntos;
    }

    public int getPuntuacion(){
        return puntuacion;
    }

    public static final Color AMARILLO_CLARO = new Color(255, 255, 153);

    @Override
    protected void paintComponent(Graphics g){

        super.paintComponent(g);
        dibujarMapa(g);
        dibujarPacman(g);
        dibujarPacman2(g);
        dibujarPuntuacion(g);

        for (Fantasma fantasma : fantasmas) {
            fantasma.dibujar(g);
        }
    }
}