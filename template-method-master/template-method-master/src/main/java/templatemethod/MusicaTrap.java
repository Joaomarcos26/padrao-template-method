
package templatemethod;

public class MusicaTrap extends ReproducaoMusical {

    @Override
    protected void carregarAudio() {
        System.out.println("Carregando áudio de Trap...");
    }

    @Override
    protected void iniciarReproducao() {
        System.out.println("Reproduzindo música de Trap.");
    }
}
