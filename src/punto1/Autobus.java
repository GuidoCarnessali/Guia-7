package punto1;

import java.util.Objects;

public class Autobus implements iTransporte{

    private int linea;
    private int capacidad;
    private TipoTransporte tipoTransporte;
    private String proximaParada;
    private boolean estado;

    public Autobus(int linea, int capacidad, TipoTransporte tipoTransporte, String proximaParada, boolean estado) {
        this.linea = linea;
        this.capacidad = capacidad;
        this.tipoTransporte = tipoTransporte;
        this.proximaParada = proximaParada;
        this.estado = estado;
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

    public String getProximaParada() {
        return proximaParada;
    }

    public void setProximaParada(String proximaParada) {
        this.proximaParada = proximaParada;
    }

    public boolean isEstado() {
        return estado;
    }

    public void setEstado(boolean estado) {
        this.estado = estado;
    }

    public String anunciarParada ()
    {
        return "La proxima parada del autobus es: " + proximaParada;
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

    @Override
    public String arrancar() {
        estado = true;
        return "El autobus ha arrancado. \n";
    }

    @Override
    public String detener() {
        estado= false;
        return "El autobus se ha detenido. \n";
    }

    @Override
    public int obtenerCapacidad() {
        return capacidad;
    }
}
