
package templatemethod;

public abstract class ReproducaoMusical {

    public final void reproduzir() {
        prepararMusica();
        carregarAudio();
        iniciarReproducao();
        finalizar();
    }

    protected void prepararMusica() {
        System.out.println("Preparando música...");
    }

    protected abstract void carregarAudio();

    protected abstract void iniciarReproducao();

    protected void finalizar() {
        System.out.println("Finalizando reprodução.\n");
    }
}
