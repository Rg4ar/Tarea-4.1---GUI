
public class ProcesarDatos {

    // ── Atributos privados (encapsulamiento) ──────────────────────────────────
    private String matricula;
    private String nombres;
    private String apellidos;
    private String cuatrimestre;

    // ── Constructor vacío 
    /**
     * Constructor por defecto.
     * Inicializa todos los atributos como cadenas vacías.
     */
    public ProcesarDatos() {
        this.matricula     = "";
        this.nombres       = "";
        this.apellidos     = "";
        this.cuatrimestre  = "";
    }

    //  Método capturarDatos 
    /**
     * Recibe los datos ingresados desde la GUI y los almacena en los atributos.
     */
    public void capturarDatos(String matricula, String nombres,
                              String apellidos, String cuatrimestre) {
        this.matricula    = matricula.trim();
        this.nombres      = nombres.trim();
        this.apellidos    = apellidos.trim();
        this.cuatrimestre = cuatrimestre.trim();
    }

    //  Método presentarDatos 
    /**
     * Construye y devuelve una cadena legible con los datos del participante.
     * La GUI se encarga de mostrarlo en un JOptionPane o formulario secundario.
     */
    public String presentarDatos() {
        return "╔══════════════════════════════════╗\n"
             + "       DATOS DEL PARTICIPANTE      \n"
             + "╚══════════════════════════════════╝\n\n"
             + "  Matrícula    : " + matricula    + "\n"
             + "  Nombres      : " + nombres      + "\n"
             + "  Apellidos    : " + apellidos    + "\n"
             + "  Cuatrimestre : " + cuatrimestre + "\n";
    }

    // Validación auxiliar 
    /*
     * Verifica que ningún campo esté vacío antes de presentar los datos.
     
     */
    public boolean datosCompletos() {
        return !matricula.isEmpty()
            && !nombres.isEmpty()
            && !apellidos.isEmpty()
            && !cuatrimestre.isEmpty();
    }

    //  Getters (opcionales, por si se necesitan en formulario secundario) 
    public String getMatricula()    { return matricula;    }
    public String getNombres()      { return nombres;      }
    public String getApellidos()    { return apellidos;    }
    public String getCuatrimestre() { return cuatrimestre; }
}