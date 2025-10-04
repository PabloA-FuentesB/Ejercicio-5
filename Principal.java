package principal;

import controlador.SimuladorProcesos;

/**
 * Clase principal que contiene el método main, el punto de entrada de la aplicación.
 * Mantiene el main separado del Controller (SimuladorProcesos) siguiendo MVC.
 */
public class Principal {

    /**
     * Método de inicio del programa.
     * @param args Argumentos de la línea de comandos (no utilizados).
     */
    public static void main(String[] args) {
        // 1. Inicializa el Controlador (SimuladorProcesos)
        SimuladorProcesos simulador = new SimuladorProcesos();
        
        // 2. Inicia el flujo de la aplicación
        simulador.iniciarSimulador();
    }
}