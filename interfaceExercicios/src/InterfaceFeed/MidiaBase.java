package InterfaceFeed;

public class MidiaBase implements Midia{
    protected String titulo;
    protected String autor;
    protected String url;

    public MidiaBase(String titulo, String autor, String url) {
        this.titulo = titulo;
        this.autor = autor;
        this.url = url;
    }
    public MidiaBase(){

    }

    @Override
    public void reproduzir() {

    }

    @Override
    public Integer duracao() {
        return 0;
    }

    @Override
    public String toString() {
        return "MidiaBase{" +
                "titulo='" + titulo + '\'' +
                ", url='" + url + '\'' +
                '}';
    }
}
