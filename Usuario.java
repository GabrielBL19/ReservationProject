import java.util.Objects;

public class Usuario {
    private int idUsuario;
    private String usuario;
    private String contrasenia;

    public Usuario(int idUsuario, String nombreUsuario, String apellidoUsuario) {
        this.idUsuario = idUsuario;
        this.usuario = nombreUsuario;
        this.contrasenia = apellidoUsuario;
    }

    public int getIdUsuario() {
        return idUsuario;
    }

    public String getUsuario() {
        return usuario;
    }

    public String getPassword() {
        return contrasenia;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (o == null || getClass() != o.getClass())
            return false;
        Usuario usuario = (Usuario) o;
        return Objects.equals(idUsuario, usuario.idUsuario);
    }

    @Override
    public int hashCode() {
        return Objects.hash(idUsuario);
    }

    public String toString() {
        return "Usuario{" +
                "idUsuario=" + idUsuario +
                ", usuario='" + usuario + '\'' +
                ", contrasenia='" + contrasenia + '\'' +
                '}';
    }

}
