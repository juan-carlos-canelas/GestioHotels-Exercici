package gestiohotels_exerciciavaluable;

import java.util.HashMap;
import java.util.Random;
import java.util.Scanner;
import java.util.ArrayList;

/**
 * EXERCICI: Gestió de Reserves d'Hotel (Mòdul de Programació — DAM)
 *
 * Esquelet inicial. Implementa TOTA la lògica dins d'aquesta classe
 * (o en altres classes del mateix paquet, sempre que aquesta sigui la
 * classe principal amb el mètode main).
 *
 * IMPORTANT: no canvies el nom del paquet, el nom del fitxer ni el nom
 * de la classe: les proves automàtiques ho requereixen.
 */
public class GestioReservesHotel {
    // --------- VARIABLES GLOBALES ---------

    // HABITACIONES
    public static final String TIPUS_ESTANDARD = "Estàndard";
    public static final String TIPUS_SUITE = "Suite";
    public static final String TIPUS_DELUXE = "Deluxe";

    // SERVICIOS
    public static final String SERVEI_ESMORZAR = "Esmorzar";
    public static final String SERVEI_GIMNAS = "Gimnàs";
    public static final String SERVEI_SPA = "Spa";
    public static final String SERVEI_PISCINA = "Piscina";

    // DATOS INICIALES
    public static final int CAPACITAT_ESTANDARD = 30;
    public static final int CAPACITAT_SUITE = 20;
    public static final int CAPACITAT_DELUXE = 10;

    // IVA
    // TODO: constants del sistema
    // - Capacitat inicial: Estàndard = 30, Suite = 20, Deluxe = 10
    // - IVA = 21 (%)
    public static final float IVA = 0.21f;

    public static Scanner sc = new Scanner(System.in);
    // TODO: estructures de dades (HashMap, ArrayList...) per a
    // - Preus habitacions: Estàndard 50€, Suite 100€, Deluxe 150€
    // - Preus serveis: Esmorzar 10€, Gimnàs 15€, Spa 20€, Piscina 25€
    // - Disponibilitat per tipus d'habitació
    // - Reserves (clau = codi de reserva de 3 dígits)

    // MI ESTRUCTURAS DE DATOS
    public static HashMap<String, Float> preusHabitacions = new HashMap<String, Float>();
    public static HashMap<String, Integer> capacitatInicial = new HashMap<String, Integer>();
    public static HashMap<String, Float> preusServeis = new HashMap<String, Float>();
    public static HashMap<String, Integer> disponibilitatHabitacions = new HashMap<String, Integer>();
    public static HashMap<Integer, ArrayList<String>> reserves = new HashMap<Integer, ArrayList<String>>();
    // GENERAMOS CODIGO UNICO
    public static Random random = new Random();

    /**
     * Método principal. Muestra el menú en un bucle
     * hasta que el usuario decide salir (opción 6).
     */
    public static void main(String[] args) {
        inicialitzarPreus();

        int opcio = 0;
        do {
            mostrarMenu();
            opcio = llegirEnter("Selecciona una opció: ");
            gestionarOpcio(opcio);
        } while (opcio != 6);

        System.out.println("Eixint del sistema... Gràcies per utilitzar el gestor de reserves!");
    }

