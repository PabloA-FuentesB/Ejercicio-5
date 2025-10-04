package modelo;

import java.util.concurrent.atomic.AtomicInteger;

/**
 * Clase abstracta que representa un Proceso genérico en el sistema operativo.
 * Define la estructura y el comportamiento común (PID, nombre, ejecutar).
 */
public abstract class Proceso {
    // Generador de PID atómico para asegurar unicidad y thread-safety
    private static final AtomicInteger NEXT_PID = new AtomicInteger(100);

    private final int pid;
    private final String nombre;

    /**
     * Constructor para un proceso.
     * @param nombre El nombre del proceso.
     */
    public Proceso(String nombre) {
        this.pid = NEXT_PID.getAndIncrement();
        this.nombre = nombre;
    }

    // Método abstracto: El núcleo del polimorfismo.
    public abstract String ejecutar();

    // Métodos de encapsulamiento
    public int getPid() {
        return pid;
    }

    public String getNombre() {
        return nombre;
    }

    @Override
    public String toString() {
        // Uso de getSimpleName() para mostrar el tipo de proceso de forma dinámica
        return "PID: " + pid + " | Nombre: " + nombre + " | Tipo: " + this.getClass().getSimpleName();
    }
}