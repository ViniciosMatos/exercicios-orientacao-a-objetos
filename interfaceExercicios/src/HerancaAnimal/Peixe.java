package HerancaAnimal;

public class Peixe extends Animal{
    private String caracteristica;

    public Peixe(String nome, int comprimento, int patas, String cor, String ambiente, float velocidade, String caracteristica) {
        super(nome, comprimento, patas = 0, cor = "Cinzenta", ambiente = "água", velocidade);
        this.caracteristica = caracteristica;
    }

    public String getCaracteristica() {
        return caracteristica;
    }

    public void setCaracteristica(String caracteristica) {
        this.caracteristica = caracteristica;
    }

    @Override
    public void dados() {
        System.out.println("Peixe{" +
                "nome='" + nome + '\'' +
                ", comprimento=" + comprimento +
                ", cor='" + cor + '\'' +
                ", ambiente='" + ambiente + '\'' +
                ", velocidade=" + velocidade +
                "característica: " + caracteristica);
    }
}
