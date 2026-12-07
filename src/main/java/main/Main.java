package main;

import entes.*;
import objetos.Objeto;
import objetos.Arma;
import objetos.Pocion;

import jugabilidad.*;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== BIENVENIDO A CRÓNICAS DE ÉBANO ===");

        // Personajes
        Guerrero guerrero = new Guerrero("Alan", 1500, 2000, 6, 75);
        Mago mago = new Mago("Akko", 250, 300, 7, 100, 2);
        Arquero arquero = new Arquero("Aitana", 500, 750, 3, 5, 45);

        // Enemigos
        Orco orco1 = new Orco("Orco de las Tinieblas", 1200, 1200, 5, 45);
        Orco orco2 = new Orco("Orco de la Noche", 900, 1000, 4, 40);
        Dragon dragon1 = new Dragon("Dragón del infinito", 1800, 1800, 6, 35, 3);
        Dragon dragon2 = new Dragon("Dragón Fénix", 670, 700, 15, 85, 2);

        // Objetos
        Arma espada = new Arma("Huso de Cinabrio", 5, 5);
        Arma libroMagico = new Arma("Cuentos de Cazadores de Dragones", 6, 15);
        Arma arco = new Arma("Aqua Simulacra", 10, 22);
        Arma mandoble = new Arma("Niflheim", 45, 60);
        Pocion pocion1 = new Pocion("Esencia de menta", 1, 50);
        Pocion pocion2 = new Pocion("Tónica del manantial", 5, 650);

        // Inventario
        guerrero.getInventario().anadirObjeto(espada);
        guerrero.getInventario().anadirObjeto(pocion2);
        mago.getInventario().anadirObjeto(libroMagico);
        mago.getInventario().anadirObjeto(pocion1);
        arquero.getInventario().anadirObjeto(arco);
        arquero.getInventario().anadirObjeto(pocion1);

        try {
            guerrero.getInventario().anadirObjeto(mandoble);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        System.out.println("Inventario de " + guerrero.getNombre() + ": " + guerrero.getInventario().listarContenido());

        // Equipos y cambios
        Equipo vanguardia = new Equipo("Permafrost");
        Equipo reserva = new Equipo("National");

        vanguardia.anadirPersonaje(guerrero);
        vanguardia.anadirPersonaje(mago);
        reserva.anadirPersonaje(arquero);

        // Aitana cambia de 'reserva' a 'vanguardia'
        vanguardia.transferirPersonaje(arquero, reserva);
        System.out.println("Integrantes en \"" + vanguardia.getNombre() + "\": " + vanguardia.getCantidadPersonajes());

        // Combate en la mazmorra
        System.out.println("\nCOMBATE");
        Mazmorra mazmorra = new Mazmorra("Glaciar Invertido", vanguardia, List.of(orco1, orco2, dragon1));

        mazmorra.iniciarCombate();

        // Historial de combates
        System.out.println("\nHistorial de Combates");
        for(RegistroCombate registro : mazmorra.getHistorialCombates()) {
            System.out.println(registro);
        }

        // Objetos en el suelo
        System.out.println("\nObjetos caídos al suelo");
        List<Objeto> suelo = mazmorra.getObjetosEnSuelo();
        if(suelo.isEmpty()) {
            System.out.println("No hay objetos en el suelo.");
        } else {
            for(Objeto objeto : suelo) {
                System.out.println("En el suelo: " + objeto);
            }
        }

        // Estado final
        System.out.println("\nEstado final tras el combate en la mazmorra");
        System.out.println("Personajes restantes en el equipo disuelto: " + vanguardia.getCantidadPersonajes());
        System.out.println(guerrero.getNombre() + " | Vida: " + guerrero.getVidaActual() + "/" + guerrero.getVidaMaxima());
        System.out.println(mago.getNombre() + " | Vida: " + mago.getVidaActual() + "/" + mago.getVidaMaxima());
        System.out.println(arquero.getNombre() + " | Vida: " + arquero.getVidaActual() + "/" + arquero.getVidaMaxima());

        System.out.println("¡Hasta pronto!");
    }
}
