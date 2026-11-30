public class Main {
    public static void main(String[] args) {
        // Inyecta los valores del circuito de la Actividad 3 sin editar RK4CircuitoRLC
        TablaComparativaRLC.configurarParametros(0.4, 1.0, 1.0);

        double t0 = 0.0;
        double h = 0.1;
        int nPuntos = 50; // t de 0.0 a 5.0
        double[] condicionesIniciales = {1.0, 0.0};

        TablaComparativaRLC.generarTabla(t0, h, nPuntos, condicionesIniciales);
    }
}