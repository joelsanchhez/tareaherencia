package salesianos.net.model;

public class misil extends proyectil {

    private int rangoMisil;

    public misil(String nombreDelActor, double[] coordenadas, double radio, int dañoBase, int modificadorDeDaño,
            float velocidad, int rangoMisil) {
        super(nombreDelActor, coordenadas, radio, dañoBase, modificadorDeDaño, velocidad);
        this.rangoMisil = rangoMisil;
    }

    public int getRangoMisil() {
        return rangoMisil;
    }

    public void setRangoMisil(int rangoMisil) {
        this.rangoMisil = rangoMisil;
    }

    @Override
    public void saludar() {
        System.out.println("¡Hola! Soy el misil " + getNombreDelActor() +
                ", estoy en " + escribirCoordenadasXY() +
                ", me muevo a " + getVelocidad() +
                " m/s, tengo un rango de " + rangoMisil +
                " y tengo " + getRadio() +
                " metros de radio. Hago " + dañoBase +
                " puntos de daño con un modificador de " + modificadorDeDaño + ".");
    }
}