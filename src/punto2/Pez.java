package punto2;

public class Pez extends Criatura implements Nadadores{

    public Pez() {
    }

    public Pez(String name, int hPoints, boolean suenio, boolean hambre) {
        super(name, hPoints, suenio, hambre);
    }

    @Override
    public void comer() {
        setHambre(false);
    }

    @Override
    public void dormir() {
        setSuenio(false);
    }

    @Override
    public String emitirSonido() {
        return "GLU GLU GLU";
    }

    @Override
    public String nadar() {
        return "Estoy nadandoooo";
    }
}
