# Examen ordinario - Diseño y Programación Orientado a Objetos
## S25018125 - Peña Ramírez Ángel Antonio

## Sección 1. Análisis de la problemática
En el videojuego de rol "Crónicas de Ébano", cada jugador controla un Personaje, que puede ser Guerrero, Mago o Arquero. Todo personaje tiene nombre, vida actual, vida máxima y nivel, puede atacar y recibir daño, pero cada tipo calcula su ataque de forma distinta: el Guerrero depende de su fuerza; el Mago gasta maná para lanzar hechizos; el Arquero depende de su puntería y de las flechas que le quedan.
Los personajes cargan un Inventario con capacidad máxima de peso. En él guardan

Objetos, que pueden ser Armas (con daño base) o Pociones (restauran vida y se consumen al usarse). Cuando un personaje es eliminado definitivamente, su inventario deja de existir, pero los objetos que contenía caen al suelo del mapa.

Hasta tres personajes pueden formar un Equipo para entrar a una Mazmorra. Un personaje puede cambiar de equipo, y el equipo se disuelve al terminar la mazmorra sin que desaparezcan los personajes. Los Enemigos (Orco, Dragón) también tienen vida y nivel y atacan, pero no tienen inventario ni pertenecen a equipos. Cada mazmorra registra el historial de combates: quién atacó a quién y cuánto daño causó.

**a) Clasifique cada término como clase, atributo o comportamiento (método). Justifique en una línea solo los que considere ambiguos.**

| Término   | Clase / Atributo / Método | Justificación (si es ambiguo)                                     |
|-----------|---------------------------|-------------------------------------------------------------------|
| Jugador   | Clase                     | Como tal, no es el jugador a quien modelaremos, sino al Personaje |
| Nombre    | Atributo                  | -                                                                 |
| Daño      | Método                    | Puede ser daño recibido o daño al atacar                          |
| Equipo    | Clase                     | -                                                                 |
| Poción    | Clase                     | -                                                                 |
| Mazmorra  | Clase                     | -                                                                 |
| Fuerza    | Atributo                  | -                                                                 |
| Historial | Atributo                  | -                                                                 |
| Enemigo   | Clase                     | -                                                                 |
| Capacidad | Atributo                  | -                                                                 |

**b) Personaje y Enemigo comparten varios atributos y comportamientos. ¿Propondría una jerarquía que los relacione? Decida, justifique con un criterio de herencia y señale qué elementos serían abstractos.**

Propondría una interfaz llamada "Ente" para que las implemente "Personaje" y "Enemigo". "Ente" es un Personaje, o también es un Enemigo. El elemento abstracto sería "atacar", ya que cada Ente realiza un ataque distinto (el Guerrero ataca con espadas, el Mago con hechizos, el Arquero con su nivel de puntería, etcétera). 

**c) El enunciado tiene al menos una ambigüedad. Identifíquela, diga cómo la interpreta y cómo afecta su diseño.**

No hay manera de saber el cálculo de daño por ataque de cada enemigo. Tendría que asignar una fórmula propia para calcular el ataque de cada enemigo.