    // TODO: implementa, com a mínim, aquestes funcions:
    // inicialitzarPreus(), mostrarMenu(), gestionarOpcio(int),
    // reservarHabitacio(), alliberarHabitacio(), consultarDisponibilitat(),
    // obtindreReserva(), obtindreReservaPerTipus(), calcularPreuTotal(),
    // generarCodiReserva()
    public static void inicialitzarPreus() {
        // Preus habitacions
        preusHabitacions.put(TIPUS_ESTANDARD, 50f);
        preusHabitacions.put(TIPUS_SUITE, 100f);
        preusHabitacions.put(TIPUS_DELUXE, 150f);

        // Capacitats inicials
        capacitatInicial.put(TIPUS_ESTANDARD, CAPACITAT_ESTANDARD);
        capacitatInicial.put(TIPUS_SUITE, CAPACITAT_SUITE);
        capacitatInicial.put(TIPUS_DELUXE, CAPACITAT_DELUXE);

        // Disponibilitat inicial (comença igual que la capacitat)
        disponibilitatHabitacions.put(TIPUS_ESTANDARD, CAPACITAT_ESTANDARD);
        disponibilitatHabitacions.put(TIPUS_SUITE, CAPACITAT_SUITE);
        disponibilitatHabitacions.put(TIPUS_DELUXE, CAPACITAT_DELUXE);

        // Preus serveis
        preusServeis.put(SERVEI_ESMORZAR, 10f);
        preusServeis.put(SERVEI_GIMNAS, 15f);
        preusServeis.put(SERVEI_SPA, 20f);
        preusServeis.put(SERVEI_PISCINA, 25f);
    }

    // MENU PRINCIPAL
    public static void mostrarMenu() {
        System.out.println("\n===== Gestió de Reserves d'Hotel =====");
        System.out.println("1. Reservar una habitació");
        System.out.println("2. Alliberar una habitació");
        System.out.println("3. Consultar disponibilitat");
        System.out.println("4. Consultar dades d'una reserva");
        System.out.println("5. Consultar reserves per tipus");
        System.out.println("6. Sortir");
    }

    /**
     * Procesa la opción elegida por el usuario y llama al método correspondiente.
     */
    public static void gestionarOpcio(int opcio) {
        switch (opcio) {
            case 3:
                consultarDisponibilitat();
                break;
            case 6:
                // Sortir: no hace falta hacer nada, porque el bucle del main
                // termina solo cuando la opción es 6. Si no existiera este case,
                // el 6 caería en el default y saldría "Opció incorrecta."
                break;
            default:
                // Cualquier número que no sea una opción válida del menú
                System.out.println("Opció incorrecta.");
                break;
        }
    }

    /**
     * Lee un número entero por teclado mostrando un mensaje. Si el usuario
     * escribe algo que no es un número, avisa y vuelve a preguntar.
     */
    static int llegirEnter(String missatge) {
        int valor = 0;
        boolean correcte = false;

        while (!correcte) {
            System.out.print(missatge);

            // Si ya no hay más datos que leer terminamos el programa
            if (!sc.hasNextLine()) {
                System.exit(0);
            }

            if (sc.hasNextInt()) {

                valor = sc.nextInt();
                correcte = true;
            } else {
                System.out.println("Has d'escriure un número.");
            }

            // Limpio lo que queda de la línea
            // para que la siguiente lectura empiece limpia
            if (sc.hasNextLine()) {
                sc.nextLine();
            }
        }

        return valor;
    }

        /**
     * Muestra la disponibilidad actual de las habitaciones.
     */
    public static void consultarDisponibilitat() {
        System.out.println("\n===== DISPONIBILITAT D'HABITACIONS =====");

        
        mostrarDisponibilitatTipus(TIPUS_ESTANDARD);
        mostrarDisponibilitatTipus(TIPUS_SUITE);
        mostrarDisponibilitatTipus(TIPUS_DELUXE);
    }

    /**
     * Pasa un precio a texto con 2 decimales 
     */
    static String formatarPreu(float preu) {
        String text = String.format("%.2f", preu);
        text = text.replace('.', ',');
        return text;
    }

   
    static void mostrarDisponibilitatTipus(String tipus) {
        int lliures = disponibilitatHabitacions.get(tipus);
        int capacitat = capacitatInicial.get(tipus);
        int ocupades = capacitat - lliures;
//Muestra las habitaciones libres y ocupadas de un tipo de habitación.
        System.out.println(tipus + ": " + lliures + " lliures, " + ocupades + " ocupades");
    }

}
