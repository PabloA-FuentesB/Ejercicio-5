package controlador;

import modelo.ProcesosModelo;
import modelo.Proceso;
import modelo.ProcesoCPU;
import modelo.ProcesoIO;
import modelo.Daemon;
import vista.ProcesosVista;

/**
 * Clase del Controlador (Controller) que coordina las acciones entre
 * el Modelo (datos/lógica) y la Vista (interfaz), implementando el patrón MVC.
 */
public class SimuladorProcesos {
    private final ProcesosModelo model;
    private final ProcesosVista view;

    public SimuladorProcesos() {
        this.model = new ProcesosModelo();
        this.view = new ProcesosVista();
        cargarProcesosIniciales();
    }

    /**
     * Inicia el bucle principal de la aplicación.
     */
    public void iniciarSimulador() {
        int opcion;
        // Uso de do-while en lugar de while(true) y break.
        do {
            opcion = view.mostrarMenu();
            manejarOpcion(opcion);
        } while (opcion != 4);
        view.mostrarMensaje("Simulador detenido. ¡Adiós! 👋");
    }

    /**
     * Maneja la acción seleccionada por el usuario.
     * @param opcion La opción seleccionada del menú.
     */
    private void manejarOpcion(int opcion) {
        switch (opcion) {
            case 1:
                crearNuevoProceso();
                break;
            case 2:
                // El modelo ejecuta (lógica de negocio), la vista muestra los resultados.
                view.mostrarResultadosEjecucion(model.ejecutarTodosLosProcesos());
                break;
            case 3:
                mostrarProcesosRegistrados();
                break;
            case 4:
                // Salir
                break;
            default:
                view.mostrarMensaje("Opción no válida. Intente de nuevo.");
        }
    }

    /**
     * Guía al usuario a través de la creación y registro de un nuevo proceso.
     */
    private void crearNuevoProceso() {
        String nombre = view.pedirString("Ingrese el nombre del proceso: ");
        int tipo = view.pedirTipoProceso();

        Proceso nuevoProceso = switch (tipo) {
            case 1 -> crearProcesoCPU(nombre);
            case 2 -> crearProcesoIO(nombre);
            case 3 -> crearDaemon(nombre);
            default -> {
                view.mostrarMensaje("Tipo de proceso no reconocido. Abortando registro.");
                yield null;
            }
        };

        if (nuevoProceso != null) {
            model.agregarProceso(nuevoProceso);
            view.mostrarMensaje("✅ Proceso " + nuevoProceso.getNombre() + " registrado con éxito! " + nuevoProceso.toString());
        }
    }

    // Métodos privados para crear instancias específicas
    private ProcesoCPU crearProcesoCPU(String nombre) {
        int factor = view.pedirEntero("Factor de cálculo (1-10, ej: 9 para compilación): ");
        return new ProcesoCPU(nombre, Math.min(10, Math.max(1, factor)));
    }

    private ProcesoIO crearProcesoIO(String nombre) {
        String dispositivo = view.pedirString("Dispositivo I/O (Disco, Red, Teclado, etc.): ");
        return new ProcesoIO(nombre, dispositivo);
    }

    private Daemon crearDaemon(String nombre) {
        boolean esPermanente = view.pedirBooleano("¿Es un servicio permanente/critico? (s/n): ");
        return new Daemon(nombre, esPermanente);
    }
    
    /**
     * Muestra la lista de todos los procesos registrados.
     */
    private void mostrarProcesosRegistrados() {
        view.mostrarMensaje("\n--- LISTA DE PROCESOS REGISTRADOS ---");
        if (model.getListaProcesos().isEmpty()) {
            view.mostrarMensaje("No hay procesos en el planificador.");
            return;
        }
        for (Proceso p : model.getListaProcesos()) {
            view.mostrarMensaje("- " + p.toString());
        }
    }

    /**
     * Carga procesos de ejemplo al inicio (Creatividad y usabilidad).
     */
    private void cargarProcesosIniciales() {
        model.agregarProceso(new ProcesoCPU("Compilador C++", 9));
        model.agregarProceso(new ProcesoIO("Navegador Chrome", "Red"));
        model.agregarProceso(new Daemon("System Logger", true));
        model.agregarProceso(new ProcesoCPU("Procesador de Imagen", 7));
        view.mostrarMensaje("Cargados 4 procesos iniciales de ejemplo.");
    }
}