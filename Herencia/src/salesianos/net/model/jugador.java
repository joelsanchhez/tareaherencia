package salesianos.net.model;

public class jugador extends actor {

    private int puntosDeVida;

    public jugador(String nombreDelActor, double[] coordenadas, int puntosDeVida) {
        super(nombreDelActor, coordenadas);
        this.puntosDeVida = puntosDeVida;
    }

    public int getPuntosDeVida() {
        return puntosDeVida;
    }

    public void setPuntosDeVida(int puntosDeVida) {
        this.puntosDeVida = puntosDeVida;
    }

    public void recibirDañoDe(proyectil proyectilGolpeado) {

        puntosDeVida = puntosDeVida - proyectilGolpeado.dañoTotal();

        if (puntosDeVida < 0) {
            System.out.println("GAME OVER");
        }
    }

    @Override
    public void saludar() {
        System.out.println("¡Hola! Soy el jugador " + getNombreDelActor() +
                ", estoy en " + escribirCoordenadasXY() +
                " y tengo " + puntosDeVida + " puntos de vida.");
    }
}