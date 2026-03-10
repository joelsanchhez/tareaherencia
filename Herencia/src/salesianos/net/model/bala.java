package salesianos.net.model;

public class bala extends proyectil {

    private boolean atraviesaParedes;

    public bala(String nombreDelActor, double[] coordenadas, double radio, int dañoBase, int modificadorDeDaño,
            float velocidad, boolean atraviesaParedes) {
        super(nombreDelActor, coordenadas, radio, dañoBase, modificadorDeDaño, velocidad);
        this.atraviesaParedes = atraviesaParedes;
    }

    public boolean isAtraviesaParedes() {
        return atraviesaParedes;
    }

    public void setAtraviesaParedes(boolean atraviesaParedes) {
        this.atraviesaParedes = atraviesaParedes;
    }

    @Override
    public void saludar() {

        String atraviesa;

        if (atraviesaParedes) {
            atraviesa = "sí";
        } else {
            atraviesa = "no";
        }

        System.out.println("¡Hola! Soy la bala " + getNombreDelActor() +
                ", estoy en " + escribirCoordenadasXY() +
                ", me muevo a " + getVelocidad() +
                " m/s, " + atraviesa +
                " atravieso paredes y tengo " + getRadio() +
                " metros de radio. Hago " + dañoBase +
                " puntos de daño con un modificador de " + modificadorDeDaño + ".");
    }
}