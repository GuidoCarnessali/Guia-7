import java.util.Objects;

public class Bicicleta {

    private String nroSerie;
    private TipoTransporte tipoTransporte;

    public Bicicleta(String nroSerie, TipoTransporte tipoTransporte) {
        this.nroSerie = nroSerie;
        this.tipoTransporte = tipoTransporte;
    }

    public Bicicleta() {
    }

    public String getNroSerie() {
        return nroSerie;
    }

    public void setNroSerie(String nroSerie) {
        this.nroSerie = nroSerie;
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
        Bicicleta bicicleta = (Bicicleta) o;
        return Objects.equals(nroSerie, bicicleta.nroSerie) && tipoTransporte == bicicleta.tipoTransporte;
    }

    @Override
    public int hashCode() {
        return Objects.hash(nroSerie, tipoTransporte);
    }
}
