package jugabilidad;

import java.util.Objects;

public final class RegistroCombate {
    private final int ronda;
    private final String atacante;
    private final String objetivo;
    private final int danoCausado;

    public RegistroCombate(int ronda, String atacante, String objetivo, int danoCausado) {
        if(ronda <= 0) {
            throw new IllegalArgumentException("Ronda no válida");
        }
        if(atacante == null || atacante.isBlank()) {
            throw new IllegalArgumentException("Atacante no válido");
        }
        if(objetivo == null || objetivo.isBlank()) {
            throw new IllegalArgumentException("Objetivo no válido");
        }
        if(danoCausado < 0) {
            throw new IllegalArgumentException("Daño causado no válido");
        }
        this.ronda = ronda;
        this.atacante = atacante.trim();
        this.objetivo = objetivo.trim();
        this.danoCausado = danoCausado;
    }

    public int getRonda() {return this.ronda;}
    public String getAtacante() {return this.atacante;}
    public String getObjetivo() {return this.objetivo;}
    public int getDanoCausado() {return this.danoCausado;}

    @Override
    public String toString() {
        return "Ronda " + this.ronda + ". " + this.atacante + "  atacó a " + this.objetivo + ". Daño causado: " + this.danoCausado;
    }

    // equals() y hashCode() se usan para que sea todo coherente (comparaciones, pruebas, etcétera)
    @Override
    public boolean equals(Object o) {
        if(this == o) {
            return true;
        }
        if(!(o instanceof RegistroCombate otro)) {
            return false;
        }
        return this.ronda == otro.ronda
                && this.danoCausado == otro.danoCausado
                && Objects.equals(this.atacante, otro.atacante)
                && Objects.equals(this.objetivo, otro.objetivo);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.ronda, this.atacante, this.objetivo, this.danoCausado);
    }
}