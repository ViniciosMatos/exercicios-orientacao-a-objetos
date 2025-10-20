package HerancaAnimal;

public class Mamifero extends Animal {
    private String alimento;

    public Mamifero(String nome, int comprimento, int patas, String cor, String ambiente, float velocidade, String alimento) {
        super(nome, comprimento, patas, cor, ambiente = "Terra", velocidade);
        this.alimento = alimento;
    }

    public String getAlimento() {
        return alimento;
    }

    public void setAlimento(String alimento) {
        this.alimento = alimento;
    }
    @Override
    public void dados() {
        System.out.println("Mamífero{" +
                "nome='" + nome + '\'' +
                ", comprimento=" + comprimento +
                ", cor='" + cor + '\'' +
                ", ambiente='" + ambiente + '\'' +
                ", velocidade=" + velocidade +
                "Alimento: " + alimento);
    }
}
