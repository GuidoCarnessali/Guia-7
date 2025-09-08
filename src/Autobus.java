import java.util.Objects;

public class Autobus {

    private int linea;
    private int capacidad;
    private TipoTransporte tipoTransporte;

    public Autobus(int linea, int capacidad, TipoTransporte tipoTransporte) {
        this.linea = linea;
        this.capacidad = capacidad;
        this.tipoTransporte = tipoTransporte;
    }

    public Autobus() {
    }

    public int getLinea() {
        return linea;
    }

    public void setLinea(int linea) {
        this.linea = linea;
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
        Autobus autobus = (Autobus) o;
        return linea == autobus.linea && capacidad == autobus.capacidad && tipoTransporte == autobus.tipoTransporte;
    }

    @Override
    public int hashCode() {
        return Objects.hash(linea, capacidad, tipoTransporte);
    }
}
