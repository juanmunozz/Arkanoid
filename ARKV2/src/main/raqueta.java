package main;

import java.awt.Rectangle;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class raqueta implements KeyListener {
    public int x, y, ancho, alto;
    private int dx = 0;
    private final int velocidad = 7;

    public raqueta(int x, int y, int ancho, int alto) {
        this.x = x;
        this.y = y;
        this.ancho = ancho;
        this.alto = alto;
    }

    public void mover(int anchoPanel) {
        x += dx;
        if(x < 0) x = 0;
        if(x + ancho > anchoPanel) x = anchoPanel - ancho;
    }

    public Rectangle obtenerRect() {
        return new Rectangle(x, y, ancho, alto);
    }

    @Override
    public void keyPressed(KeyEvent e) {
        if(e.getKeyCode() == KeyEvent.VK_LEFT) dx = -velocidad;
        else if(e.getKeyCode() == KeyEvent.VK_RIGHT) dx = velocidad;
    }

    @Override
    public void keyReleased(KeyEvent e) {
        if(e.getKeyCode() == KeyEvent.VK_LEFT || e.getKeyCode() == KeyEvent.VK_RIGHT) dx = 0;
    }

    @Override
    public void keyTyped(KeyEvent e) {}
}
