package punto1;

import java.util.Objects;

public class Bicicleta implements iTransporte {

    private String nroSerie;
    private TipoTransporte tipoTransporte;
    private int alturaAsiento;
    private boolean estado;

    public Bicicleta(String nroSerie, TipoTransporte tipoTransporte, int alturaAsiento, boolean estado) {
        this.nroSerie = nroSerie;
        this.tipoTransporte = tipoTransporte;
        this.alturaAsiento = alturaAsiento;
        this.estado = estado;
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

    public int getAlturaAsiento() {
        return alturaAsiento;
    }

    public void setAlturaAsiento(int alturaAsiento) {
        this.alturaAsiento = alturaAsiento;
    }

    public boolean isEstado() {
        return estado;
    }

    public void setEstado(boolean estado) {
        this.estado = estado;
    }

    public void ajustarAsiento (int nuevaAlturaAsiento)
    {
        setAlturaAsiento(nuevaAlturaAsiento);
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

    @Override
    public String arrancar() {
        estado = true;
        return "La bicicleta ha arrancado. \n";
    }

    @Override
    public String detener() {
        estado = false;
        return "La bicicleta se ha detenido. \n";
    }

    @Override
    public int obtenerCapacidad() {
        return 1;
    }
}
