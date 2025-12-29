import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class MenuJuego extends JFrame {
    
    public MenuJuego() {
        // Configuración de la ventana
        setTitle("Menú del Juego - Atrapame Si Puedes");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(3, 1));
        
        // Etiqueta de bienvenida
        JLabel titulo = new JLabel("Elige tu modo de juego", SwingConstants.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 24));
        add(titulo);
        
        // Botón para el Modo Clásico
        JButton btnClasico = new JButton("Modo Clásico");
        btnClasico.setFont(new Font("Arial", Font.PLAIN, 20));
        btnClasico.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new App(false); // Iniciar el juego en modo clásico
                dispose(); // Cerrar el menú
            }
        });
        add(btnClasico);
        
        // Botón para el Modo Supervivencia
        JButton btnSupervivencia = new JButton("Modo Supervivencia");
        btnSupervivencia.setFont(new Font("Arial", Font.PLAIN, 20));
        btnSupervivencia.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new App(true); // Iniciar el juego en modo supervivencia
                dispose(); // Cerrar el menú
            }

        });
        add(btnSupervivencia);
        
        setVisible(true);


    }

    public static void main(String[] args) {
        new MenuJuego(); // Mostrar el menú al iniciar
    }
}
