package InterfaceFeed;

public class Podcast extends MidiaBase{
    public Podcast(String titulo, String autor, String url) {
        super(titulo, autor, url);
    }

    public Podcast() {
    }

    @Override
    public void reproduzir() {
        System.out.println("Buffer de áudio");
    }

    @Override
    public Integer duracao() {
        return 2;
    }
}
