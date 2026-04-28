/**
 * Klasse zur Berechnung von Fläche und Durchmesser eines Kreises.
 *
 * Formeln:
 *   Fläche    A = π * r²
 *   Durchmesser d = 2 * r
 *   Umfang    U = 2 * π * r
 */
public class Kreis {

    private double radius;

    /**
     * Erstellt einen Kreis mit dem angegebenen Radius.
     *
     * @param radius Radius des Kreises (muss > 0 sein)
     */
    public Kreis(double radius) {
        if (radius <= 0) {
            throw new IllegalArgumentException("Der Radius muss größer als 0 sein.");
        }
        this.radius = radius;
    }

    /**
     * Gibt den Radius des Kreises zurück.
     *
     * @return Radius
     */
    public double getRadius() {
        return radius;
    }

    /**
     * Berechnet den Durchmesser des Kreises.
     *
     * @return Durchmesser (d = 2 * r)
     */
    public double getDurchmesser() {
        return 2 * radius;
    }

    /**
     * Berechnet die Fläche des Kreises.
     *
     * @return Fläche (A = π * r²)
     */
    public double getFlaeche() {
        return Math.PI * radius * radius;
    }

    /**
     * Berechnet den Umfang des Kreises.
     *
     * @return Umfang (U = 2 * π * r)
     */
    public double getUmfang() {
        return 2 * Math.PI * radius;
    }

    @Override
    public String toString() {
        return String.format(
            "Kreis [Radius=%.2f, Durchmesser=%.2f, Fläche=%.2f, Umfang=%.2f]",
            radius, getDurchmesser(), getFlaeche(), getUmfang()
        );
    }

    public static void main(String[] args) {
        double[] radien = {1.0, 5.0, 10.0};

        System.out.println("=== Kreisberechnungen ===");
        System.out.printf("%-10s %-15s %-15s %-15s%n",
            "Radius", "Durchmesser", "Fläche", "Umfang");
        System.out.println("-".repeat(55));

        for (double r : radien) {
            Kreis k = new Kreis(r);
            System.out.printf("%-10.2f %-15.4f %-15.4f %-15.4f%n",
                k.getRadius(), k.getDurchmesser(), k.getFlaeche(), k.getUmfang());
        }
    }
}
