package Inventariogemini;

public class Equipamento extends Ativo{
    private int anoFabricacao;

    public Equipamento(String nome, double valorOriginal, int anoFabricacao) {
        super(nome, valorOriginal);
        this.anoFabricacao = anoFabricacao;
    }

    public Equipamento(int anoFabricacao) {
        this.anoFabricacao = anoFabricacao;
    }

    public void exibirInformacoes(){
        System.out.println("nome: " +  "\nValor Original: "+ valorOriginal + "\nAno de fabricação: " + anoFabricacao);
    }

    @Override
    public double calcularDepreciacaoAnual() {
        return valorOriginal - (valorOriginal * 0.1);
    }

    @Override
    public void imprimirDetalhes() {

    }

}
