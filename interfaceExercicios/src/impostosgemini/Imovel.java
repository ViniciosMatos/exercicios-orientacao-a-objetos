package impostosgemini;

public class Imovel extends Bem{
    private String endereco;

    public Imovel(String nome, double valorBase, String endereco) {
        super(nome, valorBase);
        this.endereco = endereco;
    }

    @Override
    public double calcularImposto() {
        return valorBase * 0.05;
    }
}
