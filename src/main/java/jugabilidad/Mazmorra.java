package jugabilidad;

import entes.Enemigo;
import entes.Ente;
import entes.Personaje;
import objetos.Objeto;
import objetos.Pocion;

import java.util.Collections;
import java.util.List;
import java.util.ArrayList;
import java.util.Objects;

public class Mazmorra {
    private final String nombre;
    private final Equipo equipo;
    private final List<Enemigo> enemigos;
    private final List<RegistroCombate> historialCombates = new ArrayList<>();
    private final List<Objeto> objetosEnSuelo = new ArrayList<>();

    public Mazmorra(String nombre, Equipo equipo, List<Enemigo> enemigos) {
        if(nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("Nombre no válido");
        }
        this.nombre = nombre;
        this.equipo = Objects.requireNonNull(equipo, "El equipo no puede ser nulo.");
        Objects.requireNonNull(enemigos, "La lista de enemigos no puede ser nula.");
        if(enemigos.isEmpty()) {
            throw new IllegalArgumentException("Cantidad insuficiente de enemigos");
        }
        if(equipo.getCantidadPersonajes() == 0) {
            throw new IllegalArgumentException("Cantidad insuficiente de personajes");
        }
        this.enemigos = new ArrayList<>(enemigos);
    }

    public String getNombre() {return this.nombre;}
    public Equipo getEquipo() {return this.equipo;}
    public List<Enemigo> getEnemigos() {return Collections.unmodifiableList(this.enemigos);}
    public List<Objeto> getObjetosEnSuelo() {return Collections.unmodifiableList(this.objetosEnSuelo);}
    public List<RegistroCombate> getHistorialCombates() {return Collections.unmodifiableList(this.historialCombates);}

    // No hay setNombre() porque hay errores. Se valida en el constructor

    public boolean hayEnemigosVivos() {
        for(Enemigo enemigo : this.enemigos) {
            if(enemigo.estaVivo()) {
                return true;
            }
        }
        return false;
    }

    public void iniciarCombate() {
        int ronda = 1;

        while(equipo.tienePersonajesVivos() && hayEnemigosVivos()) {
            // Turno del equipo (copia no modificar la lista original de personajes)
            List<Personaje> integrantesTurno = new ArrayList<>(equipo.getPersonajes());
            for(Personaje personaje : integrantesTurno) {
                if(!personaje.estaVivo() || !hayEnemigosVivos()) {
                    continue;
                }

                usarPocionSiConviene(personaje);

                Enemigo objetivoEnemigo = buscarPrimerEnemigoVivo();
                if(objetivoEnemigo != null) {
                    int dano = ejecutarAtaque(personaje, objetivoEnemigo);
                    historialCombates.add(new RegistroCombate(ronda, personaje.getNombre(), objetivoEnemigo.getNombre(), dano));
                    procesarCaidaEnemigo(objetivoEnemigo);
                }
            }
            if(!hayEnemigosVivos()) {
                break;
            }

            // Turno de los enemigos (atacan mediante el tipo base Ente)
            for(Enemigo enemigo : this.enemigos) {
                if(!enemigo.estaVivo() || !equipo.tienePersonajesVivos()) {
                    continue;
                }

                Personaje objetivoPersonaje = buscarPrimerPersonajeVivo();
                if(objetivoPersonaje != null) {
                    int dano = ejecutarAtaque(enemigo, objetivoPersonaje);
                    historialCombates.add(new RegistroCombate(ronda, enemigo.getNombre(), objetivoPersonaje.getNombre(), dano));
                    procesarCaidaPersonaje(objetivoPersonaje);
                }
            }
            ronda++;
        }
        // Se disuelve el equipo cuando termina el combate. NO ELIMINA A LOS PERSONAJES
        equipo.disolver();
    }

    public int ejecutarAtaque(Ente atacante, Ente objetivo) {
        return ejecutarAtaque(atacante, objetivo, 0);
    }

    public int ejecutarAtaque(Ente atacante, Ente objetivo, int bonusDano) {
        Objects.requireNonNull(atacante, "Atacante no válido");
        Objects.requireNonNull(objetivo, "Objetivo no válido");
        return atacante.atacar(objetivo, bonusDano);
    }

    private void usarPocionSiConviene(Personaje personaje) {
        if(!personaje.tieneInventario()) {
            return;
        }

        // Solo se va a usar si la vida actual del personaje es menor o igual a la mitad de su vida máxima
        if(personaje.getVidaActual() <= personaje.getVidaMaxima() / 2) {
            List<Objeto> copiaObjetos = new ArrayList<>(personaje.getInventario().getObjetos());
            for(Objeto objeto : copiaObjetos) {
                if(objeto instanceof Pocion pocion) {
                    pocion.usar(personaje);
                    break;
                }
            }
        }
    }

    private Enemigo buscarPrimerEnemigoVivo() {
        for(Enemigo enemigo : this.enemigos) {
            if(enemigo.estaVivo()) {
                return enemigo;
            }
        }
        return null;
    }

    private Personaje buscarPrimerPersonajeVivo() {
        for(Personaje personaje : equipo.getPersonajes()) {
            if(personaje.estaVivo()) {
                return personaje;
            }
        }
        return null;
    }

    private void procesarCaidaPersonaje(Personaje personaje) {
        if(!personaje.estaVivo() && personaje.tieneInventario()) {
            List<Objeto> caidos = personaje.liberarObjetosEInventario();
            objetosEnSuelo.addAll(caidos);
        }
    }

    private void procesarCaidaEnemigo(Enemigo enemigo) {
        // Los enemigos no tienen inventario ni tiran los objetos en el suelo
    }
}
