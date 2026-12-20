public class Socio {

    public static final int EDAD_LIMITE_INFANTIL = 14;
    public static final int MAX_PRESTAMOS_INFANTIL = 2;
    public static final int MAX_PRESTAMOS_ADULTO = 5;
    private String nombre;
    private String apellidos;
    private String dni;
    private String telefono;
    private String email;
    private int edad;

    public Socio(String nombre, String apellidos, String dni, String telefono, String email, int edad) {
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.dni = dni;
        this.telefono = telefono;
        this.email = email;
        this.edad = edad;
    }

    public String getNombre() {
        return nombre;
    }

    public String getApellidos() {
        return apellidos;
    }

    public String getDni() {
        return dni;
    }

    public int getEdad() {
        return edad;
    }

    // Devuelve el número máximo de préstamos permitidos para el socio.
    public int maxPrestamos() {
        if (edad < EDAD_LIMITE_INFANTIL) {
            return MAX_PRESTAMOS_INFANTIL;
        } else {
            return MAX_PRESTAMOS_ADULTO;
        }
    }
}
