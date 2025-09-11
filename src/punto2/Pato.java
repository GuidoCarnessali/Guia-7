package punto2;

public class Pato extends Criatura implements Nadadores{

    public Pato() {
    }

    public Pato(String name, int hPoints, boolean suenio, boolean hambre) {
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
    public String nadar() {
        return "Estoy nadandoooo";
    }


    @Override
    public String emitirSonido() {
        return "CUACK CUACK ";
    }
}
