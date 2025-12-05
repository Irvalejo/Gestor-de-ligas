package model;

/**
 * Representa una liga registrada en el sistema.
 * Cada liga puede contener categorías, equipos, árbitros y torneos.
 */
public class Liga {

    /** Identificador interno generado por la base de datos. */
    private int idLiga;

    /** Código lógico asignado a la liga (ej. 101, 102). */
    private int codigoLiga;

    /** Nombre oficial de la liga. */
    private String nombre;

    /** Descripción general de la liga. */
    private String descripcion;

    /** Ruta al archivo que contiene el logo de la liga. */
    private String logoPath;

    /** Fecha de creación registrada en formato YYYY-MM-DD. */
    private String fechaCreacion;

    /** Estado actual: ACTIVA o INACTIVA. */
    private String estado;

    /** Constructor vacío requerido para DAOs y frameworks. */
    public Liga() {}

    /** Constructor completo con ID (para objetos cargados desde BD). */
    public Liga(int idLiga, int codigoLiga, String nombre, String descripcion,
                String logoPath, String fechaCreacion, String estado) {
        this.idLiga = idLiga;
        this.codigoLiga = codigoLiga;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.logoPath = logoPath;
        this.fechaCreacion = fechaCreacion;
        this.estado = estado;
    }

    /** Constructor utilizado para inserciones (sin ID). */
    public Liga(int codigoLiga, String nombre, String descripcion,
                String logoPath, String fechaCreacion, String estado) {
        this.codigoLiga = codigoLiga;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.logoPath = logoPath;
        this.fechaCreacion = fechaCreacion;
        this.estado = estado;
    }

    // Getters y setters

    public int getIdLiga() {
        return idLiga;
    }

    public void setIdLiga(int idLiga) {
        this.idLiga = idLiga;
    }

    public int getCodigoLiga() {
        return codigoLiga;
    }

    public void setCodigoLiga(int codigoLiga) {
        this.codigoLiga = codigoLiga;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getLogoPath() {
        return logoPath;
    }

    public void setLogoPath(String logoPath) {
        this.logoPath = logoPath;
    }

    public String getFechaCreacion() {
        return fechaCreacion;
    }

    public void setFechaCreacion(String fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    @Override
    public String toString() {
        // Antes: devolvía todo el objeto
        // return "Liga{idLiga=" + idLiga + ", codigoLiga=" + codigoLiga + ... }

        // Ahora: solo el nombre tal cual
        return nombre;
    }

}
