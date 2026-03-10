package salesianos.net.model;

public class proyectil extends actor {

    private double radio;
    protected int dañoBase;
    protected int modificadorDeDaño;
    private float velocidad;

    public proyectil(String nombreDelActor, double[] coordenadas, double radio, int dañoBase, int modificadorDeDaño,
            float velocidad) {
        super(nombreDelActor, coordenadas);
        this.radio = radio;
        this.dañoBase = dañoBase;
        this.modificadorDeDaño = modificadorDeDaño;
        this.velocidad = velocidad;
    }

    public double getRadio() {
        return radio;
    }

    public void setRadio(double radio) {
        this.radio = radio;
    }

    protected int getDañoBase() {
        return dañoBase;
    }

    protected void setDañoBase(int dañoBase) {
        this.dañoBase = dañoBase;
    }

    protected int getModificadorDeDaño() {
        return modificadorDeDaño;
    }

    protected void setModificadorDeDaño(int modificadorDeDaño) {
        this.modificadorDeDaño = modificadorDeDaño;
    }

    public float getVelocidad() {
        return velocidad;
    }

    public void setVelocidad(float velocidad) {
        this.velocidad = velocidad;
    }

    public int dañoTotal() {
        return dañoBase + modificadorDeDaño;
    }

    @Override
    public void saludar() {
        System.out.println("¡Hola! Soy el proyectil " + getNombreDelActor() +
                ", estoy en " + escribirCoordenadasXY() +
                ", me muevo a " + velocidad + " m/s y tengo " + radio +
                " metros de radio. Hago " + dañoBase +
                " puntos de daño con un modificador de " + modificadorDeDaño + ".");
    }
}