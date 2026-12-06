package entes;

import objetos.Objeto;
import objetos.Inventario;

import java.util.List;

public abstract class Personaje implements Ente {
    public static final int CAPACIDAD_MAXIMA_INVENTARIO_DEFECTO = 50;
    protected String nombre;
    protected int vidaActual;
    protected int vidaMaxima;
    protected int nivel;

    // Composición
    private Inventario inventario;

    public Personaje(String nombre, int vidaActual, int vidaMaxima, int nivel) {
        setNombre(nombre);
        setVidaMaxima(vidaMaxima);
        setVidaActual(vidaActual);
        setNivel(nivel);
        this.inventario = new Inventario(CAPACIDAD_MAXIMA_INVENTARIO_DEFECTO);
    }

    public Personaje(String nombre, int vidaActual, int vidaMaxima, int nivel, int capacidadMaximaInventario) {
        setNombre(nombre);
        setVidaMaxima(vidaMaxima);
        setVidaActual(vidaActual);
        setNivel(nivel);
        this.inventario = new Inventario(capacidadMaximaInventario);
    }

    @Override
    public String getNombre() {return this.nombre;}

    @Override
    public int getVidaActual() {return this.vidaActual;}

    @Override
    public int getVidaMaxima() {return this.vidaMaxima;}

    @Override
    public int getNivel() {return this.nivel;}

    public boolean tieneInventario() {
        return this.inventario != null;
    }

    public Inventario getInventario() throws IllegalArgumentException{
        if(this.inventario == null) {
            throw new IllegalArgumentException(this.nombre + " ya no tiene inventario");
        }
        return this.inventario;
    }

    public void setNombre(String nombre) throws IllegalArgumentException {
        if(nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("Pon un nombre válido");
        }
        this.nombre = nombre;
    }

    public void setVidaActual(int vidaActual) {
        if(vidaActual < 0) {
            this.vidaActual = 0;
        } else if(vidaActual > this.vidaMaxima) {
            this.vidaActual = this.vidaMaxima;
        } else {
            this.vidaActual = vidaActual;
        }

        if(this.vidaActual == 0 && this.inventario != null) {
            this.inventario = null;
        }
    }

    public void setVidaMaxima(int vidaMaxima) throws IllegalArgumentException {
        if(vidaMaxima <= 0) {
            throw new IllegalArgumentException("Vida máxima no válida");
        }
        this.vidaMaxima = vidaMaxima;
        if(this.vidaActual > this.vidaMaxima) {
            this.vidaActual = this.vidaMaxima;
        }
    }

    public void setNivel(int nivel) throws IllegalArgumentException {
        if(nivel <= 0) {
            throw new IllegalArgumentException("Nivel no válido");
        }
        this.nivel = nivel;
    }

    public abstract int atacar();

    @Override
    public int atacar(Ente ente) {
        return atacar(ente, 0);
    }

    @Override
    public int atacar(Ente ente, int bonusDano) throws IllegalArgumentException {
        if(!estaVivo()) {
            return 0;
        }

        if(bonusDano < 0) {
            throw new IllegalArgumentException("Bonus de daño no válido");
        }

        int danoBase = atacar();
        int danoTotal;
        if(danoBase > 0) {
            danoTotal = danoBase + bonusDano;
        } else {
            danoTotal = 0;
        }
        ente.recibirDano(danoTotal);
        return danoTotal;
    }

    @Override
    public void recibirDano(int dano) throws IllegalArgumentException {
        if(dano < 0) {
            throw new IllegalArgumentException("Daño a recibir no válido");
        }
        setVidaActual(this.vidaActual - dano);
    }

    @Override
    public boolean estaVivo() {return this.vidaActual > 0;}

    public void curar(int cantidad) throws IllegalArgumentException {
        if(cantidad < 0) {
            throw new IllegalArgumentException("Cantidad de curación no válida");
        }
        if(!estaVivo()) {
            return;
        }
        setVidaActual(this.vidaActual + cantidad);
    }

    public List<Objeto> liberarObjetosEInventario() {
        if(this.inventario == null) {
            return List.of();
        }
        List<Objeto> objetosCaidos = this.inventario.vaciarObjetos();
        this.inventario = null;
        return objetosCaidos;
    }
}
