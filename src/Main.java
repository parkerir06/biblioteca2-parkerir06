
import java.util.List;

/**
 * Punto de entrada del programa de gestión de la biblioteca.
 * Registra los libros y socios, realiza operaciones de préstamo y devolución
 * y muestra el informe final de la biblioteca.
 *
 * @author Isabella Parker
 * @version 1.0
 */
public class Main {

    /**
     * Ejecuta el programa creando la biblioteca, registrando sus libros
     * y socios, realizando las operaciones de ejemplo y mostrando el informe.
     *
     * @param args argumentos recibidos desde la línea de comandos;
     *             no se utilizan en este programa.
     */
    public static void main(String[] args) {
        Biblioteca b = new Biblioteca("Biblioteca Municipal de Xabia");
        List<Libro> libros = registrarLibros(b);

        Libro l1 = libros.get(0);
        Libro l2 = libros.get(1);
        Libro l3 = libros.get(2);
        Libro l4 = libros.get(3);
        Libro l5 = libros.get(4);
        Libro l6 = libros.get(5);

        List<Socio> socios = registrarSocios(b);

        Socio s1 = socios.get(0);
        Socio s2 = socios.get(1);
        Socio s3 = socios.get(2);

        realizarPrestamos(b, libros, socios);

        buscarYPrestarLibro(b, s3);

        b.informe(50);
    }

    private static List<Libro> registrarLibros(Biblioteca b) {
        Libro l1 = new Libro("El Quijote", "Miguel de Cervantes", "978-84-376-0494-7", 1605);
        Libro l2 = new Libro("La sombra del viento", "Carlos Ruiz Zafon", "978-84-08-04364-5", 2001);
        Libro l3 = new Libro("Manolito Gafotas", "Elvira Lindo", "978-84-204-4808-1", 1994);
        Libro l4 = new Libro("El dragon de Xabia", "Marta Sendra", "978-84-123-4567-0", 2025);
        Libro l5 = new Libro("Codigo limpio", "Robert C. Martin", "978-84-415-3210-6", 2012);
        Libro l6 = new Libro("Mares de la Marina Alta", "Pere Llorca", "978-84-999-0001-2", 2026);

        b.agregarLibro(l1);
        b.agregarLibro(l2);
        b.agregarLibro(l3);
        b.agregarLibro(l4);
        b.agregarLibro(l5);
        b.agregarLibro(l6);

        return List.of(l1, l2, l3, l4, l5, l6);
    }

    private static List<Socio> registrarSocios(Biblioteca b) {
        Socio s1 = new Socio(new DatosSocio("Ana", "Garcia Pons", "11111111A", "600111222", "ana@correo.es", 34));
        Socio s2 = new Socio(new DatosSocio("Leo", "Marti Ferrer", "22222222B", "600333444", "leo@correo.es", 11));
        Socio s3 = new Socio(new DatosSocio("Nuria", "Bolufer Vives", "33333333C", "600555666", "nuria@correo.es", 52));

        b.agregarSocio(s1);
        b.agregarSocio(s2);
        b.agregarSocio(s3);

        return List.of(s1, s2, s3);
    }

    private static void realizarPrestamos(Biblioteca b, List<Libro> libros, List<Socio> socios) {
        double total = 0;
        b.prestar(libros.get(0), socios.get(0), 1);
        b.prestar(libros.get(2), socios.get(1), 5);
        b.prestar(libros.get(0), socios.get(2), 9);
        total += b.devolver(libros.get(0), 20);
        b.prestar(libros.get(4), socios.get(0), 22);
        b.prestar(libros.get(3), socios.get(1), 24);
        b.prestar(libros.get(5), socios.get(1), 25);
        total += b.devolver(libros.get(2), 40);
        total += b.devolver(libros.get(1), 41);
        System.out.println("Recaudado en multas: " + total);
    }

    private static void buscarYPrestarLibro(Biblioteca b, Socio socio) {
        Libro buscado = b.buscarPorTitulo("La sombra del viento");

        if (buscado != null) {
            System.out.println("Encontrado: " + buscado.getTitulo() + " de " + buscado.getAutor());
            b.prestar(buscado, socio, 42);
        }
    }
}
