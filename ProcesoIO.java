package modelo;
// Proceso de Entrada/Salida (Bloqueo por I/O)
public class ProcesoIO extends Proceso {
    private final String dispositivo;

    public ProcesoIO(String nombre, String dispositivo) {
        super(nombre);
        this.dispositivo = dispositivo;
    }

    @Override
    public String ejecutar() {
        // Simulación: Imita la espera de un dispositivo externo.
        return "💿 Proceso I/O esperando datos del dispositivo: " + dispositivo + ". Bloqueado hasta completar E/S.";
    }

    public String getDispositivo() {
        return dispositivo;
    }
}
