package src.Classes;

public abstract class ContaBancaria {
    //Atributos
    private String numeroConta;
    private String titular;
    private float saldo;

    //metodo construtor
    public ContaBancaria(String numeroConta, String titular, float saldo){
        this.numeroConta = numeroConta;
        this.titular = titular;
        this.saldo = saldo;
    }

    //Metodos getters e setters
    public String getNumeroConta() {
        return numeroConta;
    }

    public void setNumeroConta(String numeroConta) {
        this.numeroConta = numeroConta;
    }

    public String getTitular() {
        return titular;
    }

    public void setTitular(String titular) {
        this.titular = titular;
    }

    public float getSaldo() {
        return saldo;
    }

    public void setSaldo(float saldo) {
        this.saldo = saldo;
    }
    
    //Metodos especificos
    public void depositar(float valor){
        if (valor > 0) {
            this.saldo += valor; 
            System.out.println("Deposito realizado com sucesso!");
        }else{
            System.out.println("Valor invalido!");
        }
    }

    public abstract void sacar(float valor);

    public void consultarSaldo(){
        System.out.format("Nome: %s \nConta: %s", this.titular, this.numeroConta);
        System.out.println("\nSaldo " + this.saldo);
    }

}