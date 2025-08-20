package main;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Rectangle;

public class ladrillo {
    private int x, y, ancho, alto, vida;
    private boolean activo;
    private Color color;

    public ladrillo(int x, int y, int ancho, int alto, int vida) {
        this.x = x;
        this.y = y;
        this.ancho = ancho;
        this.alto = alto;
        this.vida = vida;
        this.activo = true;
        actualizarColor();
    }

    public void recibirGolpe() {
        vida--;
        if(vida <= 0) {
            activo = false;
        } else {
            actualizarColor();
        }
    }

    private void actualizarColor() {
        if(vida == 1) color = Color.WHITE;
        else color = Color.GRAY;
    }

    public void dibujar(Graphics g) {
        if(activo) {
            g.setColor(color);
            g.fillRect(x, y, ancho, alto);
            g.setColor(Color.BLACK);
            g.drawRect(x, y, ancho, alto);
        }
    }

    public boolean estaActivo() {
        return activo;
    }

    public Rectangle obtenerRect() {
        return new Rectangle(x, y, ancho, alto);
    }
}
