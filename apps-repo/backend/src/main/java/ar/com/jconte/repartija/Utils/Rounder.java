package ar.com.jconte.repartija.utils;

public class Rounder {
    public static final double RESIDUAL_THRESHOLD = 0.00001;

    public static double discardResidual(double total) {
        if (total < RESIDUAL_THRESHOLD && total > -RESIDUAL_THRESHOLD)
            total = 0.0;
        return total;
    }
}
