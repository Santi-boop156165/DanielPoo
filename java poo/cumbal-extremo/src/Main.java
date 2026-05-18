import servicio.AgenciaServicio;
import modelo.Expedicion;
import modelo.Participante;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    // ── Colores ANSI ───────────────────────────────────────────────────────────
    static final String RESET   = "\u001B[0m";
    static final String BOLD    = "\u001B[1m";
    static final String CYAN    = "\u001B[36m";
    static final String GREEN   = "\u001B[32m";
    static final String YELLOW  = "\u001B[33m";
    static final String RED     = "\u001B[31m";
    static final String BLUE    = "\u001B[34m";
    static final String WHITE   = "\u001B[37m";

    static Scanner scanner = new Scanner(System.in);
    static AgenciaServicio agencia = new AgenciaServicio();

    public static void main(String[] args) {
        limpiarPantalla();
        mostrarBanner();
        pausar();

        int opcion;
        do {
            limpiarPantalla();
            mostrarMenuPrincipal();
            opcion = leerEntero(CYAN + "  Seleccione una opción" + RESET + ": ");

            switch (opcion) {
                case 1: registrarExpedicion();        break;
                case 2: inscribirParticipante();      break;
                case 3: eliminarParticipante();       break;
                case 4: consultarPorDificultad();     break;
                case 5: calcularSeguros();            break;
                case 6: reporteExpedicionesLargas();  break;
                case 7: consultarParticipantes();     break;
                case 8: listarTodasLasExpediciones(); break;
                case 0:
                    limpiarPantalla();
                    printLinea(CYAN, 52);
                    System.out.println(CYAN + "  ¡Hasta luego! Buenas expediciones 🏔" + RESET);
                    printLinea(CYAN, 52);
                    System.out.println();
                    break;
                default:
                    printError("Opción no válida. Intente de nuevo.");
                    pausar();
            }

        } while (opcion != 0);

        scanner.close();
    }

    // ══════════════════════════════════════════════════════════════════════════
    //  BANNER Y MENÚ
    // ══════════════════════════════════════════════════════════════════════════

    static void mostrarBanner() {
        System.out.println();
        System.out.println(CYAN + BOLD);
        System.out.println("  ╔══════════════════════════════════════════════════╗");
        System.out.println("  ║                                                  ║");
        System.out.println("  ║        🏔  CUMBAL EXTREMO  🏔                   ║");
        System.out.println("  ║    Agencia de Viajes y Turismo de Aventura       ║");
        System.out.println("  ║                                                  ║");
        System.out.println("  ╚══════════════════════════════════════════════════╝");
        System.out.println(RESET);
        System.out.println(WHITE + "  Sistema de gestión de expediciones de alta montaña" + RESET);
        System.out.println();
    }

    static void mostrarMenuPrincipal() {
        mostrarBanner();
        System.out.println(BOLD + YELLOW + "  ┌─────────────────────────────────────────────────┐");
        System.out.println("  │               MENÚ PRINCIPAL                    │");
        System.out.println("  └─────────────────────────────────────────────────┘" + RESET);
        System.out.println();
        System.out.println(GREEN  + "  [1]" + RESET + "  Registrar expedición");
        System.out.println(GREEN  + "  [2]" + RESET + "  Inscribir participante en expedición");
        System.out.println(GREEN  + "  [3]" + RESET + "  Eliminar participante de expedición");
        System.out.println(GREEN  + "  [4]" + RESET + "  Consultar expediciones por dificultad");
        System.out.println(GREEN  + "  [5]" + RESET + "  Calcular total de seguros médicos");
        System.out.println(GREEN  + "  [6]" + RESET + "  Reporte: expediciones con duración > 3 días");
        System.out.println(GREEN  + "  [7]" + RESET + "  Ver participantes de una expedición");
        System.out.println(GREEN  + "  [8]" + RESET + "  Listar todas las expediciones");
        System.out.println(RED    + "  [0]" + RESET + "  Salir");
        System.out.println();
        printLinea(YELLOW, 52);
        System.out.println();
    }

    // ══════════════════════════════════════════════════════════════════════════
    //  RF1 – REGISTRAR EXPEDICIÓN
    // ══════════════════════════════════════════════════════════════════════════

    static void registrarExpedicion() {
        limpiarPantalla();
        printTitulo("REGISTRAR EXPEDICIÓN");

        System.out.print(WHITE + "  Nombre de la expedición : " + RESET);
        String nombre = scanner.nextLine().trim();

        System.out.print(WHITE + "  Destino geográfico      : " + RESET);
        String destino = scanner.nextLine().trim();

        String dificultad = leerDificultad();

        int duracion = leerEntero(WHITE + "  Duración en días        : " + RESET);
        double costo = leerDouble(WHITE + "  Costo base ($)          : " + RESET);

        String resultado = agencia.registrarExpedicion(nombre, destino, dificultad, duracion, costo);
        System.out.println();
        printExito(resultado);
        pausar();
    }

    // ══════════════════════════════════════════════════════════════════════════
    //  RF2 + RF3 – INSCRIBIR PARTICIPANTE
    // ══════════════════════════════════════════════════════════════════════════

    static void inscribirParticipante() {
        limpiarPantalla();
        printTitulo("INSCRIBIR PARTICIPANTE");

        if (agencia.getCatalogo().isEmpty()) {
            printError("No hay expediciones registradas. Registre una primero.");
            pausar();
            return;
        }

        tablaExpediciones(agencia.getCatalogo());

        System.out.print(WHITE + "  Nombre de la expedición : " + RESET);
        String nombreExp = scanner.nextLine().trim();

        System.out.println();
        printSubtitulo("Datos del participante");

        System.out.print(WHITE + "  Nombre completo         : " + RESET);
        String nombre = scanner.nextLine().trim();

        System.out.print(WHITE + "  Documento de identidad  : " + RESET);
        String documento = scanner.nextLine().trim();

        int edad      = leerEntero(WHITE + "  Edad                    : " + RESET);
        double peso   = leerDouble(WHITE + "  Peso (kg)               : " + RESET);
        double seguro = leerDouble(WHITE + "  Valor seguro médico ($) : " + RESET);

        String resultado = agencia.inscribirParticipante(nombreExp, nombre, documento, edad, peso, seguro);
        System.out.println();

        if (resultado.startsWith("REGISTRO DENEGADO") || resultado.startsWith("ERROR")) {
            printError(resultado);
        } else {
            printExito(resultado);
        }
        pausar();
    }

    // ══════════════════════════════════════════════════════════════════════════
    //  RF4 – ELIMINAR PARTICIPANTE
    // ══════════════════════════════════════════════════════════════════════════

    static void eliminarParticipante() {
        limpiarPantalla();
        printTitulo("ELIMINAR PARTICIPANTE");

        if (agencia.getCatalogo().isEmpty()) {
            printError("No hay expediciones registradas.");
            pausar();
            return;
        }

        tablaExpediciones(agencia.getCatalogo());

        System.out.print(WHITE + "  Nombre de la expedición : " + RESET);
        String nombreExp = scanner.nextLine().trim();

        System.out.print(WHITE + "  Documento a eliminar    : " + RESET);
        String documento = scanner.nextLine().trim();

        String resultado = agencia.eliminarParticipante(nombreExp, documento);
        System.out.println();
        if (resultado.startsWith("ERROR")) {
            printError(resultado);
        } else {
            printExito(resultado);
        }
        pausar();
    }

    // ══════════════════════════════════════════════════════════════════════════
    //  RF5 – CONSULTAR POR DIFICULTAD
    // ══════════════════════════════════════════════════════════════════════════

    static void consultarPorDificultad() {
        limpiarPantalla();
        printTitulo("CONSULTAR POR DIFICULTAD");

        String dificultad = leerDificultad();
        ArrayList<Expedicion> lista = agencia.consultarPorDificultad(dificultad);

        System.out.println();
        if (lista.isEmpty()) {
            printError("No se encontraron expediciones con dificultad '" + dificultad.toUpperCase() + "'.");
        } else {
            printSubtitulo("Expediciones con dificultad: " + colorDificultad(dificultad));
            tablaExpediciones(lista);
        }
        pausar();
    }

    // ══════════════════════════════════════════════════════════════════════════
    //  RF6 – CALCULAR SEGUROS
    // ══════════════════════════════════════════════════════════════════════════

    static void calcularSeguros() {
        limpiarPantalla();
        printTitulo("CALCULAR SEGUROS MÉDICOS");

        if (agencia.getCatalogo().isEmpty()) {
            printError("No hay expediciones registradas.");
            pausar();
            return;
        }

        tablaExpediciones(agencia.getCatalogo());

        System.out.print(WHITE + "  Nombre de la expedición : " + RESET);
        String nombreExp = scanner.nextLine().trim();

        String resultado = agencia.calcularSeguros(nombreExp);
        System.out.println();
        if (resultado.startsWith("ERROR")) {
            printError(resultado);
        } else {
            printExito(resultado);
        }
        pausar();
    }

    // ══════════════════════════════════════════════════════════════════════════
    //  RF7 – REPORTE EXPEDICIONES LARGAS
    // ══════════════════════════════════════════════════════════════════════════

    static void reporteExpedicionesLargas() {
        limpiarPantalla();
        printTitulo("REPORTE: EXPEDICIONES CON DURACIÓN > 3 DÍAS");

        int cantidad = agencia.reporteExpedicionesLargas();

        System.out.println();
        System.out.println(BOLD + "  Resultado del reporte:" + RESET);
        System.out.println();
        System.out.println("  " + CYAN + "┌──────────────────────────────────────────┐" + RESET);
        System.out.printf("  " + CYAN + "│" + RESET + BOLD + "  Expediciones con duración > 3 días: " + GREEN + "%-4d" + RESET + CYAN + "│" + RESET + "%n", cantidad);
        System.out.println("  " + CYAN + "└──────────────────────────────────────────┘" + RESET);
        System.out.println();

        // Detalle de cuáles son
        ArrayList<Expedicion> largas = new ArrayList<>();
        for (Expedicion e : agencia.getCatalogo()) {
            if (e.getDuracionDias() > 3) largas.add(e);
        }
        if (!largas.isEmpty()) {
            printSubtitulo("Detalle:");
            tablaExpediciones(largas);
        }
        pausar();
    }

    // ══════════════════════════════════════════════════════════════════════════
    //  RF8 – VER PARTICIPANTES
    // ══════════════════════════════════════════════════════════════════════════

    static void consultarParticipantes() {
        limpiarPantalla();
        printTitulo("PARTICIPANTES DE UNA EXPEDICIÓN");

        if (agencia.getCatalogo().isEmpty()) {
            printError("No hay expediciones registradas.");
            pausar();
            return;
        }

        tablaExpediciones(agencia.getCatalogo());

        System.out.print(WHITE + "  Nombre de la expedición : " + RESET);
        String nombreExp = scanner.nextLine().trim();

        Expedicion exp = agencia.buscarExpedicion(nombreExp);
        System.out.println();

        if (exp == null) {
            printError("No se encontró la expedición '" + nombreExp + "'.");
        } else if (exp.getParticipantes().isEmpty()) {
            printError("La expedición '" + nombreExp + "' no tiene participantes inscritos.");
        } else {
            printSubtitulo("Participantes de: " + CYAN + exp.getNombre() + RESET);
            tablaParticipantes(exp.getParticipantes());
        }
        pausar();
    }

    // ══════════════════════════════════════════════════════════════════════════
    //  LISTAR TODAS LAS EXPEDICIONES
    // ══════════════════════════════════════════════════════════════════════════

    static void listarTodasLasExpediciones() {
        limpiarPantalla();
        printTitulo("CATÁLOGO DE EXPEDICIONES");

        if (agencia.getCatalogo().isEmpty()) {
            printError("No hay expediciones registradas.");
        } else {
            tablaExpediciones(agencia.getCatalogo());
        }
        pausar();
    }

    // ══════════════════════════════════════════════════════════════════════════
    //  TABLAS
    // ══════════════════════════════════════════════════════════════════════════

    static void tablaExpediciones(ArrayList<Expedicion> lista) {
        System.out.println();
        String fmt = "  %-22s %-18s %-8s %-9s %-12s %-6s%n";
        System.out.println(BOLD + BLUE);
        System.out.printf(fmt, "NOMBRE", "DESTINO", "DIFIC.", "DÍAS", "COSTO BASE", "PART.");
        System.out.println("  " + "─".repeat(82) + RESET);
        for (Expedicion e : lista) {
            System.out.printf("  " + WHITE + "%-22s" + RESET +
                              " %-18s" +
                              " %-8s" +
                              " %-9d" +
                              " $%-11.2f" +
                              " %-6d%n",
                e.getNombre(),
                e.getDestino(),
                colorDificultad(e.getDificultad()),
                e.getDuracionDias(),
                e.getCostoBase(),
                e.getParticipantes().size()
            );
        }
        System.out.println("  " + BLUE + "─".repeat(82) + RESET);
        System.out.println();
    }

    static void tablaParticipantes(ArrayList<Participante> lista) {
        System.out.println();
        String fmt = "  %-24s %-14s %-6s %-9s %-14s%n";
        System.out.println(BOLD + BLUE);
        System.out.printf(fmt, "NOMBRE COMPLETO", "DOCUMENTO", "EDAD", "PESO(kg)", "SEGURO($)");
        System.out.println("  " + "─".repeat(72) + RESET);
        for (Participante p : lista) {
            System.out.printf("  " + WHITE + "%-24s" + RESET +
                              " %-14s" +
                              " %-6d" +
                              " %-9.1f" +
                              " $%-13.2f%n",
                p.getNombreCompleto(),
                p.getDocumento(),
                p.getEdad(),
                p.getPeso(),
                p.getValorSeguro()
            );
        }
        System.out.println("  " + BLUE + "─".repeat(72) + RESET);
        System.out.println();
    }

    // ══════════════════════════════════════════════════════════════════════════
    //  HELPERS DE UI
    // ══════════════════════════════════════════════════════════════════════════

    static void printTitulo(String texto) {
        System.out.println();
        System.out.println(BOLD + CYAN + "  ╔══════════════════════════════════════════════════╗");
        System.out.printf( BOLD + CYAN + "  ║  %-48s║%n", texto);
        System.out.println(BOLD + CYAN + "  ╚══════════════════════════════════════════════════╝" + RESET);
        System.out.println();
    }

    static void printSubtitulo(String texto) {
        System.out.println(BOLD + YELLOW + "  ▶  " + texto + RESET);
    }

    static void printExito(String texto) {
        System.out.println(GREEN + "  ✔  " + texto + RESET);
    }

    static void printError(String texto) {
        System.out.println(RED + "  ✘  " + texto + RESET);
    }

    static void printLinea(String color, int largo) {
        System.out.println(color + "  " + "─".repeat(largo) + RESET);
    }

    static String colorDificultad(String dif) {
        switch (dif.toLowerCase()) {
            case "bajo":  return GREEN  + "BAJO"  + RESET;
            case "medio": return YELLOW + "MEDIO" + RESET;
            case "alto":  return RED    + "ALTO"  + RESET;
            default:      return dif.toUpperCase();
        }
    }

    static void limpiarPantalla() {
        // Funciona en terminales ANSI (macOS, Linux, Windows Terminal)
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }

    static void pausar() {
        System.out.println();
        System.out.print(YELLOW + "  Presione ENTER para continuar..." + RESET);
        scanner.nextLine();
    }

    // ══════════════════════════════════════════════════════════════════════════
    //  HELPERS DE LECTURA
    // ══════════════════════════════════════════════════════════════════════════

    static String leerDificultad() {
        String dificultad;
        while (true) {
            System.out.print(WHITE + "  Nivel de dificultad (bajo/medio/alto): " + RESET);
            dificultad = scanner.nextLine().trim().toLowerCase();
            if (dificultad.equals("bajo") || dificultad.equals("medio") || dificultad.equals("alto")) {
                break;
            }
            printError("Valor inválido. Solo se acepta: bajo, medio o alto.");
        }
        return dificultad;
    }

    static int leerEntero(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                printError("Entrada inválida. Ingrese un número entero.");
            }
        }
    }

    static double leerDouble(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            try {
                return Double.parseDouble(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                printError("Entrada inválida. Ingrese un número válido.");
            }
        }
    }
}
