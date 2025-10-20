package heranca1;

public class ContaBancaria {
    protected String cliente;
    protected int num_conta;
    protected double saldo;

    public ContaBancaria(String cliente, int num_conta, double saldo) {
        this.cliente = cliente;
        this.num_conta = num_conta;
        this.saldo = saldo;
    }

    public String getCliente() {
        return cliente;
    }

    public void setCliente(String cliente) {
        this.cliente = cliente;
    }

    public int getNum_conta() {
        return num_conta;
    }

    public void setNum_conta(int num_conta) {
        this.num_conta = num_conta;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public String sacar(double valor){
        if(valor <= 0){
            return "Impossível sacar este valor";
        }
        if (saldo - valor < 0){
            return "Não possui saldo";
        }
        saldo -= valor;
        return "Saque realizado";
    }
    public String depositar(double valor){
        if (valor <= 0) {
            return "Impossível sacar este valor";
        }
        saldo += valor;
        return "Depósito realizado";
    }

    @Override
    public String toString() {
        return "ContaBancaria{" +
                "cliente='" + cliente + '\'' +
                ", num_conta=" + num_conta +
                ", saldo=" + saldo +
                '}';
    }
}
