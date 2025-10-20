package impostosgemini;

public class Veiculo extends Bem{
    private int anoFabricacao;

    public Veiculo(String nome, double valorBase, int anoFabricacao) {
        super(nome, valorBase);
        this.anoFabricacao = anoFabricacao;
    }

    @Override
    public double calcularImposto() {
        return valorBase * 0.08;
    }
}
