import java.io.*;


public class GestorFicheros {
    private static String fichero = "jugador.txt";
    public static void guardarPersonaje(Personaje personaje, String nombreFichero) throws IOException {
        // TODO semana 3:
        // escribir en fichero:
        // nombre
        // vida
        // vidaMax
        // ataque
        // defensa
        // nivel
        // experiencia
        // habilidades
        // inventario
        // Por ejemplo, nombre:pepe, vida:100, vidaMax: 1000
            //escribiremos con buffer;

        try {
            FileWriter escritor =new FileWriter(fichero);
            escritor.write("nombre:" + personaje.getNombre() + "\n");
            escritor.write("vida:" + personaje.getVida() + "\n");
            escritor.write("vidaMax:" + personaje.getVidaMax() + "\n");
            escritor.write("ataque:" + personaje.getAtaque() + "\n");
            escritor.write("defensa:" + personaje.getDefensa() + "\n");
            escritor.write("nivel:" + personaje.getNivel() + "\n");
            escritor.write("exp:" + personaje.getExperiencia() + "\n");
            escritor.write("habilidades:" + personaje.getHabilidades() + "\n");
            escritor.write("inventario" + personaje.getInventario()+ "\n");
            escritor.close();
            System.out.println("fichero escrito correctamente");

        } catch (IOException e) {
            System.out.println("ha ocurrido un error.");
            e.printStackTrace();
        }

    }

    public static Personaje cargarPersonaje(String nombreFichero) throws IOException {
        // TODO semana 3:
        //leemos fichero con:
        File fichero = new File("fichero1.txt");
        BufferedReader br=new BufferedReader(new FileReader(fichero));

        String lineaNombre=br.readLine();
        String nombre=lineaNombre.replace("nombre ", "");


        String lineaVida=br.readLine();
        String vida=lineaNombre.replace("vida ", "");


        String lineaMax=br.readLine();
        String vidaMax=lineaNombre.replace("vidaMax ", "");

        String lineaAtaque=br.readLine();
        String ataque=lineaNombre.replace("ataque ", "");

        String lineadefensa=br.readLine();
        String defensa=lineaNombre.replace("defensa ", "");

        String lineaNivel=br.readLine();
        String nivel=lineaNombre.replace("nivel ", "");

        String lineaExp=br.readLine();
        String exp=lineaNombre.replace("exp ", "");

        String lineaHabilidades=br.readLine();
        String habilidades=lineaNombre.replace("habilidades ", "");

        String lineaInventario=br.readLine();
        String inventario=lineaNombre.replace("inventario ", "");

        return null;
    }


}

