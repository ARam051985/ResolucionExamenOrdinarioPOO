package entes;

public class Guerrero extends Personaje {
    private int fuerza;

    public Guerrero(String nombre, int vidaActual, int vidaMaxima, int nivel, int fuerza) {
        super(nombre, vidaActual, vidaMaxima, nivel);
        setFuerza(fuerza);
    }

    public int getFuerza() {return this.fuerza;}

    public void setFuerza(int fuerza) throws IllegalArgumentException {
        if(fuerza <= 0) {
            throw new IllegalArgumentException("Fuerza no válida");
        }
        this.fuerza = fuerza;
    }

    @Override
    public int atacar() {
        return this.fuerza + (2 * this.nivel);
    }
}
