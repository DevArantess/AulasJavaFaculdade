package aula06_11.POO3;

public class Funcionario {
    String codigo;
    String nome;
    String cargo;
    double salario;

    public void reajustar_salario(int porcentagem){
        double aumento = (salario * (porcentagem / 100.0));
        salario += aumento;
        System.out.println("Com o aumento de %"+ porcentagem + " O aumento foi de: R$"+ aumento + " O salario autual e de R$" + salario);
    }

    public void calcular_salario_anual(){
        salario *= 12;
        System.out.println("O salario anual e de R$"+salario);
    }

    public void exibir_dados(){
        System.out.println("Nome do funcionario: " + nome);
        System.out.println("codigo do funcionario: " + codigo);
        System.out.println("Cargo do funcionario: " + cargo);
    }
}
