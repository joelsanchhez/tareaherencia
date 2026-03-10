package salesianos.net.model;

public class App {

    public static void main(String[] args) {

        actor objetoDecorativo1 = new actor("jason Statmhan", new double[] { 10.0, 10.0 });

        jugador player1 = new jugador("Joel", new double[] { 0.0, 0.0 }, 5);

        proyectil disparo1 = new proyectil("La roca", new double[] { 2.0, 3.0 }, 10, 1, 0, 5);

        proyectil disparo2 = new proyectil("jhony sins", new double[] { 5.0, 6.0 }, 15, 2, 1, 4);

        bala disparo3 = new bala("Tom Holland", new double[] { 3.0, 3.0 }, 5, 3, 2, 10.0f, true);

        misil disparo4 = new misil("Andrew Garfield", new double[] { 8.0, 2.0 }, 8, 4, -1, 2.0f, 25);

        objetoDecorativo1.saludar();
        player1.saludar();

        disparo1.saludar();
        disparo2.saludar();
        disparo3.saludar();
        disparo4.saludar();

        player1.recibirDañoDe(disparo3);
        player1.saludar();
    }
}