import java.util.HashMap;
import java.util.HashSet;
import java.util.Random;

public class Mago extends Personaje{

    Random random=new Random();

    public Mago(String nombre, int vidaMax, int ataque, int defensa) {
        super(nombre, vidaMax, ataque, defensa);
    }

    public Mago(String nombre, int vida, int vidaMax, int ataque, int defensa, int nivel, int experiencia, HashSet<String> habilidades, HashMap<String, Integer> inventario) {
        super(nombre, vida, vidaMax, ataque, defensa, nivel, experiencia, habilidades, inventario);
    }


    public void atacar(Enemigo enemigo) throws PersonajeMuertoException {

        if (getVida() <= 0) {
            throw new PersonajeMuertoException();
        }

        double min = getAtaque() * 0.8;
        double max = getAtaque() * 1.2;

        double danio = min + (max - min) * random.nextDouble();

        int danioFinal = (int) danio;

        System.out.println("Has infligido " + danioFinal + " de daño");

        enemigo.recibirDanio(danioFinal);
    }


}
