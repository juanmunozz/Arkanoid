package main;


import javax.swing.JPanel;
import javax.swing.Timer;
import java.awt.Graphics;
import java.awt.Color;
import java.awt.Rectangle;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class PanelJuego extends JPanel implements ActionListener {

    private pelota pelota;
    private raqueta raqueta;
    private ArrayList<ladrillo> bloques;
    private Timer timer;

    // variables
    private int nivel = 1;
    
    private int filasBloques = 2;
    private int columnas = 8;
 
    private double velocidadBase = 4;
    
    private int altoBloque = 30;
    private int anchoInicial = 79;
    private int maxFilasAntesAchicar = 8;
    private double probabilidadDura = 0.2; // bloques que necesitan 2 golpes
    
    public int puntos = 0;
    private boolean gameOver = false;

    public PanelJuego() {
        setBackground(Color.BLACK);
        setFocusable(true);

        inicializarJuego();
        timer = new Timer(10, this);
        timer.start();
    }

    private void inicializarJuego() {
        pelota = new pelota(getWidth()/2, 700, 20, velocidadBase);
        raqueta = new raqueta(getWidth()/2 - 50, 750, 100, 15);
        addKeyListener(raqueta);

        crearBloquesNivel();
    }

    private void crearBloquesNivel() {
        bloques = new ArrayList<>();

        int panelAncho = getWidth(); // Ancho del panel
        int espacioEntreBloques = 5;

        // Calcular ancho de bloque según cantidad de filas
        int anchoBloque;
        if (filasBloques <= maxFilasAntesAchicar) {
            anchoBloque = anchoInicial;
            columnas = 8; // valor fijo cuando no hay muchas filas
        } else {
            int excesoFilas = filasBloques - maxFilasAntesAchicar;
            anchoBloque = Math.max(40, anchoInicial - excesoFilas * 5);

            // Aumentar columnas si los bloques son más pequeños
            columnas = (panelAncho - 20) / (anchoBloque + espacioEntreBloques);
        }

        // Probabilidad de bloque duro
        probabilidadDura = Math.min(0.5, 0.2 + nivel * 0.05);

        // Crear bloques en base a filas y columnas
        for (int i = 0; i < filasBloques; i++) {
            for (int j = 0; j < columnas; j++) {
                int x = 10 + j * (anchoBloque + espacioEntreBloques);
                int y = 100 + i * (altoBloque + 5);
                int vida = Math.random() < probabilidadDura ? 2 : 1;
                bloques.add(new ladrillo(x, y, anchoBloque, altoBloque, vida));
            }
        }
    }


    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // Pelota
        g.setColor(Color.WHITE);
        g.fillOval(pelota.posX, pelota.posY, pelota.diametro, pelota.diametro);

        // Raqueta
        g.setColor(Color.WHITE);
        g.fillRect(raqueta.x, raqueta.y, raqueta.ancho, raqueta.alto);

        // Bloques
        for (ladrillo b : bloques) {
            b.dibujar(g);
        }

        // Puntaje
        g.setColor(Color.WHITE);
        g.drawString("Puntos: " + puntos, 10, 20);

        // Nivel
        g.drawString("Nivel: " + nivel, 550, 20);

        // Game Over
        if (gameOver) {
            g.setColor(Color.RED);
            g.drawString("PERDISTE", getWidth()/2-40, getHeight()/2);
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (!gameOver) {
            pelota.mover(getWidth(), getHeight());
            raqueta.mover(getWidth());
            revisarColisiones();
        }
        repaint();
    }

    private void revisarColisiones() {
        Rectangle bolaRect = pelota.obtenerRect();

        // Colisión con raqueta
        if (bolaRect.intersects(raqueta.obtenerRect())) {
            pelota.velocidadY = -pelota.velocidadY;
            pelota.posY = raqueta.y - pelota.diametro;
        }

        // Colisión con bloques
        boolean golpeo = false;
        for (ladrillo b : bloques) {
            if (b.estaActivo() && bolaRect.intersects(b.obtenerRect())) {
                Rectangle r = b.obtenerRect();
                if (pelota.posY + pelota.diametro - pelota.velocidadY <= r.y ||
                    pelota.posY - pelota.velocidadY >= r.y + r.height) {
                    pelota.velocidadY = -pelota.velocidadY;
                } else {
                    pelota.velocidadX = -pelota.velocidadX;
                }

                b.recibirGolpe();
                if (!b.estaActivo()) puntos++;
                golpeo = true;
                break; // solo un bloque por frame
            }
        }

        // Verificar si se completó el nivel
        boolean todosRotos = true;
        for (ladrillo b : bloques) {
            if (b.estaActivo()) {
                todosRotos = false;
                break;
            }
        }
        if (todosRotos) {
            siguienteNivel();
        }

        // perdiste
        if (pelota.posY + pelota.diametro >= getHeight()) {
            gameOver = true;
            timer.stop();
        }
    }

    private void siguienteNivel() {
        nivel++;
        filasBloques++;
        velocidadBase += 0.5;

        reiniciarBolaYRaqueta();
        crearBloquesNivel();
    }

    private void reiniciarBolaYRaqueta() {
        pelota = new pelota(getWidth()/2, 700, 20, velocidadBase);
        raqueta = new raqueta(getWidth()/2 - 50, 750, 100, 15);
        addKeyListener(raqueta);
    }
}
