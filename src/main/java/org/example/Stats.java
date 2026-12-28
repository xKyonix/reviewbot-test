package org.example;

/// Calculs sur des tableaux d'entiers.
public final class Stats {

    private Stats() {
        super();
    }

    /// Cherche la plus grande valeur.
    ///
    /// @param values les valeurs, au moins une
    /// @return la plus grande
    public static int max(int[] values) {
        var max = values[0];
        for (var i = 1; i < values.length; i++) {
            max = Math.max(max, values[i]);
        }
        return max;
    }

    /// Calcule la moyenne.
    ///
    /// @param values les valeurs, au moins une
    /// @return leur moyenne
    public static double average(int[] values) {
        var sum = 0;
        for (var value : values) {
            sum += value;
        }
        return (double) sum / values.length;
    }
}
