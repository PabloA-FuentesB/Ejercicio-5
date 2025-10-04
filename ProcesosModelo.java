package modelo;

import java.util.ArrayList;
import java.util.List;

/**
 * Clase del Modelo (Model) que gestiona el estado del sistema:
 * la lista de procesos y la lógica de ejecución del planificador.
 */
public class ProcesosModelo {
    private final List<Proceso> listaProcesos;

    public ProcesosModelo() {
        this.listaProcesos = new ArrayList<>();
    }

    /**
     * Agrega cualquier tipo de proceso (ProcesoCPU, ProcesoIO, Daemon)
     * a la lista general, aprovechando la herencia.
     * @param p El proceso a agregar.
     */
    public void agregarProceso(Proceso p) {
        listaProcesos.add(p);
    }

    /**
     * Ejecuta todos los procesos de forma polimórfica.
     * El planificador (esta clase) no necesita "saber" el tipo específico,
     * simplemente llama a ejecutar().
     * @return Una lista de Strings con los resultados de la ejecución de cada proceso.
     */
    public List<String> ejecutarTodosLosProcesos() {
        List<String> resultados = new ArrayList<>();
        if (listaProcesos.isEmpty()) {
            resultados.add("El planificador está vacío. No hay procesos que ejecutar.");
            return resultados;
        }

        for (Proceso p : listaProcesos) {
            // POLIMORFISMO en acción: p.ejecutar() llama al método correcto
            // de la subclase (CPU, IO o Daemon).
            String resultadoEjecucion = String.format("--- [%s] ejecutando: %s", p.toString(), p.ejecutar());
            resultados.add(resultadoEjecucion);
        }
        return resultados;
    }

    public List<Proceso> getListaProcesos() {
        return listaProcesos;
    }
}