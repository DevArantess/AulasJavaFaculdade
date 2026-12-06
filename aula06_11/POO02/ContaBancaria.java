package aula06_11.POO02;

public class ContaBancaria {
    String NumeroConta;
    String NomeTitular;
    double saldo;

    public void depositar(double valor){
        saldo += valor;
        System.out.println("Foi depositado R$" + valor + " Com sucesso");
    }
    public void sacar(double valor){
        if (valor <= saldo) {
            saldo -= valor;
            System.out.println("Valor sacado com sucesso!");
        }else{
            System.out.println("Valor invalido");
        }
    }

    public double consultarSaldo(){
        return saldo;
    }
}
