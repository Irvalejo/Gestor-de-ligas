package model;

/**
 * Representa una categoría dentro de una liga.
 * Las categorías se definen por rangos de edad y reglas de puntuación.
 */
public class Categoria {

    /** Identificador interno generado por la base de datos. */
    private int idCategoria;

    /** Código lógico de la categoría (ej. 01, 02). */
    private String codigoCategoria;

    /** Nombre descriptivo de la categoría (ej. "Sub-17", "Libre"). */
    private String nombre;

    /** Edad mínima permitida. */
    private int edadMin;

    /** Edad máxima permitida. */
    private int edadMax;

    /** Cantidad máxima de inscripciones especiales permitidas. */
    private int maxEspeciales;

    /** Puntos otorgados por victoria. */
    private int puntosVictoria;

    /** Puntos otorgados por empate. */
    private int puntosEmpate;

    /** Puntos otorgados por derrota. */
    private int puntosDerrota;

    /** ID de la liga a la que pertenece esta categoría. */
    private int idLiga;

    /** Constructor vacío requerido para operaciones DAO. */
    public Categoria() {}

    /** Constructor completo con ID (para objetos obtenidos desde BD). */
    public Categoria(int idCategoria, String codigoCategoria, String nombre,
                     int edadMin, int edadMax, int maxEspeciales,
                     int puntosVictoria, int puntosEmpate, int puntosDerrota,
                     int idLiga) {
        this.idCategoria = idCategoria;
        this.codigoCategoria = codigoCategoria;
        this.nombre = nombre;
        this.edadMin = edadMin;
        this.edadMax = edadMax;
        this.maxEspeciales = maxEspeciales;
        this.puntosVictoria = puntosVictoria;
        this.puntosEmpate = puntosEmpate;
        this.puntosDerrota = puntosDerrota;
        this.idLiga = idLiga;
    }

    /** Constructor para inserciones cuando el ID aún no existe. */
    public Categoria(String codigoCategoria, String nombre,
                     int edadMin, int edadMax, int maxEspeciales,
                     int puntosVictoria, int puntosEmpate, int puntosDerrota,
                     int idLiga) {
        this.codigoCategoria = codigoCategoria;
        this.nombre = nombre;
        this.edadMin = edadMin;
        this.edadMax = edadMax;
        this.maxEspeciales = maxEspeciales;
        this.puntosVictoria = puntosVictoria;
        this.puntosEmpate = puntosEmpate;
        this.puntosDerrota = puntosDerrota;
        this.idLiga = idLiga;
    }

    // Getters y setters

    public int getIdCategoria() {
        return idCategoria;
    }

    public void setIdCategoria(int idCategoria) {
        this.idCategoria = idCategoria;
    }

    public String getCodigoCategoria() {
        return codigoCategoria;
    }

    public void setCodigoCategoria(String codigoCategoria) {
        this.codigoCategoria = codigoCategoria;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getEdadMin() {
        return edadMin;
    }

    public void setEdadMin(int edadMin) {
        this.edadMin = edadMin;
    }

    public int getEdadMax() {
        return edadMax;
    }

    public void setEdadMax(int edadMax) {
        this.edadMax = edadMax;
    }

    public int getMaxEspeciales() {
        return maxEspeciales;
    }

    public void setMaxEspeciales(int maxEspeciales) {
        this.maxEspeciales = maxEspeciales;
    }

    public int getPuntosVictoria() {
        return puntosVictoria;
    }

    public void setPuntosVictoria(int puntosVictoria) {
        this.puntosVictoria = puntosVictoria;
    }

    public int getPuntosEmpate() {
        return puntosEmpate;
    }

    public void setPuntosEmpate(int puntosEmpate) {
        this.puntosEmpate = puntosEmpate;
    }

    public int getPuntosDerrota() {
        return puntosDerrota;
    }

    public void setPuntosDerrota(int puntosDerrota) {
        this.puntosDerrota = puntosDerrota;
    }

    public int getIdLiga() {
        return idLiga;
    }

    public void setIdLiga(int idLiga) {
        this.idLiga = idLiga;
    }

    @Override
    public String toString() {
        return "Categoria{" +
                "idCategoria=" + idCategoria +
                ", codigoCategoria='" + codigoCategoria + '\'' +
                ", nombre='" + nombre + '\'' +
                '}';
    }
}
