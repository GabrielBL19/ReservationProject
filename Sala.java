import java.util.Objects;

public class Sala {
    private int idSala;
    private String nombreSala;

    public Sala(int idSala, String nombreSala) {
        this.idSala = idSala;
        this.nombreSala = nombreSala;
    }

    public int getIdSala() {
        return idSala;
    }

    public void setIdSala(int idSala) {
        this.idSala = idSala;
    }

    public String getNombreSala() {
        return nombreSala;
    }

    public void setNombreSala(String nombreSala) {
        this.nombreSala = nombreSala;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (o == null || getClass() != o.getClass())
            return false;
        Sala that = (Sala) o;
        return Objects.equals(idSala, that.idSala);
    }

    @Override
    public int hashCode() {
        return Objects.hash(idSala);
    }

    public String toString() {
        return "Sala{" +
                "idSala=" + idSala +
                ", nombreSala='" + nombreSala + '\'' +
                '}';
    }
}
