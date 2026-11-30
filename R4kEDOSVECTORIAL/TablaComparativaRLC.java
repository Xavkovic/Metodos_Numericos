import java.util.Locale;

public class TablaComparativaRLC {

    public static void configurarParametros(double r, double l, double c) {
        RK4CircuitoRLC.R = r;
        RK4CircuitoRLC.L = l;
        RK4CircuitoRLC.C = c;
    }

    public static double qExacta(double t) {
        double wd = Math.sqrt(0.96);
        return Math.exp(-0.2 * t) * (Math.cos(wd * t) + (0.2 / wd) * Math.sin(wd * t));
    }

    public static void generarTabla(double t0, double h, int nPuntos, double[] YInicial) {
        Locale.setDefault(Locale.US);

        double[] Y = YInicial.clone();
        double t = t0;

        System.out.printf("=== TABLA COMPARATIVA (h = %.2f, t in [%.2f, %.2f]) ===%n", h, t0, t0 + nPuntos * h);
        System.out.println("n\t t_n\t\t q_RK4\t\t i_RK4\t\t q_exacta\t Error Abs\t Error Rel (%)");
        System.out.println("------------------------------------------------------------------------------------------------");

        imprimirFila(0, t, Y[0], Y[1]);

        for (int i = 0; i < nPuntos; i++) {
            double[] k1 = RK4CircuitoRLC.evaluarSistema(t, Y);
            double[] k2 = RK4CircuitoRLC.evaluarSistema(t + h / 2.0, RK4CircuitoRLC.sumaEscalada(Y, h / 2.0, k1));
            double[] k3 = RK4CircuitoRLC.evaluarSistema(t + h / 2.0, RK4CircuitoRLC.sumaEscalada(Y, h / 2.0, k2));
            double[] k4 = RK4CircuitoRLC.evaluarSistema(t + h, RK4CircuitoRLC.sumaEscalada(Y, h, k3));

            for (int j = 0; j < Y.length; j++) {
                Y[j] = Y[j] + (h / 6.0) * (k1[j] + 2.0 * k2[j] + 2.0 * k3[j] + k4[j]);
            }

            t += h;
            imprimirFila(i + 1, t, Y[0], Y[1]);
        }

        System.out.println("------------------------------------------------------------------------------------------------");
    }

    private static void imprimirFila(int n, double t, double qRk4, double iRk4) {
        double qEx = qExacta(t);
        double errAbs = Math.abs(qEx - qRk4);
        double errRelPct = (Math.abs(qEx) > 1e-12) ? (errAbs / Math.abs(qEx)) * 100.0 : 0.0;

        System.out.printf("%d\t %.4f\t %.6f\t %.6f\t %.6f\t %.2e\t %.6f%%%n",
                n, t, qRk4, iRk4, qEx, errAbs, errRelPct);
    }
}