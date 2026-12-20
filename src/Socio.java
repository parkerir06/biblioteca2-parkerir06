
/**
 * Representa a un socio de la biblioteca, almacenando sus datos personales
 * y determinando el número máximo de préstamos que puede realizar.
 *
 * @author Isabella Parker
 * @version 1.0
 */
public class Socio {

    /**
     * Edad a partir de la cual un socio deja de tener la categoría infantil.
     */
    public static final int EDAD_LIMITE_INFANTIL = 14;

    /**
     * Número máximo de préstamos permitidos a socios menores de 14 años.
     */
    public static final int MAX_PRESTAMOS_INFANTIL = 2;

    /**
     * Número máximo de préstamos permitidos a socios de 14 años o más.
     */
    public static final int MAX_PRESTAMOS_ADULTO = 5;

    private String nombre;
    private String apellidos;
    private String dni;
    private String telefono;
    private String email;
    private int edad;

    /**
     * Crea un socio utilizando los datos personales proporcionados.
     *
     * @param datosSocio objeto que contiene el nombre, apellidos, DNI,
     *                   teléfono, correo electrónico y edad del socio.
     */
    public Socio(DatosSocio datosSocio) {
        this.nombre = datosSocio.getNombre();
        this.apellidos = datosSocio.getApellidos();
        this.dni = datosSocio.getDni();
        this.telefono = datosSocio.getTelefono();
        this.email = datosSocio.getEmail();
        this.edad = datosSocio.getEdad();
    }

    /**
     * Obtiene el nombre del socio.
     *
     * @return nombre del socio.
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Obtiene los apellidos del socio.
     *
     * @return apellidos del socio.
     */
    public String getApellidos() {
        return apellidos;
    }

    /**
     * Obtiene el documento nacional de identidad del socio.
     *
     * @return DNI del socio.
     */
    public String getDni() {
        return dni;
    }

    /**
     * Obtiene la edad del socio en años.
     *
     * @return edad del socio.
     */
    public int getEdad() {
        return edad;
    }

    /**
     * Determina el número máximo de préstamos permitidos según la edad.
     * Los menores de 14 años pueden tener hasta 2 préstamos simultáneos;
     * los socios de 14 años o más pueden tener hasta 5.
     *
     * @return límite máximo de préstamos simultáneos del socio.
     */
    public int maxPrestamos() {
        if (edad < EDAD_LIMITE_INFANTIL) {
            return MAX_PRESTAMOS_INFANTIL;
        } else {
            return MAX_PRESTAMOS_ADULTO;
        }
    }
}
