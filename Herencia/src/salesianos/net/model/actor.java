package salesianos.net.model;

public class actor {

    private String nombreDelActor;
    private double[] coordenadasXY;

    public actor(String nombreDelActor, double[] coordenadas) {
        this.nombreDelActor = nombreDelActor;
        this.coordenadasXY = coordenadas;
    }

    public String getNombreDelActor() {
        return nombreDelActor;
    }

    public void setNombreDelActor(String nombreDelActor) {
        this.nombreDelActor = nombreDelActor;
    }

    public double[] getCoordenadasXY() {
        return coordenadasXY;
    }

    public void setCoordenadasXY(double[] coordenadasXY) {
        this.coordenadasXY = coordenadasXY;
    }

    public String escribirCoordenadasXY() {
        return "[" + coordenadasXY[0] + "," + coordenadasXY[1] + "]";
    }

    public void saludar() {
        System.out.println("¡Hola! Soy el actor " + nombreDelActor + " y estoy en " + escribirCoordenadasXY());
    }
}