
import java.util.ArrayList;
import java.util.List;

/**
 * Gestiona una biblioteca, sus libros, sus socios y los préstamos realizados.
 * Permite registrar libros y socios, realizar préstamos y devoluciones,
 * buscar libros y generar informes sobre el estado de la biblioteca.
 *
 * @author Isabella Parker
 * @version 1.0
 */
public class Biblioteca {

    /**
     * Año mínimo de publicación para considerar un libro como novedad.
     */
    public static final int ANIO_NOVEDAD = 2025;

    private String nombre;
    private List<Libro> libros = new ArrayList<>();
    private List<Socio> socios = new ArrayList<>();
    private List<Prestamo> prestamos = new ArrayList<>();
    private List<Prestamo> historico = new ArrayList<>();

    /**
     * Crea una biblioteca con el nombre indicado.
     *
     * @param nombre nombre de la biblioteca.
     */
    public Biblioteca(String nombre) {
        this.nombre = nombre;
    }

    /**
     * Añade un libro a la colección de la biblioteca.
     *
     * @param libro libro que se desea registrar.
     */
    public void agregarLibro(Libro libro) {
        libros.add(libro);
    }

    /**
     * Registra un nuevo socio en la biblioteca.
     *
     * @param socio socio que se desea registrar.
     */
    public void agregarSocio(Socio socio) {
        socios.add(socio);
    }

    /**
     * Busca un libro por su título mediante una comparación de texto.
     *
     * @param titulo título exacto del libro que se desea encontrar.
     * @return libro encontrado o null si no existe ningún libro
     *         con ese título.
     */
    public Libro buscarPorTitulo(String titulo) {
        for (Libro libro : libros) {
            if (libro.getTitulo().equals(titulo)) {
                return libro;
            }
        }
        return null;
    }

    /**
     * Realiza un préstamo si el libro está disponible y el socio
     * no ha alcanzado su límite de préstamos simultáneos.
     *
     * @param libro libro que se desea prestar.
     * @param socio socio que solicita el préstamo.
     * @param diaPrestamo día en que se realiza el préstamo,
     *                    expresado como número entero.
     * @return true si el préstamo se realiza correctamente;
     *         false si el libro ya está prestado o el socio
     *         ha alcanzado su límite de préstamos.
     */
    public boolean prestar(Libro libro, Socio socio, int diaPrestamo) {
        int numeroPrestamos = 0;
        for (Prestamo prestamo : prestamos) {
            if (prestamo.getSocio().getDni().equals(socio.getDni())) {
                numeroPrestamos++;
            }
        }
        if (libro.isPrestado() == true) {
            System.out.println("ERROR: " + libro.getTitulo() + " ya esta prestado");
            return false;
        }
        if (!(numeroPrestamos < socio.maxPrestamos())) {
            System.out.println("ERROR: " + socio.getNombre() + " ha llegado al maximo de prestamos");
            return false;
        }
        libro.setPrestado(true);
        prestamos.add(new Prestamo(libro, socio, diaPrestamo));
        System.out.println("Prestamo: " + libro.getTitulo() + " -> " + socio.getNombre() + " " + socio.getApellidos());
        return true;
    }

    /**
     * Registra la devolución de un libro, calcula la multa correspondiente
     * y mueve el préstamo al histórico de devoluciones.
     *
     * @param libro libro que se devuelve.
     * @param hoy día actual, expresado en la misma escala que el día
     *            del préstamo.
     * @return importe de la multa en euros; devuelve 0 si no existe
     *         un préstamo activo para ese libro.
     */
    public double devolver(Libro libro, int hoy) {
        Prestamo prestamoEncontrado = null;
        for (Prestamo prestamo : prestamos) {
            if (prestamo.getLibro() == libro) {
                prestamoEncontrado = prestamo;
            }
        }
        if (prestamoEncontrado == null) {
            System.out.println("ERROR: " + libro.getTitulo() + " no esta prestado");
            return 0;
        }

        int diasTranscurridos = hoy - prestamoEncontrado.getDiaPrestamo();
        double multa = prestamoEncontrado.calcularMulta(hoy);
        prestamos.remove(prestamoEncontrado);
        historico.add(prestamoEncontrado);
        libro.setPrestado(false);
        System.out.println("Devolucion: " + libro.getTitulo() + " (" + diasTranscurridos + " dias) multa: " + multa);
        return multa;
    }

    /**
     * Muestra un informe general con el estado de los libros,
     * los préstamos activos, las novedades disponibles, los socios
     * registrados y las devoluciones realizadas.
     *
     * @param hoy día actual, expresado en la misma escala que los días
     *            de préstamo, para calcular las multas pendientes.
     */
    public void informe(int hoy) {
        imprimirCabeceraInforme(hoy);
        imprimirEstadoLibros();
        System.out.println("--- Prestamos activos ---");
        imprimirPrestamosActivos(hoy);
        imprimirNovedades();
        imprimirResumenSocios();
        imprimirDevoluciones();
    }

    private void imprimirDevoluciones() {
        System.out.println("Devoluciones registradas: " + historico.size());
    }

    private void imprimirResumenSocios() {
        System.out.println("--- Socios ---");
        int sociosInfantiles = 0;
        int sociosAdultos = 0;
        for (Socio socio : socios) {
            if (socio.getEdad() < 14) {
                sociosInfantiles++;
            } else {
                sociosAdultos++;
            }
        }
        System.out.println("Infantiles: " + sociosInfantiles + " | Adultos: " + sociosAdultos);
    }

    private void imprimirNovedades() {
        System.out.println("--- Novedades disponibles ---");
        for (Libro libro : libros) {
            if (libro.esNovedad() && !libro.isPrestado()) {
                System.out.println(libro.getTitulo() + " (" + libro.getAutor() + ", " + libro.getAnyo() + ")");
            }
        }
    }

    private void imprimirPrestamosActivos(int hoy) {
        double totalMultas = 0;
        for (Prestamo prestamo : prestamos) {

            int diasTranscurridos = hoy - prestamo.getDiaPrestamo();
            double multa = prestamo.calcularMulta(hoy);
            totalMultas = totalMultas + multa;
            System.out.println(prestamo.getLibro().getTitulo() + " | " + prestamo.getSocio().getNombre() + " " + prestamo.getSocio().getApellidos()
                    + " | " + diasTranscurridos + " dias | multa: " + multa);
        }
        System.out.println("Multas pendientes: " + totalMultas);
    }

    private void imprimirEstadoLibros() {
        int librosDisponibles = 0;
        int librosPrestados = 0;
        for (Libro libro : libros) {
            if (libro.isPrestado()) {
                librosPrestados++;
            } else {
                librosDisponibles++;
            }
        }
        System.out.println("Libros: " + libros.size() + " (disponibles: " + librosDisponibles + ", prestados: " + librosPrestados + ")");
    }

    private void imprimirCabeceraInforme(int hoy) {
        System.out.println("==============================");
        System.out.println("INFORME " + nombre + " - dia " + hoy);
        System.out.println("==============================");
    }
}
