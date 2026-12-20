import java.util.ArrayList;
import java.util.List;

public class Biblioteca {

    private String nombre;
    private List<Libro> libros = new ArrayList<>();
    private List<Socio> socios = new ArrayList<>();
    private List<Prestamo> prestamos = new ArrayList<>();
    private List<Prestamo> historico = new ArrayList<>();

    public Biblioteca(String nombre) {
        this.nombre = nombre;
    }

    public void agregarLibro(Libro libro) {
        libros.add(libro);
    }

    public void agregarSocio(Socio socio) {
        socios.add(socio);
    }

    public Libro buscarPorTitulo(String titulo) {
        for (Libro libro : libros) {
            if (libro.getTitulo() == titulo) {
                return libro;
            }
        }
        return null;
    }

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
        double multa = 0;
        if (diasTranscurridos > 15) {
            multa = (diasTranscurridos - 15) * 0.25;
            if (multa > 5) {
                multa = 5;
            }
        }
        prestamos.remove(prestamoEncontrado);
        historico.add(prestamoEncontrado);
        libro.setPrestado(false);
        System.out.println("Devolucion: " + libro.getTitulo() + " (" + diasTranscurridos + " dias) multa: " + multa);
        return multa;
    }

    public boolean esNovedad(Libro libro) {
        return libro.getAnyo() >= 2025;
    }

    public void informe(int hoy) {
        String aux = "";
        System.out.println("==============================");
        System.out.println("INFORME " + nombre + " - dia " + hoy);
        System.out.println("==============================");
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
        System.out.println("--- Prestamos activos ---");
        double totalMultas = 0;
        for (Prestamo prestamo : prestamos) {

            int diasTranscurridos = hoy - prestamo.getDiaPrestamo();
            double multa = 0;
            if (diasTranscurridos > 15) {
                multa = (diasTranscurridos - 15) * 0.25;
                if (multa > 5) {
                    multa = 5;
                }
            }
            totalMultas = totalMultas + multa;
            System.out.println(prestamo.getLibro().getTitulo() + " | " + prestamo.getSocio().getNombre() + " " + prestamo.getSocio().getApellidos()
                    + " | " + diasTranscurridos + " dias | multa: " + multa);
        }
        System.out.println("Multas pendientes: " + totalMultas);
        System.out.println("--- Novedades disponibles ---");
        for (Libro libro : libros) {
            if (esNovedad(libro) && !libro.isPrestado()) {
                System.out.println(libro.getTitulo() + " (" + libro.getAutor() + ", " + libro.getAnyo() + ")");
            }
        }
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
        System.out.println("Devoluciones registradas: " + historico.size());
    }

    private void imprimirLibro(Libro libro) {
        System.out.println(libro.getTitulo() + " (" + libro.getAutor() + ")");
    }
}
