import java.util.Objects;

public class Doctor {
    private int idDoctor;
    private String nombreDoctor;
    private String apellidoDoctor;
    private String dniDoctor;

    public Doctor(int idDoctor, String nombreDoctor, String apellidoDoctor, String dniDoctor) {
        this.idDoctor = idDoctor;
        this.nombreDoctor = nombreDoctor;
        this.apellidoDoctor = apellidoDoctor;
        this.dniDoctor = dniDoctor;
    }

    public int getIdDoctor() {
        return idDoctor;
    }

    public String getNombreDoctor() {
        return nombreDoctor;
    }

    public String getApellidoDoctor() {
        return apellidoDoctor;
    }

    public String getDniDoctor() {
        return dniDoctor;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (o == null || getClass() != o.getClass())
            return false;
        Doctor doctor = (Doctor) o;
        return Objects.equals(idDoctor, doctor.idDoctor);
    }

    @Override
    public int hashCode() {
        return Objects.hash(idDoctor);
    }

    public String toString() {
        return "Doctor{" +
                "idDoctor=" + idDoctor +
                ", nombreDoctor='" + nombreDoctor + '\'' +
                ", apellidoDoctor='" + apellidoDoctor + '\'' +
                ", dniDoctor='" + dniDoctor + '\'' +
                '}';
    }

}
