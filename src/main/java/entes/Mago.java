package entes;

public class Mago extends Personaje {
    private static final int COSTO_MANA_HECHIZO = 10;

    private int mana;
    private int poderMagico;

    public Mago(String nombre, int vidaActual, int vidaMaxima, int nivel, int mana, int poderMagico) {
        super(nombre, vidaActual, vidaMaxima, nivel);
        setMana(mana);
        setPoderMagico(poderMagico);
    }

    public int getMana() {return this.mana;}
    public int getPoderMagico() {return this.poderMagico;}

    public void setMana(int mana) {
        if(mana < 0) {
            this.mana = 0;
            return;
        }
        this.mana = mana;
    }

    public void setPoderMagico(int poderMagico) throws IllegalArgumentException {
        if(poderMagico <= 0) {
            throw new IllegalArgumentException("Poder mágico no válido");
        }
        this.poderMagico = poderMagico;
    }

    @Override
    public int atacar() {
        if(this.mana < COSTO_MANA_HECHIZO) {
            return 0;
        }
        setMana(this.mana - COSTO_MANA_HECHIZO);
        return (2 * this.poderMagico) + nivel;
    }
}
