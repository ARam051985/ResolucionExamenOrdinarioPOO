package objetos;

import entes.Personaje;

public class Pocion extends Objeto {
    private int cantidadCuracion;

    public Pocion(String nombre, int peso, int cantidadCuracion) {
        super(nombre, peso);
        setCantidadCuracion(cantidadCuracion);
    }

    public int getCantidadCuracion() {
        return this.cantidadCuracion;
    }

    public void setCantidadCuracion(int cantidadCuracion) throws IllegalArgumentException {
        if (cantidadCuracion <= 0) {
            throw new IllegalArgumentException("Cantidad de curación no válida");
        }
        this.cantidadCuracion = cantidadCuracion;
    }


    @Override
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

        personaje.curar(this.cantidadCuracion);
        personaje.getInventario().eliminarObjeto(this);
    }

    @Override
    public String toString() {
        return "Poción: " + this.getNombre()
                + ". Cantidad de curación: " + this.getCantidadCuracion() + " puntos"
                + ". Peso: " + this.getPeso();
    }
}
