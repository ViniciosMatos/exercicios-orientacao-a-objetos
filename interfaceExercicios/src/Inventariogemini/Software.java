package Inventariogemini;

public class Software extends Ativo{
    private String versãoLicenca;

    public Software(String nome, double valorOriginal, String versãoLicenca) {
        super(nome, valorOriginal);
        this.versãoLicenca = versãoLicenca;
    }

    public Software(String versãoLicenca) {
        this.versãoLicenca = versãoLicenca;
    }

    public String getVersãoLicenca() {
        return versãoLicenca;
    }

    public void setVersãoLicenca(String versãoLicenca) {
        this.versãoLicenca = versãoLicenca;
    }
    @Override
    public void exibirInformacoes(){
        System.out.println("nome: " +  "\nValor Original: "+ valorOriginal + "Versão Licença: " + versãoLicenca);
    }

    @Override
    public void imprimirDetalhes() {

    }

    @Override
    public double calcularDepreciacaoAnual() {
        return valorOriginal - (valorOriginal*0.2);
    }
}
