package src.Classes;

public class ContaCorrente extends ContaBancaria{
    private float limite;

    public ContaCorrente(String numeroConta, String titular, float saldo, float limite){
        super(numeroConta, titular, saldo);
        this.limite = limite;
    }

    public float getLimite() {
        return limite;
    }

    public void setLimite(float limite) {
        this.limite = limite;
    }

    public void sacar(float valor){
        if (valor <= this.getSaldo() + this.limite) {
            float novoSaldo = this.getSaldo() - valor;
            this.setSaldo(novoSaldo);
            System.out.println("Saque realizada");
        }else{
            System.out.println("Valor indisponivel!");
        }
    }
}
