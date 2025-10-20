package impostosgemini;

public abstract class Bem implements Tributavel {
    protected String nome;
    protected double valorBase;

    public Bem(String nome, double valorBase) {
        this.nome = nome;
        this.valorBase = valorBase;
    }

    @Override
    public abstract double calcularImposto() {
        return 0;
    }

    @Override
    public void exibirResumo() {
        System.out.println("Nome: " + nome +
                            "\nValor base: " + valorBase);
    }
}
