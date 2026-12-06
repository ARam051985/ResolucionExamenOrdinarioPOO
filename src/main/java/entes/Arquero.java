package entes;

public class Arquero extends Personaje {
    private int cantidadFlechas;
    private int nivelPunteria;

    public Arquero(String nombre, int vidaActual, int vidaMaxima, int nivel, int cantidadFlechas, int nivelPunteria) {
        super(nombre, vidaActual, vidaMaxima, nivel);
        setCantidadFlechas(cantidadFlechas);
        setNivelPunteria(nivelPunteria);
    }

    public int getCantidadFlechas() {return this.cantidadFlechas;}
    public int getNivelPunteria() {return this.nivelPunteria;}

    public void setCantidadFlechas(int cantidadFlechas) {
        if(cantidadFlechas < 0) {
            this.cantidadFlechas = 0;
            return;
        }
        this.cantidadFlechas = cantidadFlechas;
    }

    public void setNivelPunteria(int nivelPunteria) throws IllegalArgumentException {
        if(nivelPunteria <= 0) {
            throw new IllegalArgumentException("Nivel de puntería no válido");
        }
        this.nivelPunteria = nivelPunteria;
    }

    @Override
    public int atacar() {
        if(this.cantidadFlechas <= 0) {
            return 0;
        }
        setCantidadFlechas(this.cantidadFlechas - 1);
        return this.nivelPunteria + this.nivel;
    }
}
