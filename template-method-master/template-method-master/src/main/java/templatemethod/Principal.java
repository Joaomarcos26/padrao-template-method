
package templatemethod;

public class Principal {

    public static void main(String[] args) {

        ReproducaoMusical rap = new MusicaRap();
        ReproducaoMusical trap = new MusicaTrap();

        System.out.println("MÚSICA RAP");
        rap.reproduzir();

        System.out.println("MÚSICA TRAP");
        trap.reproduzir();
    }
}
