package punto2;

public class Murcielago extends Criatura implements Voladores{

    private boolean colgado;

    public Murcielago(boolean colgado) {
        this.colgado = colgado;
    }

    public Murcielago(String name, int hPoints, boolean suenio, boolean hambre, boolean colgado) {
        super(name, hPoints, suenio, hambre);
        this.colgado = colgado;
    }

    public boolean isColgado() {
        return colgado;
    }

    public void setColgado(boolean colgado) {
        this.colgado = colgado;
    }

    @Override
    public void dormir() {

        setSuenio(false);
        colgado=true;
    }

    @Override
    public void comer() {
        setHambre(false);
    }

    @Override
    public String emitirSonido() {
        return "kii kii";
    }

    @Override
    public String volar() {
        return "Estoy volandooooo";
    }

    @Override
    public String printCriatura() {
        return super.printCriatura() + "\n" +  "Colgado: " + colgado;
    }
}
