package objetos;

import entes.Personaje;

public class Arma extends Objeto {
    private int danoBase;

    public Arma(String nombre, int peso, int danoBase) {
        super(nombre, peso);
        setDanoBase(danoBase);
    }

    public int getDanoBase() {return this.danoBase;}

    public void setDanoBase(int danoBase) throws IllegalArgumentException {
        if(danoBase <= 0) {
            throw new IllegalArgumentException("Daño base no válido");
        }
        this.danoBase = danoBase;
    }

    public void usar(Personaje personaje) throws IllegalArgumentException {
        if(personaje == null) {
            throw new IllegalArgumentException("Personaje no válido");
        }

        if(!personaje.estaVivo()) {
            throw new IllegalArgumentException("Personaje muerto. Use otro");
        }

        if(!personaje.tieneInventario()) {
            throw new IllegalArgumentException("El personaje no tiene inventario");
        }
    }

    @Override
    public String toString() {
        return "Arma: " + this.getNombre()
                + ". Daño base: " + this.danoBase
                + ". Peso: " + this.getPeso();
    }
}
