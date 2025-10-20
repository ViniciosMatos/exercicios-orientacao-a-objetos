package documentacaogemini;

public class DocumentoText implements Processavel{
    private String texto;

    public DocumentoText() {
    }

    @Override
    public void carregarConteudo(String dados) {
        System.out.println("carregado dados de texto...");
        this.texto = dados;
    }

    @Override
    public void imprimir() {
        System.out.println(texto);
    }
}
