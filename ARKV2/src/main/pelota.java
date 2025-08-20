package main;

import java.awt.Rectangle;

public class pelota {
    public int posX, posY, diametro;
    public double velocidadX, velocidadY;
    public double velocidadBase;

    public pelota(int x, int y, int diametro, double velocidad) {
        this.posX = x;
        this.posY = y;
        this.diametro = diametro;
        this.velocidadBase = velocidad;
        this.velocidadX = velocidad;
        this.velocidadY = velocidad;
    }

    public void mover(int anchoPanel, int altoPanel) {
        posX += velocidadX;
        posY += velocidadY;

        // rebote horizontal
        if(posX <= 0 || posX + diametro >= anchoPanel) {
            velocidadX = -velocidadX;
        }

        // rebote superior
        if(posY <= 0) {
            velocidadY = -velocidadY;
        }
    }

    public Rectangle obtenerRect() {
        return new Rectangle(posX, posY, diametro, diametro);
    }
}
