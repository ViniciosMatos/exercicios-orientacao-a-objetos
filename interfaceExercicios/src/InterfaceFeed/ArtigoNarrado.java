package InterfaceFeed;

public class ArtigoNarrado extends MidiaBase{
    public ArtigoNarrado(String titulo, String autor, String url) {
        super(titulo, autor, url);
    }

    public ArtigoNarrado() {
    }

    @Override
    public void reproduzir() {
        System.out.println("tts carregado");
    }

    @Override
    public Integer duracao() {
        return 4;
    }
}
