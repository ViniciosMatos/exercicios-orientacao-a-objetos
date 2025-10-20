package documentacaogemini;

public class DocumentoPdf implements Processavel{
    private String conteudo;

    public DocumentoPdf() {
    }

    @Override
    public void carregarConteudo(String dados) {
        System.out.println("Carregando dados no PDF...");
        this.conteudo = dados;
    }

    @Override
    public void imprimir() {
        System.out.println(conteudo);
    }
}

