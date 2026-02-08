import java.util.Objects;

public class Cita {
    private int idCita;
    private String fechaCita;
    private String horaCita;

    public Cita(int idCita, String fechaCita, String horaCita) {
        this.idCita = idCita;
        this.fechaCita = fechaCita;
        this.horaCita = horaCita;
    }

    public int getIdCita() {
        return idCita;
    }

    public String getFechaCita() {
        return fechaCita;
    }

    public String getHoraCita() {
        return horaCita;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (o == null || getClass() != o.getClass())
            return false;
        Cita cita = (Cita) o;
        return Objects.equals(idCita, cita.idCita);
    }

    @Override
    public int hashCode() {
        return Objects.hash(idCita);
    }

    public String toString() {
        return "Cita{" +
                "idCita=" + idCita +
                ", fechaCita='" + fechaCita + '\'' +
                ", horaCita='" + horaCita + '\'' +
                '}';
    }
}
