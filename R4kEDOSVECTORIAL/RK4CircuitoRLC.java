public class RK4CircuitoRLC {

    // Parámetros del circuito RLC (R = 0.4, L = 1.0, C = 1.0)
    public static double R = 0.4;
    public static double L = 1.0;
    public static double C = 1.0;

    // Sistema equivalente: dy1/dt = y2, dy2/dt = -0.4*y2 - 1.0*y1
    public static double[] evaluarSistema(double t, double[] Y) {
        double y1 = Y[0];
        double y2 = Y[1];

        double dy1 = y2;
        double dy2 = -(R / L) * y2 - (1.0 / (L * C)) * y1;

        return new double[]{dy1, dy2};
    }

    // Solución analítica exacta de la Actividad 3
    public static double qExacta(double t) {
        double wd = Math.sqrt(0.96);
        return Math.exp(-0.2 * t) * (Math.cos(wd * t) + (0.2 / wd) * Math.sin(wd * t));
    }

    public static double[] sumaEscalada(double[] A, double factor, double[] B) {
        int n = A.length;
        double[] res = new double[n];
        for (int i = 0; i < n; i++) {
            res[i] = A[i] + factor * B[i];
        }
        return res;
    }

    public static void ejecutarSimulacion(double t0, double h, int nPuntos, double[] YInicial) {
        double[] Y = YInicial.clone();
        double t = t0;

        System.out.printf("=== PRUEBA EXPERIMENTAL CON h = %.2f (nPuntos = %d) ===\n", h, nPuntos);
        System.out.println("n\t t_n\t\t y1 (RK4)\t y2 (Corr)\t q_exacta\t Error Abs");
        System.out.println("----------------------------------------------------------------------------------");

        double qEx = qExacta(t);
        System.out.printf("%d\t %.4f\t %.6f\t %.6f\t %.6f\t %.2e\n",
                0, t, Y[0], Y[1], qEx, Math.abs(qEx - Y[0]));

        for (int i = 0; i < nPuntos; i++) {
            double[] k1 = evaluarSistema(t, Y);
            double[] k2 = evaluarSistema(t + h / 2.0, sumaEscalada(Y, h / 2.0, k1));
            double[] k3 = evaluarSistema(t + h / 2.0, sumaEscalada(Y, h / 2.0, k2));
            double[] k4 = evaluarSistema(t + h, sumaEscalada(Y, h, k3));

            for (int j = 0; j < Y.length; j++) {
                Y[j] = Y[j] + (h / 6.0) * (k1[j] + 2.0 * k2[j] + 2.0 * k3[j] + k4[j]);
            }

            t += h;
            qEx = qExacta(t);
            double error = Math.abs(qEx - Y[0]);
            System.out.printf("%d\t %.4f\t %.6f\t %.6f\t %.6f\t %.2e\n",
                    i + 1, t, Y[0], Y[1], qEx, error);
        }
        System.out.println();
    }
}