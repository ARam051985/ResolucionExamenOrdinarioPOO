package objetos;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Inventario {
    private int capacidadMaxima;
    private final List<Objeto> objetos = new ArrayList<>();

    public Inventario(int capacidadMaxima) {
        setCapacidadMaxima(capacidadMaxima);
    }

    public int getCapacidadMaxima() {return this.capacidadMaxima;}

    // Collections.unmodifiableList es utilizado para evitar modificar la lista por fuera (por otros métodos)
    public List<Objeto> getObjetos() {return Collections.unmodifiableList(this.objetos);}

    public void setCapacidadMaxima(int capacidadMaxima) throws IllegalArgumentException {
        if(capacidadMaxima <= 0) {
            throw new IllegalArgumentException("Capacidad máxima no válida");
        }
        this.capacidadMaxima = capacidadMaxima;
    }

    public void anadirObjeto(Objeto objeto) throws IllegalArgumentException {
        if(objeto == null) {
            throw new IllegalArgumentException("No puedes pasar un objeto nulo");
        }
        if(consultarCapacidad() + objeto.getPeso() > this.capacidadMaxima) {
            throw new IllegalArgumentException("Capacidad máxima alcanzada");
        }
        this.objetos.add(objeto);
    }

    public void eliminarObjeto(Objeto objeto) {
        this.objetos.remove(objeto);
    }

    public int consultarCapacidad() {
        int capacidadActual = 0;
        for(Objeto objeto : this.objetos) {
            capacidadActual += objeto.getPeso();
        }
        return capacidadActual;
    }

    public List<String> listarContenido() {
        List<String> listaObjetos = new ArrayList<>();
        for(Objeto objeto : this.objetos) {
            listaObjetos.add(objeto.toString());
        }
        return Collections.unmodifiableList(listaObjetos);
    }

    public List<Objeto> vaciarObjetos() {
        List<Objeto> objetosExtraidos = new ArrayList<>(this.objetos);
        this.objetos.clear();
        return objetosExtraidos;
    }
}
