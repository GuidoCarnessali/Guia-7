import java.util.Objects;

public class Tranvia {

    private String ruta;
    private int capacidad;
    private TipoTransporte tipoTransporte;

    public Tranvia(String ruta, int capacidad, TipoTransporte tipoTransporte) {
        this.ruta = ruta;
        this.capacidad = capacidad;
        this.tipoTransporte = tipoTransporte;
    }

    public Tranvia() {
    }

    public String getRuta() {
        return ruta;
    }

    public void setRuta(String ruta) {
        this.ruta = ruta;
    }

    public int getCapacidad() {
        return capacidad;
    }

    public void setCapacidad(int capacidad) {
        this.capacidad = capacidad;
    }

    public TipoTransporte getTipoTransporte() {
        return tipoTransporte;
    }

    public void setTipoTransporte(TipoTransporte tipoTransporte) {
        this.tipoTransporte = tipoTransporte;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Tranvia tranvia = (Tranvia) o;
        return capacidad == tranvia.capacidad && Objects.equals(ruta, tranvia.ruta) && tipoTransporte == tranvia.tipoTransporte;
    }

    @Override
    public int hashCode() {
        return Objects.hash(ruta, capacidad, tipoTransporte);
    }
}

