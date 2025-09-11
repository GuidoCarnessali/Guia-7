package punto2;

public abstract class Criatura {

    private String name;
    private int hPoints;
    private boolean suenio;
    private boolean hambre;

    public Criatura()
    {}

    public Criatura(String name, int hPoints, boolean suenio, boolean hambre) {
        this.name = name;
        this.hPoints = hPoints;
        this.suenio = suenio;
        this.hambre = hambre;
    }

    public boolean isSuenio() {
        return suenio;
    }

    public void setSuenio(boolean suenio) {
        this.suenio = suenio;
    }

    public boolean isHambre() {
        return hambre;
    }

    public void setHambre(boolean hambre) {
        this.hambre = hambre;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int gethPoints() {
        return hPoints;
    }

    public void sethPoints(int hPoints) {
        this.hPoints = hPoints;
    }

    public abstract void dormir();

    public abstract void comer();

    public abstract String emitirSonido();

    public String printCriatura(){
        return "Nombre: " + name + "\n" +
                "Vida: " + hPoints + "\n" +
                "Suenio: " + suenio +"\n" +
                "Hambre: " + hambre;
    }
}
