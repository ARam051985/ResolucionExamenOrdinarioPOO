package objetos;

import entes.Personaje;

public abstract class Objeto {
    private String nombre;
    private int peso;

    public Objeto(String nombre, int peso) {
        setNombre(nombre);
        setPeso(peso);
    }

    public String getNombre() {return this.nombre;}
    public int getPeso() {return this.peso;}

    public void setNombre(String nombre) throws IllegalArgumentException {
        if(nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("Pon un nombre");
        }
        this.nombre = nombre;
    }

    public void setPeso(int peso) throws IllegalArgumentException {
        if(peso <= 0) {
            throw new IllegalArgumentException("Peso no válido");
        }
        this.peso = peso;
    }

    public abstract void usar(Personaje personaje);

    @Override
    public String toString() {
        return "Nombre: " + this.nombre
                + ". Peso: " + this.peso + ".";
    }
}
