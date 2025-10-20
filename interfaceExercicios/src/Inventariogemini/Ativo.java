package Inventariogemini;

public abstract class Ativo implements Depreciavel{
    protected String nome;
    protected double valorOriginal;

    public Ativo(String nome, double valorOriginal) {
        this.nome = nome;
        this.valorOriginal = valorOriginal;
    }

    public Ativo(){

    }



    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double getValorOriginal() {
        return valorOriginal;
    }

    @Override
    public void setValorOriginal(double valorOriginal) {
        this.valorOriginal = valorOriginal;
    }

    @Override
    public double calcularDepreciacaoAnual() {
        return 0;
    }


    public abstract void exibirInformacoes();
}
