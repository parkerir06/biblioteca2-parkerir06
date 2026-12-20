
/**
 * Representa un préstamo de un libro a un socio de la biblioteca.
 * Almacena el libro, el socio y el día en que se realizó el préstamo.
 *
 * @author Isabella
 * @version 1.0
 */
public class Prestamo {

    /**
     * Número de días desde el préstamo durante los cuales no se aplica multa.
     */
    public static final int DIAS_SIN_MULTA = 15;

    /**
     * Importe de la multa por cada día de retraso, expresado en euros.
     */
    public static final double MULTA_POR_DIA = 0.25;

    /**
     * Importe máximo de la multa por un préstamo, expresado en euros.
     */
    public static final int MULTA_MAXIMA = 5;

    private Libro libro;
    private Socio socio;
    private int diaPrestamo;

    /**
     * Crea un préstamo asociando un libro con un socio y registrando
     * el día en que se realiza.
     *
     * @param libro libro que se presta.
     * @param socio socio que recibe el libro.
     * @param diaPrestamo día en que se realiza el préstamo, expresado
     *                    como número de día del ejercicio.
     */
    public Prestamo(Libro libro, Socio socio, int diaPrestamo) {
        this.libro = libro;
        this.socio = socio;
        this.diaPrestamo = diaPrestamo;
    }

    /**
     * Obtiene el libro asociado al préstamo.
     *
     * @return libro prestado.
     */
    public Libro getLibro() {
        return libro;
    }

    /**
     * Obtiene el socio que realizó el préstamo.
     *
     * @return socio asociado al préstamo.
     */
    public Socio getSocio() {
        return socio;
    }

    /**
     * Obtiene el día en que se realizó el préstamo.
     *
     * @return día del préstamo, expresado como número entero.
     */
    public int getDiaPrestamo() {
        return diaPrestamo;
    }

    /**
     * Calcula la multa acumulada según los días transcurridos desde
     * el préstamo. No se aplica multa durante los primeros 15 días.
     * Después se cobra 0,25 euros por día, hasta un máximo de 5 euros.
     *
     * @param hoy día actual, expresado en la misma escala que el día
     *            del préstamo.
     * @return importe de la multa en euros. Devuelve 0 si no se supera
     *         el plazo sin multa.
     */
    public double calcularMulta(int hoy) {
        int diasTranscurridos = hoy - diaPrestamo;
        double multa = 0;

        if (diasTranscurridos > DIAS_SIN_MULTA) {
            multa = (diasTranscurridos - DIAS_SIN_MULTA) * MULTA_POR_DIA;

            if (multa > MULTA_MAXIMA) {
                multa = MULTA_MAXIMA;
            }
        }

        return multa;
    }
}
