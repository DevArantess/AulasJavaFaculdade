package aula06_11.POO02;

import java.util.Scanner;

public class ContaBancaria1 {
    public static void main(String[] args) {
        ContaBancaria conta1 = new ContaBancaria();
        conta1.NomeTitular = "Fabio Henrique";
        conta1.NumeroConta = "16a";
        conta1.saldo = 1641.50;

        Scanner input = new Scanner(System.in);

        
        while (true) {
            System.out.println("Oque deseja fazer?\n[1] - Depositar \n[2] - Sacar \n[3] - Ver Saldo \n[0] - Sair");
            int escolha = input.nextInt();
            
            switch (escolha) {
            case 1:
                System.out.println("Quanto quer depositar?");
                double deposito = input.nextDouble();
                conta1.depositar(deposito);
                break;
            
            case 2:
                System.out.println("Quanto quer Sacar?");
                double saque = input.nextDouble();
                conta1.sacar(saque);
                break;
            
            case 3:
                System.out.println("Saldo disponivel: "+ conta1.consultarSaldo());
                
                break;

            case 0:
                System.out.println("Ate mais "+ conta1.NomeTitular);
                break;

            default:
                break;
            
        }
            if (escolha == 0) {
                break;
            }

        }

        input.close();
        
    }
    
}