## Sección 2. Diseño
Diseñe el diagrama clases del enunciado de la Sección I. Debe incluir como mínimo:
- Una clase abstracta con al menos un método abstracto, y la jerarquía de Personaje con sus
tres subtipos.
- Las clases Inventario, Objeto (con sus subtipos), Equipo y Mazmorra.
- Al menos una relación de cada tipo: herencia, asociación, agregación y composición, con
multiplicidades.
- Atributos con tipo y visibilidad (+, -, #) y al menos dos métodos en las clases principales; un
método sobrecargado señalado con una nota.
- Las clases agrupadas en al menos dos paquetes.
- Justifique por qué eligió agregación o composición entre Inventario y Objeto.

### Diagrama UML
![DiagramaUML.jpg](docs/diagramas/DiagramaUML.jpg)

### Justificación de agregación entre Inventario y Objeto
Si el inventario deja de existir, los objetos siguen existiendo (caen al suelo de mapa).

## Sección 3. Implementación del proyecto en Java
Implemente en Java la solución que analizó en las sesiones previas y que representó en el diagrama de clases de la Sección II. El proyecto debe ser un programa de consola que modele el videojuego “Crónicas de Ébano” y demuestre, mediante una clase principal y pruebas unitarias, que su diseño funciona.
A. Indicaciones generales
- Use Java 17 o superior, Maven o Gradle y JUnit 5.
- El código debe ser con base en su diagrama UML. 
- Organice las clases en al menos dos paquetes (los mismos de su diagrama), con nombres de clase en PascalCase, de métodos y atributos en camelCase y de paquetes en minúsculas.

B. Requerimientos que debe implementar

R1. Personajes y enemigos (herencia y polimorfismo).
- Personaje es una clase abstracta con nombre, vida actual, vida máxima y nivel; define recibirDano(int), estaVivo() y el método abstracto calcularAtaque() (o el nombre equivalente de su diagrama). La vida nunca baja de 0 ni supera la vida máxima.
- Guerrero, Mago y Arquero implementan su ataque así (si su diseño define otras fórmulas,  indíquelas en el README.md): Guerrero = fuerza + 2 × nivel; Mago = 2 × poderMagico + nivel  y gasta 10 de maná por hechizo, y si no tiene maná suficiente su ataque es 0; Arquero = punteria + nivel y gasta 1 flecha, y sin flechas su ataque es 0.
- Enemigo y sus subtipos Orco y Dragon (vida, nivel y ataque propio; el Dragón debe causar más daño que el Orco) se relacionan con Personaje según la decisión que justificó en el inciso I.b (superclase o interfaz común). Esa decisión debe permitir que un personaje ataque a un enemigo y viceversa mediante el tipo base, sin usar instanceof ni conversiones de tipo (casting).

R2. Objetos e inventario.
- Objeto es abstracto (nombre y peso) con el método abstracto usar(Personaje). Arma agrega daño base; Pocion agrega la vida que restaura. Usar una poción restaura vida sin exceder la vida máxima y la elimina del inventario (se consume).
- Inventario tiene capacidad máxima de peso. Debe permitir agregar y quitar objetos, consultar el peso actual y listar su contenido. Agregar un objeto que exceda la capacidad lanza una excepción (propia o estándar) con un mensaje claro.

R3. Eliminación de un personaje.
- Cuando la vida de un personaje llega a 0, su inventario deja de existir (composición: el personaje crea su propio inventario y no lo recibe de fuera) y los objetos que contenía caen al suelo del mapa (siguen existiendo, agregación). El programa debe poder consultar qué objetos hay en el suelo.

R4. Equipos.
- Equipo admite hasta 3 personajes; el cuarto se rechaza con una excepción. Un personaje puede cambiar de equipo (al agregarlo a otro equipo, deja el anterior) y disolver un equipo deja a sus personajes vivos y sin equipo. Los enemigos no pertenecen a equipos ni tienen inventario.

R5. Mazmorra e historial de combates.
- Mazmorra recibe un Equipo y una lista de enemigos, ejecuta combates por rondas y registra cada ataque (quién atacó a quién y cuánto daño causó) en un historial compuesto por objetos RegistroCombate inmutables. La mazmorra termina cuando muere todo el equipo o todos los enemigos; al terminar disuelve el equipo sin eliminar a los personajes. El historial se consulta como lista de solo lectura.

R6. Sobrecarga.
- Implemente al menos un método sobrecargado con significado real (por ejemplo, atacar(Combatiente) y atacar(Combatiente, int bonus); o agregar(Objeto) y agregar(List<Objeto>)), el mismo que señaló con una nota en el diagrama UML. Indíquelo en su Javadoc.

R7. Clase principal de demostración (Main).
Debe ejecutar, en este orden y mostrando mensajes claros en consola, un escenario que:
- Cree un Guerrero, un Mago y un Arquero, cada uno con su inventario y al menos un Arma y dos Pocion repartidas entre ellos, e intente exceder la capacidad de un inventario (capturando la excepción).
- Forme un equipo con los tres, intente agregar un cuarto personaje (excepción) y cree una mazmorra con un Orco y un Dragón.
- Simule la mazmorra por rondas hasta que termine, usando una poción durante el combate. Al menos un personaje debe ser eliminado, y el programa mostrará que sus objetos cayeron al suelo y que su inventario ya no existe.
- Al terminar, muestre que el equipo se disolvió y que los personajes sobrevivientes siguen existiendo (pasándolos a un equipo nuevo), e imprima el historial completo de combates.

R8. Pruebas unitarias (JUnit 5).
Al menos 4 pruebas que pasen, por ejemplo, puede probar:
- Ataque de cada subtipo de Personaje, incluidos Mago sin maná y Arquero sin flechas.
- recibirDano no deja la vida por debajo de 0; la Pocion no excede la vida máxima y se consume.
- Inventario rechaza un objeto que excede su capacidad; al eliminar al personaje, sus objetos pasan al suelo.
- Equipo rechaza el cuarto miembro, permite el cambio de equipo y, al disolverse, conserva a los personajes.
- Mazmorra registra correctamente atacante, objetivo y daño de un combate.

## Capturas de pantalla de ejecución (Main)
![1.png](docs/capturas/1.png)

![2.png](docs/capturas/2.png)

![3.png](docs/capturas/3.png)

## Capturas de pantalla de ejecución de las pruebas unitarias
### Prueba unitaria 1. ataquesRecursosRecibirDanoYPocion()
Verifica los ataques con recursos, ataque será 0 cuando un mago no tiene maná o cuando el arquero no tenga flechas, recibirDano no baje de 0, y Pocion no supere la vida máxima.

![PruebaUnitaria1.png](docs/capturas/PruebaUnitaria1.png)

### Prueba unitaria 2.
Verifica que el inventario rechace un objeto que excede su capacidad máxima y que al eliminar al personaje sus objetos pasen al suelo y el personaje quede sin inventario.

![PruebaUnitaria2.png](docs/capturas/PruebaUnitaria2.png)

### Prueba unitaria 3.
Verifica que rechace un cuarto integrante, permita cambiar de equipo y conserve a los personajes al disolverse.

![PruebaUnitaria3.png](docs/capturas/PruebaUnitaria3.png)

### Prueba unitaria 4.
Verifica que la mazmorra registre correctamente a los atacantes, a los objetivos y el daño en su historial de combates.

![PruebaUnitaria4.png](docs/capturas/PruebaUnitaria4.png)

### Todas las pruebas unitarias de un solo arranque
![TodasLasPruebas.png](docs/capturas/TodasLasPruebas.png)


## Video explicativo
Se adjunta un enlace de YouTube, el cual es un video explicativo acerca del videojuego desarrollado más la prueba de ejecución: https://youtu.be/2TaRSM7Jl-0