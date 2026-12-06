package entes;

public class Dragon extends Enemigo {
    private int danoFuego;
    private int tiempoAtaque;

    public Dragon(String nombre, int vidaActual, int vidaMaxima, int nivel, int danoFuego, int tiempoAtaque) {
        super(nombre, vidaActual, vidaMaxima, nivel);
        setDanoFuego(danoFuego);
        setTiempoAtaque(tiempoAtaque);
    }

    public int getDanoFuego() {return this.danoFuego;}
    public int getTiempoAtaque() {return this.tiempoAtaque;}

    public void setDanoFuego(int danoFuego) throws IllegalArgumentException {
        if(danoFuego <= 0) {
            throw new IllegalArgumentException("Daño de fuego no válido");
        }
        this.danoFuego = danoFuego;
    }

    public void setTiempoAtaque(int tiempoAtaque) throws IllegalArgumentException {
        if(tiempoAtaque <= 0) {
            throw new IllegalArgumentException("Tiempo de ataque no válido");
        }
        this.tiempoAtaque = tiempoAtaque;
    }

    @Override
    public int atacar() {
        return (this.danoFuego * this.tiempoAtaque) + (3 * this.nivel);
    }
}
