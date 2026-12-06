package main;

import objetos.Arma;
import objetos.Pocion;
import entes.*;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== BIENVENIDO A CRÓNICAS DE ÉBANO ===");

        // Personajes
        Guerrero guerrero = new Guerrero("Alan", 1500, 2000, 6, 75);
        Mago mago = new Mago("Akko", 250, 300, 7, 100, 2);
        Arquero arquero = new Arquero("Aitana", 500, 750, 3, 5, 45);

        // Enemigos
        Orco orco1 = new Orco("Orco de las Tinieblas", 5000, 5000, 10, 50);
        Orco orco2 = new Orco("Orco de la Noche", 3500, 4000, 12, 65);
        Dragon dragon1 = new Dragon("Dragón del infinito", 5000, 35000, 10, 45, 3);
        Dragon dragon2 = new Dragon("Dragón Fénix", 7500, 50000, 15, 85, 2);

        // Objetos
        Arma espada = new Arma("Huso de Cinabrio", 5, 5);
        Arma libroMagico = new Arma("Cuentos de Cazadores de Dragones", 6, 15);
        Arma arco = new Arma("Aqua Simulacra", 10, 22);
        Pocion pocion1 = new Pocion("Esencia de menta", 1, 50);
        Pocion pocion2 = new Pocion("Tónica del manantial", 5, 650);

        System.out.println("¡Hasta pronto!");
    }
}
