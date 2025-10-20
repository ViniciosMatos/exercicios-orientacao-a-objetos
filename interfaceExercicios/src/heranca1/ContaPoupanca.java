package heranca1;

public class ContaPoupanca extends ContaBancaria{
    private int diaRendimento;

    public ContaPoupanca(String cliente, int num_conta, double saldo, int diaRendimento) {
        super(cliente, num_conta, saldo);
        this.diaRendimento = diaRendimento;
    }

    public String calcularNovoSaldo(double taxa, int diaAtual){
        if (taxa < 0 || diaAtual < 0){
            return "Valores inseridos não podem ser menor que zero.";
        }
        if (diaAtual == diaRendimento){}
            return "";
    }

}
