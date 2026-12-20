
/**
 * Agrupa los datos personales de un socio para facilitar su creación
 * sin utilizar un constructor con numerosos parámetros.
 *
 * @author Isabella Parker
 * @version 1.0
 */
public class DatosSocio {

    private String nombre;
    private String apellidos;
    private String dni;
    private String telefono;
    private String email;
    private int edad;

    /**
     * Crea un conjunto de datos personales para un socio.
     *
     * @param nombre nombre del socio.
     * @param apellidos apellidos del socio.
     * @param dni documento nacional de identidad.
     * @param telefono número de teléfono de contacto.
     * @param email dirección de correo electrónico.
     * @param edad edad del socio, expresada en años.
     */
    public DatosSocio(String nombre, String apellidos, String dni,
                      String telefono, String email, int edad) {
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.dni = dni;
        this.telefono = telefono;
        this.email = email;
        this.edad = edad;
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
     * Obtiene el DNI del socio.
     *
     * @return documento nacional de identidad.
     */
    public String getDni() {
        return dni;
    }

    /**
     * Obtiene el teléfono de contacto del socio.
     *
     * @return número de teléfono.
     */
    public String getTelefono() {
        return telefono;
    }

    /**
     * Obtiene la dirección de correo electrónico del socio.
     *
     * @return dirección de correo electrónico.
     */
    public String getEmail() {
        return email;
    }

    /**
     * Obtiene la edad del socio.
     *
     * @return edad expresada en años.
     */
    public int getEdad() {
        return edad;
    }
}
