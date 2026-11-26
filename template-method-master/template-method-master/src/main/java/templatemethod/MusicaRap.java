
package templatemethod;

public class MusicaRap extends ReproducaoMusical {

    @Override
    protected void carregarAudio() {
        System.out.println("Carregando áudio de Rap...");
    }

    @Override
    protected void iniciarReproducao() {
        System.out.println("Reproduzindo música de Rap.");
    }
}
