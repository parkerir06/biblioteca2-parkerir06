
/**
 * Representa un libro de la biblioteca, almacenando sus datos principales
 * y su estado de préstamo.
 *
 * @author Isabella Parker
 * @version 1.0
 */
public class Libro {

    private String titulo;
    private String autor;
    private String isbn;
    private int anyo;
    private boolean prestado;

    /**
     * Crea un libro con sus datos y lo establece inicialmente como disponible.
     *
     * @param titulo título del libro.
     * @param autor nombre del autor.
     * @param isbn código ISBN del libro.
     * @param anyo año de publicación.
     */
    public Libro(String titulo, String autor, String isbn, int anyo) {
        this.titulo = titulo;
        this.autor = autor;
        this.isbn = isbn;
        this.anyo = anyo;
        this.prestado = false;
    }

    /**
     * Obtiene el título del libro.
     *
     * @return título del libro.
     */
    public String getTitulo() {
        return titulo;
    }

    /**
     * Obtiene el nombre del autor.
     *
     * @return autor del libro.
     */
    public String getAutor() {
        return autor;
    }

    /**
     * Obtiene el año de publicación.
     *
     * @return año de publicación.
     */
    public int getAnyo() {
        return anyo;
    }

    /**
     * Comprueba si el libro está actualmente prestado.
     *
     * @return true si está prestado; false si está disponible.
     */
    public boolean isPrestado() {
        return prestado;
    }

    /**
     * Actualiza el estado de préstamo del libro.
     *
     * @param prestado true si el libro pasa a estar prestado;
     *                 false si vuelve a estar disponible.
     */
    public void setPrestado(boolean prestado) {
        this.prestado = prestado;
    }

    /**
     * Comprueba si el año de publicación alcanza el límite establecido
     * para considerar un libro como novedad.
     *
     * @return true si el libro es una novedad; false en caso contrario.
     */
    public boolean esNovedad() {
        return getAnyo() >= Biblioteca.ANIO_NOVEDAD;
    }
}

