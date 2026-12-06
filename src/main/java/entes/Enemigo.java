package entes;

public abstract class Enemigo implements Ente {
    protected String nombre;
    protected int vidaActual;
    protected int vidaMaxima;
    protected int nivel;

    public Enemigo(String nombre, int vidaActual, int vidaMaxima, int nivel) {
        setNombre(nombre);
        setVidaMaxima(vidaMaxima);
        setVidaActual(vidaActual);
        setNivel(nivel);
    }

    @Override
    public String getNombre() {return this.nombre;}

    @Override
    public int getVidaActual() {return this.vidaActual;}

    @Override
    public int getVidaMaxima() {return this.vidaMaxima;}

    @Override
    public int getNivel() {return this.nivel;}

    public void setNombre(String nombre) throws IllegalArgumentException {
        if(nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("Pon un nombre válido");
        }
        this.nombre = nombre;
    }

    public void setVidaActual(int vidaActual) {
        if(vidaActual < 0) {
            this.vidaActual = 0;
            return;
        }
        if(vidaActual > this.vidaMaxima) {
            this.vidaActual = this.vidaMaxima;
            return;
        }
        this.vidaActual = vidaActual;
    }

    public void setVidaMaxima(int vidaMaxima) throws IllegalArgumentException {
        if(vidaActual < 0) {
            throw new IllegalArgumentException("Vida máxima no válida");
        }
        this.vidaMaxima = vidaMaxima;
        if(this.vidaActual > this.vidaMaxima) {
            this.vidaActual = this.vidaMaxima;
        }
    }

    public void setNivel(int nivel) throws IllegalArgumentException {
        if(vidaActual < 0) {
            throw new IllegalArgumentException("Nivel no válido");
        }
        this.nivel = nivel;
    }

    public abstract int atacar();

    public int atacar(Ente ente) {
        return atacar(ente, 0);
    }

    @Override
    public int atacar(Ente ente, int bonusDano) throws IllegalArgumentException {
        if(!estaVivo()) {
            return 0;
        }

        if(bonusDano < 0) {
            throw new IllegalArgumentException("El bono de daño no puede ser negativo.");
        }

        int danoTotal = atacar() + bonusDano;
        ente.recibirDano(danoTotal);
        return danoTotal;
    }

    public void recibirDano(int dano) throws IllegalArgumentException {
        if(dano < 0) {
            throw new IllegalArgumentException("Daño a recibir no válido");
        }
        setVidaActual(this.vidaActual - dano);
    }

    public boolean estaVivo() {
        return !(this.vidaActual <= 0);
    }
}
