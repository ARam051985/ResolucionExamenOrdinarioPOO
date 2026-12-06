package objetos;

import entes.Personaje;

public class Pocion extends Objeto {
    private int cantidadCuracion;

    public Pocion(String nombre, int peso, int cantidadCuracion) {
        super(nombre, peso);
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
    public void usar(Personaje personaje) {

    }
}
