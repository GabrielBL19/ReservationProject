import java.util.Objects;

public class Paciente {
    private int idPaciente;
    private String nombrePaciente;
    private String apellidoPaciente;
    private String dniPaciente;
    private String fechaNacimientoPaciente;
    private String direccionPaciente;
    private String telefonoPaciente;
    private boolean sexoPaciente;
    private String emailPaciente;

    public Paciente(int idPaciente, String nombrePaciente, String apellidoPaciente, String dniPaciente,
            String fechaNacimientoPaciente, String direccionPaciente, String telefonoPaciente, boolean sexoPaciente,
            String emailPaciente) {
        this.idPaciente = idPaciente;
        this.nombrePaciente = nombrePaciente;
        this.apellidoPaciente = apellidoPaciente;
        this.dniPaciente = dniPaciente;
        this.fechaNacimientoPaciente = fechaNacimientoPaciente;
        this.direccionPaciente = direccionPaciente;
        this.telefonoPaciente = telefonoPaciente;
        this.sexoPaciente = sexoPaciente;
        this.emailPaciente = emailPaciente;
    }

    public int getIdPaciente() {
        return idPaciente;
    }

    public String getNombrePaciente() {
        return nombrePaciente;
    }

    public String getApellidoPaciente() {
        return apellidoPaciente;
    }

    public String getDniPaciente() {
        return dniPaciente;
    }

    public String getFechaNacimientoPaciente() {
        return fechaNacimientoPaciente;
    }

    public String getDireccionPaciente() {
        return direccionPaciente;
    }

    public String getTelefonoPaciente() {
        return telefonoPaciente;
    }

    public boolean isSexoPaciente() {
        return sexoPaciente;
    }

    public String getEmailPaciente() {
        return emailPaciente;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (o == null || getClass() != o.getClass())
            return false;
        Paciente paciente = (Paciente) o;
        return Objects.equals(idPaciente, paciente.idPaciente);
    }

    public String toString() {
        return "Paciente{" +
                "idPaciente=" + idPaciente +
                ", nombrePaciente='" + nombrePaciente + '\'' +
                ", apellidoPaciente='" + apellidoPaciente + '\'' +
                ", dniPaciente='" + dniPaciente + '\'' +
                ", fechaNacimientoPaciente='" + fechaNacimientoPaciente + '\'' +
                ", direccionPaciente='" + direccionPaciente + '\'' +
                ", telefonoPaciente='" + telefonoPaciente + '\'' +
                ", sexoPaciente=" + sexoPaciente +
                ", emailPaciente='" + emailPaciente + '\'' +
                '}';
    }

}
