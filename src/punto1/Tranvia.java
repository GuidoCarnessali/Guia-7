package punto1;

import java.util.Objects;

public class Tranvia implements iTransporte{

    private String ruta;
    private int capacidad;
    private TipoTransporte tipoTransporte;
    private int viaActual;
    private boolean estado;

    public Tranvia(String ruta, int capacidad, TipoTransporte tipoTransporte, int viaActual, boolean estado) {
        this.ruta = ruta;
        this.capacidad = capacidad;
        this.tipoTransporte = tipoTransporte;
        this.viaActual = viaActual;
        this.estado = estado;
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

    public int getViaActual() {
        return viaActual;
    }

    public void setViaActual(int viaActual) {
        this.viaActual = viaActual;
    }

    public boolean isEstado() {
        return estado;
    }

    public void setEstado(boolean estado) {
        this.estado = estado;
    }

    public void cambiarVia (int nuevaVia)
    {
        viaActual = nuevaVia;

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

    @Override
    public String arrancar() {
        estado = true;
        return "El tranvia ha arrancado. \n";
    }

    @Override
    public String detener() {
        estado = false;
        return "El tranvia se ha detenido. \n";
    }

    @Override
    public int obtenerCapacidad() {
        return capacidad;
    }
}

