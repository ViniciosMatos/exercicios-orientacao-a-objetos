package InterfaceFeed;

public class Video extends MidiaBase implements Midia{
    public Video(String titulo, String autor, String url) {
        super(titulo, autor, url);
    }

    public Video() {
    }

    @Override
    public void reproduzir() {
        System.out.println("Streaming 1080p...");
    }

    @Override
    public Integer duracao() {
        return 1;
    }
}
