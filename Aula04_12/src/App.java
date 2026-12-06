package src;

import src.Classes.ContaCorrente;
import src.Classes.ContaPoupanca;

public class App {
    public static void main(String[] args) {
        ContaCorrente contacc = new ContaCorrente("1289", "Fabio", 1000, 2000);
        
        contacc.sacar(2500);
        contacc.consultarSaldo();

        ContaPoupanca contapp = new ContaPoupanca("1289", "Fabio", 1000, 10);
        contapp.AplicarRendimento();

    }
    
}
