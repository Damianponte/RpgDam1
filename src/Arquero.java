import java.util.HashMap;
import java.util.HashSet;
import java.util.Random;

public class Arquero extends Personaje{


    Random random=new Random();

        //inicial
    public Arquero(String nombre, int vidaMax, int ataque, int defensa) {
        super(nombre, vidaMax, ataque, defensa);
    }



    public void atacar(Enemigo enemigo) throws PersonajeMuertoException {

        if (getVida() <= 0) {
            throw new PersonajeMuertoException();
        }

        int probabilidad = random.nextInt(10) + 1; // 1 a 10

        double danio = getAtaque();

        if (probabilidad == 10) {
            System.out.println("¡Has realizado un crítico!");
              danio = danio * 1.3;
        } else {
            System.out.println("Has realizado un ataque normal!");
        }

        enemigo.recibirDanio((int) danio);
    }


}
