package vista;

import java.util.List;
import java.util.Scanner;

/**
 * Clase de la Vista (Vista) que maneja toda la presentación de datos
 * y la interacción con el usuario. Es el único lugar donde se usa System.out/in.
 */
public class ProcesosVista {
    private final Scanner scanner;

    public ProcesosVista() {
        this.scanner = new Scanner(System.in);
    }

    /**
     * Muestra el menú principal y pide una opción.
     * @return La opción seleccionada por el usuario.
     */
    public int mostrarMenu() {
        System.out.println("\n==============================================");
        System.out.println("     SIMULADOR DE PLANIFICADOR DE PROCESOS");
        System.out.println("==============================================");
        System.out.println("1. ➕ Registrar nuevo Proceso");
        System.out.println("2. 🏃 Ejecutar todos los Procesos (Polimórfico)");
        System.out.println("3. 📋 Mostrar Procesos registrados");
        System.out.println("4. ❌ Salir");
        return pedirEntero("Seleccione una opción: ");
    }

    public void mostrarMensaje(String mensaje) {
        System.out.println(mensaje);
    }

    public void mostrarResultadosEjecucion(List<String> resultados) {
        mostrarMensaje("\n--- INICIO DE LA EJECUCIÓN DEL PLANIFICADOR ---");
        for (String resultado : resultados) {
            System.out.println(resultado);
        }
        mostrarMensaje("--- FIN DE LA EJECUCIÓN DEL PLANIFICADOR ---");
    }

    // --- Métodos para la entrada de datos ---

    public String pedirString(String solicitud) {
        System.out.print(solicitud);
        return scanner.nextLine();
    }

    public int pedirEntero(String solicitud) {
        while (true) {
            try {
                System.out.print(solicitud);
                String entrada = scanner.nextLine();
                return Integer.parseInt(entrada);
            } catch (NumberFormatException e) {
                mostrarMensaje("Error: Por favor, ingrese un número entero válido.");
            }
        }
    }

    public boolean pedirBooleano(String solicitud) {
        while (true) {
            String respuesta = pedirString(solicitud + " (s/n): ").toLowerCase();
            if (respuesta.equals("s")) return true;
            if (respuesta.equals("n")) return false;
            mostrarMensaje("Entrada no válida. Use 's' o 'n'.");
        }
    }

    public int pedirTipoProceso() {
        System.out.println("\nSeleccione el tipo de proceso a registrar:");
        System.out.println("  1. Proceso de CPU (Cálculo)");
        System.out.println("  2. Proceso de I/O (Entrada/Salida)");
        System.out.println("  3. Daemon (Segundo Plano)");
        return pedirEntero("Tipo (1-3): ");
    }
}