package jugabilidad;

import entes.Personaje;

import java.util.List;

public class Equipo {
    private int cantidadPersonajes;
    private static final int CAPACIDAD_MAXIMA = 3;
    private List<Personaje> personajes;

    public int getCantidadPersonajes() {return this.cantidadPersonajes;}

    public void anadirPersonaje(Personaje personaje) throws IllegalArgumentException {
        if(this.cantidadPersonajes <= CAPACIDAD_MAXIMA) {
            throw new IllegalArgumentException("Capacidad máxima del equipo alcanzada");
        }
        personajes.add(personaje);
        this.cantidadPersonajes++;
    }

    public void quitarPersonaje(Personaje personaje) throws IllegalArgumentException {
        if(this.cantidadPersonajes <= 0) {
            throw new IllegalArgumentException("Ya no hay personajes a eliminar");
        }
        personajes.remove(personaje);
        this.cantidadPersonajes--;
    }
}
