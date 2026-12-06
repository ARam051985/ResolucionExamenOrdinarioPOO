package entes;

public interface Ente {
    String getNombre();

    int getVidaActual();

    int getVidaMaxima();

    int getNivel();

    boolean estaVivo();

    void recibirDano(int cantidad);

    int atacar(Ente ente);

    int atacar(Ente ente, int bonus);
}
