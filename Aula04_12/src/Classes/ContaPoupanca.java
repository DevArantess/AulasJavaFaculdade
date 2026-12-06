package src.Classes;

public class ContaPoupanca extends ContaBancaria{
    private int taxaRendimento;

    public ContaPoupanca(String numeroConta, String titular, float saldo, int taxaRendimento){
        super(numeroConta, titular, saldo);
        this.taxaRendimento = taxaRendimento;
    }

    public float getTaxaRendimento() {
        return taxaRendimento;
    }

    public void setTaxaRendimento(int taxaRendimento) {
        this.taxaRendimento = taxaRendimento;
    }

    public void AplicarRendimento(){
        float rendimento = this.getSaldo() * taxaRendimento / 100;
        this.setSaldo(this.getSaldo() + rendimento );
        System.out.printf("O Seu rendimento foi de %.2f e o valor final foi de %.2f", rendimento, this.getSaldo());
    }

    public void sacar(float valor){
        if (valor <= this.getSaldo()) {
            this.setSaldo(this.getSaldo() - valor);
            System.out.println("Saque realizado com sucesso!");
        }else{
            System.out.println("O saldo é insuficiente!");
        }
    }
}
