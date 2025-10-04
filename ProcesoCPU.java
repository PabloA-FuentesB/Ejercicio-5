package modelo;

// Proceso de CPU (Calculo intensivo)
public class ProcesoCPU extends Proceso {
    private final int factorCalculo;

    public ProcesoCPU(String nombre, int factorCalculo) {
        super(nombre);
        this.factorCalculo = factorCalculo;
    }

    @Override
    public String ejecutar() {
        // Simulación: Imita una tarea intensiva de CPU.
        return "🧠 Proceso CPU (Factor " + factorCalculo + ") ejecutando tarea de compilación o gráficos.";
    }

    public int getFactorCalculo() {
        return factorCalculo;
    }
}