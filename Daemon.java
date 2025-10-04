package modelo;

public class Daemon extends Proceso {
    private final boolean esPermanente;

    public Daemon(String nombre, boolean esPermanente) {
        super(nombre);
        this.esPermanente = esPermanente;
    }

    @Override
    public String ejecutar() {
        // Simulación: Imita un servicio continuo en segundo plano.
        String permanencia = esPermanente ? "Permanece activo" : "Temporal";
        return "⚙️ Daemon (" + permanencia + ") ejecutando servicio de monitoreo o registro de eventos.";
    }

    public boolean esPermanente() {
        return esPermanente;
    }
}