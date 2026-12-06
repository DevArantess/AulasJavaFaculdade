package aula06_11.POO3;

public class TesteFuncionario {
    public static void main(String[] args) {
        Funcionario funcionario1 = new Funcionario();
        funcionario1.nome = "Fabio Henrique";
        funcionario1.codigo = "1567A";
        funcionario1.cargo = "Gerente";
        funcionario1.salario = 3973.80;
    
        funcionario1.reajustar_salario(5);
    }
}
