import java.util.HashMap;
import java.util.HashSet;
import java.util.Random;


public class Guerrero extends Personaje {
    Random random=new Random();
    public Guerrero(String nombre, int vidaMax, int ataque, int defensa) {
        super(nombre, vidaMax, ataque, defensa);
    }

    public Guerrero(String nombre, int vida, int vidaMax, int ataque, int defensa, int nivel, int experiencia, HashSet<String> habilidades, HashMap<String, Integer> inventario) {
        super(nombre, vida, vidaMax, ataque, defensa, nivel, experiencia, habilidades, inventario);
    }

    public void atacar(Enemigo enemigo) throws PersonajeMuertoException {

        if (getVida() <= 0) {
            throw new PersonajeMuertoException();
        }

        int probabilidad = random.nextInt(10) + 1; // 1 a 10

        int danio = getAtaque();

        if (probabilidad == 10) {
            System.out.println("¡Has realizado un crítico!");
            danio = danio * 2;
        } else {
            System.out.println("Has realizado un ataque normal!");
        }

        enemigo.recibirDanio(danio);
    }

}
