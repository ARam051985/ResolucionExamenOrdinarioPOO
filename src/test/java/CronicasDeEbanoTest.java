import entes.Arquero;
import entes.Enemigo;
import entes.Guerrero;
import entes.Mago;
import entes.Orco;

import objetos.Arma;
import objetos.Inventario;
import objetos.Objeto;
import objetos.Pocion;

import jugabilidad.Equipo;
import jugabilidad.Mazmorra;
import jugabilidad.RegistroCombate;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class CronicasDeEbanoTest {
    @Test
    void ataquesRecursosRecibirDanoYPocion() {
        Guerrero guerrero = new Guerrero("Alan", 100, 100, 2, 10);
        Mago mago = new Mago("Akko", 80, 80, 2, 10, 5);
        Arquero arquero = new Arquero("Aitana", 80, 80, 2, 1, 10);

        // Sin recursos, el daño base debe ser 0
        Mago magaSinMana = new Mago("Lisa", 80, 80, 2, 0, 5);
        Arquero arqueraSinFlechas = new Arquero("Amber", 80, 80, 2, 0, 10);
        assertEquals(0, magaSinMana.atacar());
        assertEquals(0, arqueraSinFlechas.atacar());

        // recibirDano no deja la vida por debajo de 0
        guerrero.recibirDano(999);
        assertEquals(0, guerrero.getVidaActual());
        assertFalse(guerrero.estaVivo());

        // La poción no excede vidaMaxima y se consume
        Pocion pocion = new Pocion("Chocolate caramelizado", 2, 500);
        mago.getInventario().anadirObjeto(pocion);
        mago.recibirDano(30); // vida = 50
        pocion.usar(mago);

        assertEquals(80, mago.getVidaActual());
        assertFalse(mago.getInventario().getObjetos().contains(pocion));
    }

    @Test
    void inventarioRechazaExcesoYLiberaObjetosAlEliminarPersonaje() {
        Inventario inventario = new Inventario(10);
        Arma mandoblePesado = new Arma("Mighty Eagle", 15, 30);

        assertThrows(IllegalArgumentException.class, () -> inventario.anadirObjeto(mandoblePesado));

        Guerrero guerrero = new Guerrero("Alan", 100, 100, 3, 20);
        Arma espada = new Arma("Espada", 5, 15);
        Pocion pocion = new Pocion("Poción", 2, 25);
        guerrero.getInventario().anadirObjeto(espada);
        guerrero.getInventario().anadirObjeto(pocion);

        guerrero.recibirDano(100);
        List<Objeto> caidos = guerrero.liberarObjetosEInventario();

        assertEquals(2, caidos.size());
        assertTrue(caidos.contains(espada));
        assertTrue(caidos.contains(pocion));
        assertFalse(guerrero.tieneInventario());
    }

    @Test
    void equipoRechazaCuartoMiembroPermiteCambioYConservaPersonajesAlDisolverse() {
        Equipo equipoA = new Equipo("A");
        Equipo equipoB = new Equipo("B");

        Guerrero p1 = new Guerrero("P1", 100, 100, 1, 10);
        Mago p2 = new Mago("P2", 100, 100, 1, 20, 5);
        Arquero p3 = new Arquero("P3", 100, 100, 1, 5, 10);
        Guerrero p4 = new Guerrero("P4", 100, 100, 1, 10);

        equipoA.anadirPersonaje(p1);
        equipoA.anadirPersonaje(p2);
        equipoA.anadirPersonaje(p3);

        assertThrows(IllegalArgumentException.class, () -> equipoA.anadirPersonaje(p4));

        // Cambio de equipo de p3 de A a B
        equipoB.transferirPersonaje(p3, equipoA);
        assertEquals(2, equipoA.getCantidadPersonajes());
        assertEquals(1, equipoB.getCantidadPersonajes());
        assertTrue(equipoB.getPersonajes().contains(p3));

        // Al disolver B, el equipo queda vacío, pero el personaje sigue vivo y existe
        equipoB.disolver();
        assertEquals(0, equipoB.getCantidadPersonajes());
        assertTrue(p3.estaVivo());
        assertEquals("P3", p3.getNombre());
    }

    @Test
    void mazmorraRegistraAtacanteObjetivoYDano() {
        Equipo equipo = new Equipo("Cazadores");
        Guerrero guerrero = new Guerrero("Alan", 200, 200, 5, 20);
        equipo.anadirPersonaje(guerrero);

        Orco orco = new Orco("Orco", 50, 50, 2, 10);
        Mazmorra mazmorra = new Mazmorra("Cueva", equipo, List.of(orco));

        mazmorra.iniciarCombate();

        List<RegistroCombate> historial = mazmorra.getHistorialCombates();
        assertFalse(historial.isEmpty());

        RegistroCombate primerAtaque = historial.get(0);
        assertEquals("Alan", primerAtaque.getAtacante());
        assertEquals("Orco", primerAtaque.getObjetivo());
        assertTrue(primerAtaque.getDanoCausado() > 0);
    }
}