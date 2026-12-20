public class Prestamo {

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
        if (diasTranscurridos > 15) {
            multa = (diasTranscurridos - 15) * 0.25;
            if (multa > 5) {
                multa = 5;
            }
        }
        return 	multa;
    }
}
