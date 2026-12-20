public class Prestamo {

    public static final int DIAS_SIN_MULTA = 15;
    private static final double MULTA_POR_DIA = 0.5;
    public static final int MULTA_MAXIMA = 5;
    private Libro libro;
    private Socio socio;
    private int diaPrestamo;

    public Prestamo(Libro libro, Socio socio, int diaPrestamo) {
        this.libro = libro;
        this.socio = socio;
        this.diaPrestamo = diaPrestamo;
    }

    public Libro getLibro() {
        return libro;
    }

    public Socio getSocio() {
        return socio;
    }

    public int getDiaPrestamo() {
        return diaPrestamo;
    }

    // Calcula la multa según los días transcurridos desde el préstamo.
    public double calcularMulta(int hoy) {
        int diasTranscurridos = hoy - diaPrestamo;
        double 	multa = 0;
        if (diasTranscurridos > DIAS_SIN_MULTA) {
            multa = (diasTranscurridos - DIAS_SIN_MULTA) * MULTA_POR_DIA;
            if (multa > MULTA_MAXIMA) {
                multa = MULTA_MAXIMA;
            }
        }
        return 	multa;
    }
}
