public class Publicacion {
    private int codigo;
    private String titulo;
    private String mensaje;

    public Publicacion(String mensaje, String titulo, int codigo) {
        this.mensaje = mensaje;
        this.titulo = titulo;
        this.codigo = codigo;
    }

    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getMensaje() {
        return mensaje;
    }

    public void setMensaje(String mensaje) {
        this.mensaje = mensaje;
    }

    @Override
    public String toString() {
        return "Publicación: " +
                "código: " + codigo +
                ", título: " + titulo +
                ", mensaje: " + mensaje + "\n";
    }

}
