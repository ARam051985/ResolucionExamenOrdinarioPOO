package jugabilidad;

import entes.Personaje;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Equipo {
    public static final int CAPACIDAD_MAXIMA = 3;

    private String nombre;
    private List<Personaje> personajes = new ArrayList<>();

    public Equipo(String nombre) {
        setNombre(nombre);
    }

    public String getNombre() {return this.nombre;}
    public int getCantidadPersonajes() {return this.personajes.size();}
    public List<Personaje> getPersonajes() {return Collections.unmodifiableList(this.personajes);}

    public boolean tienePersonajesVivos() {
        for(Personaje personaje : personajes) {
            if(personaje.estaVivo()) {
                return true;
            }
        }
        return false;
    }

    public void setNombre(String nombre) throws IllegalArgumentException {
        if(nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("Nombre no válido");
        }
        this.nombre = nombre.trim();
    }

    public void anadirPersonaje(Personaje personaje) throws IllegalArgumentException {
        if(personaje == null) {
            throw new IllegalArgumentException("Personaje no válido");
        }
        if(this.personajes.contains(personaje)) {
            return;
        }
        if(this.personajes.size() >= CAPACIDAD_MAXIMA) {
            throw new IllegalArgumentException("Capacidad máxima del equipo (" + CAPACIDAD_MAXIMA + ") alcanzada");
        }
        this.personajes.add(personaje);
    }

    public void transferirPersonaje(Personaje personaje, Equipo equipoActual) throws IllegalArgumentException {
        if(personaje == null) {
            throw new IllegalArgumentException("Personaje no válido");
        }
        if(equipoActual != null && equipoActual != this) {
            equipoActual.quitarPersonaje(personaje);
        }
        anadirPersonaje(personaje);
    }

    public void quitarPersonaje(Personaje personaje) throws IllegalArgumentException {
        if(this.personajes.isEmpty()) {
            throw new IllegalArgumentException("Ya no hay personajes para eliminar");
        }
        if(personaje == null || !this.personajes.remove(personaje)) {
            throw new IllegalArgumentException("El personaje no pertenece a este equipo");
        }
    }

    public void disolver() {
        this.personajes.clear();
    }
}
