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
            case 1:
                reservarHabitacio();
                break;
            case 2:
                alliberarHabitacio();
                break;
            case 3:
                consultarDisponibilitat();
                break;
            case 4:
                obtindreReserva();
                break;
            case 5:
                obtindreReservaPerTipus();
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

    // Pasa un precio a texto con 2 decimales

    static String formatarPreu(float preu) {
        String text = String.format("%.2f", preu);
        text = text.replace('.', ',');
        return text;
    }

    static void mostrarDisponibilitatTipus(String tipus) {
        int lliures = disponibilitatHabitacions.get(tipus);
        int capacitat = capacitatInicial.get(tipus);
        int ocupades = capacitat - lliures;
        // Muestra las habitaciones libres y ocupadas de un tipo de habitación.
        System.out.println(tipus + ": " + lliures + " lliures, " + ocupades + " ocupades");
    }

    // Pregunta al usuario un tipo de habitación

    public static String seleccionarTipusHabitacio() {
        int opcio = llegirEnter("Tria el tipus d'habitació (0 = Sortir): ");

        // Compruebo el número introducido
        switch (opcio) {
            case 1:
                return TIPUS_ESTANDARD;
            case 2:
                return TIPUS_SUITE;
            case 3:
                return TIPUS_DELUXE;
            case 0:
                return null;
            default:
                System.out.println("Opció incorrecta.");
                return null;
        }
    }

    // Muestro la disponibilidad y el precio de cada tipo de habitación,

    public static String seleccionarTipusHabitacioDisponible() {
        System.out.println("\nTipus d'habitació disponibles:");

        int disponiblesEstandard = disponibilitatHabitacions.get(TIPUS_ESTANDARD);
        float preuEstandard = preusHabitacions.get(TIPUS_ESTANDARD);

        System.out.println("1. Estàndard - " + disponiblesEstandard + " disponibles - " + (int) preuEstandard + "€");

        int disponiblesSuite = disponibilitatHabitacions.get(TIPUS_SUITE);
        float preuSuite = preusHabitacions.get(TIPUS_SUITE);
        System.out.println("2. Suite - " + disponiblesSuite + " disponibles - " + (int) preuSuite + "€");

        int disponiblesDeluxe = disponibilitatHabitacions.get(TIPUS_DELUXE);
        float preuDeluxe = preusHabitacions.get(TIPUS_DELUXE);
        System.out.println("3. Deluxe - " + disponiblesDeluxe + " disponibles - " + (int) preuDeluxe + "€");

        String tipusSeleccionat = seleccionarTipusHabitacio();

        // Si ha elegido algo válido, compruebo la disponibilidad
        if (tipusSeleccionat != null) {
            int disponibles = disponibilitatHabitacions.get(tipusSeleccionat);

            if (disponibles > 0) {
                return tipusSeleccionat;
            } else {
                System.out.println("No queden habitacions disponibles");
                return null;
            }
        }

        return null;
    }

    // Permito elegir servicios adicionales (entre 0 y 4, sin repetir)

    public static ArrayList<String> seleccionarServeis() {
        // Aquí guardo los servicios elegidos
        ArrayList<String> serveisSeleccionats = new ArrayList<String>();

        System.out.println("\nServeis addicionals (0-4):");
        System.out.println("0. Sortir");
        System.out.println("1. Esmorzar (10€)");
        System.out.println("2. Gimnàs (15€)");
        System.out.println("3. Spa (20€)");
        System.out.println("4. Piscina (25€)");

        // Repito hasta que el usuario escriba 0 o ya tenga los 4 servicios
        int opcio = -1;
        while (opcio != 0 && serveisSeleccionats.size() < 4) {

            opcio = llegirEnter("Selecciona servei: ");

            // Compruebo qué servicio ha elegido
            String serveiElegit = null;

            if (opcio == 1) {
                serveiElegit = SERVEI_ESMORZAR;
            } else if (opcio == 2) {
                serveiElegit = SERVEI_GIMNAS;
            } else if (opcio == 3) {
                serveiElegit = SERVEI_SPA;
            } else if (opcio == 4) {
                serveiElegit = SERVEI_PISCINA;
            } else if (opcio != 0) {
                System.out.println("Opció incorrecta.");
            }

            // Si ha elegido un servicio válido
            if (serveiElegit != null) {

                // Compruebo si ya está en la lista para no repetirlo
                boolean esta = false;
                for (int i = 0; i < serveisSeleccionats.size(); i++) {
                    if (serveisSeleccionats.get(i).equals(serveiElegit)) {
                        esta = true;
                    }
                }

                // Si no está repetido, lo añado
                if (!esta) {
                    serveisSeleccionats.add(serveiElegit);
                    System.out.println("Servei afegit: " + serveiElegit);
                } else {
                    System.out.println("Aquest servei ja està seleccionat.");
                }
            }
        }

        return serveisSeleccionats;
    }

    // Calcula y devuelve el coste total de la reserva, incluyendo la
    // habitación, los servicios seleccionados y el IVA.

    public static float calcularPreuTotal(String tipusHabitacio, ArrayList<String> serveisSeleccionats) {
        // Obtengo el precio base de la habitación según el tipo elegido
        float preuHabitacio = preusHabitacions.get(tipusHabitacio);

        float subtotal = preuHabitacio;

        // Recorro la lista de servicios seleccionados y sumo su precio
        for (int i = 0; i < serveisSeleccionats.size(); i++) {
            String servei = serveisSeleccionats.get(i);
            float preuServei = preusServeis.get(servei);
            subtotal = subtotal + preuServei;
        }

        float iva = subtotal * IVA;
        float total = subtotal + iva;

        return total;
    }

    public static int generarCodiReserva() {
        // Variable para guardar el código generado
        int codigo = 0;
        boolean existe = true;

        while (existe) {

            codigo = random.nextInt(900) + 100;

            // Compruebo si este código ya existe en el HashMap de reservas
            if (reserves.containsKey(codigo)) {
                existe = true;
            } else {
                existe = false;
            }
        }

        return codigo;
    }

    /**
     * Gestiono todo el proceso de reserva:
     * 
     */
    public static void reservarHabitacio() {
        System.out.println("\n===== RESERVAR HABITACIÓ =====");

        // Elijo el tipo. Si es null, el usuario ha salido, se ha equivocado o no quedan
        // habitaciones
        String tipus = seleccionarTipusHabitacioDisponible();
        if (tipus == null) {
            return;
        }

        // Servicios, precio y código
        ArrayList<String> serveis = seleccionarServeis();
        float preuTotal = calcularPreuTotal(tipus, serveis);
        int codi = generarCodiReserva();

        // Preparo la lista con los datos: tipo, precio y después los servicios
        ArrayList<String> dades = new ArrayList<String>();
        dades.add(tipus);
        dades.add(formatarPreu(preuTotal));
        for (int i = 0; i < serveis.size(); i++) {
            dades.add(serveis.get(i));
        }

        reserves.put(codi, dades);

        // Resto 1 a la disponibilidad del tipo
        int disponibles = disponibilitatHabitacions.get(tipus);
        disponibilitatHabitacions.put(tipus, disponibles - 1);

        System.out.println("Reserva creada");
        System.out.println("Codi de reserva: " + codi);
        System.out.println("Preu total: " + formatarPreu(preuTotal) + " €");
    }

    // Consulto y muestra en detalle la información de una reserva.

    public static void mostrarDadesReserva(int codi) {
        ArrayList<String> dades = reserves.get(codi);

        System.out.println("Codi de reserva: " + codi);
        System.out.println("Tipus d'habitació: " + dades.get(0));
        System.out.println("Preu total: " + dades.get(1) + " €");

        // Los servicios empiezan en la posición 2 de la lista
        String serveis = "";
        for (int i = 2; i < dades.size(); i++) {
            serveis = serveis + dades.get(i);
            if (i < dades.size() - 1) {
                serveis = serveis + ", ";
            }
        }

        if (serveis.equals("")) {
            serveis = "cap";
        }
        System.out.println("Serveis: " + serveis);
        System.out.println("-----------------------------");
    }

    // consulto los detalles de una reserva introduciendo el código.

    public static void obtindreReserva() {
        System.out.println("\n===== CONSULTAR RESERVA =====");

        int codi = llegirEnter("Codi de reserva (0 = Sortir): ");

        // El 0 sirve para salir
        if (codi == 0) {
            return;
        }

        if (reserves.containsKey(codi)) {
            mostrarDadesReserva(codi);
        } else {
            System.out.println("Codi de reserva no trobat.");
        }
    }

    public static void alliberarHabitacio() {
        System.out.println("\n===== ALLIBERAR HABITACIÓ =====");

        int codi = llegirEnter("Codi de reserva (0 = Sortir): ");

        // El 0 sirve para salir
        if (codi == 0) {
            return;
        }

        if (reserves.containsKey(codi)) {
            // El tipo de habitación está en la posición 0 de la lista
            ArrayList<String> dades = reserves.get(codi);
            String tipus = dades.get(0);

            // Devuelvo la habitación: sumo 1 a la disponibilidad
            int disponibles = disponibilitatHabitacions.get(tipus);
            disponibilitatHabitacions.put(tipus, disponibles + 1);

            // Elimino la reserva
            reserves.remove(codi);

            System.out.println("Reserva " + codi + " alliberada.");
        } else {
            System.out.println("Codi de reserva no trobat.");
        }
    }

    // Función recursiva. Muestra los datos de todas las reservas

    public static void llistarReservesPerTipus(int[] codis, String tipus) {
        // Caso base: si no quedan códigos, terminamos
        if (codis.length == 0) {
            return;
        }

        // Miro el primer código del array
        int primer = codis[0];
        ArrayList<String> dades = reserves.get(primer);
        if (dades.get(0).equals(tipus)) {
            mostrarDadesReserva(primer);
        }

        // Creo un array nuevo sin el primer elemento y me llamo a mí misma
        int[] resta = new int[codis.length - 1];
        for (int i = 1; i < codis.length; i++) {
            resta[i - 1] = codis[i];
        }
        llistarReservesPerTipus(resta, tipus);
    }

    // Muestro todas las reservas existentes de un tipo de habitación

    public static void obtindreReservaPerTipus() {
        System.out.println("\n===== CONSULTAR RESERVES PER TIPUS =====");
        System.out.println("1. Estàndard");
        System.out.println("2. Suite");
        System.out.println("3. Deluxe");

        // Si el usuario elige 0 o una opción incorrecta, devuelve null
        String tipus = seleccionarTipusHabitacio();
        if (tipus == null) {
            return;
        }

        // Paso todos los códigos del HashMap a un array para poder usar la recursividad
        int[] codis = new int[reserves.size()];
        int posicio = 0;
        for (int codi : reserves.keySet()) {
            codis[posicio] = codi;
            posicio++;
        }

        // Cuento cuántas reservas hay de este tipo
        int quantes = 0;
        for (int i = 0; i < codis.length; i++) {
            ArrayList<String> dades = reserves.get(codis[i]);
            if (dades.get(0).equals(tipus)) {
                quantes++;
            }
        }

        if (quantes == 0) {
            System.out.println("No hi ha reserves del tipus " + tipus + ".");
        } else {
            System.out.println("Reserves del tipus " + tipus + ":");
            llistarReservesPerTipus(codis, tipus);
        }
    }

}
