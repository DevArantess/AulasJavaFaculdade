public class Main {
    public static void main(String[] args) {
        Funcionario funcionario1 = new Funcionario("1287A", "Fabio", "CEO", 23450.40);

        System.out.println(funcionario1.getNome());
        // funcionario1.Exibir_dados();
        // funcionario1.reajustarSalario(15);

        funcionario1.setNome("Henrique");
        System.out.println(funcionario1.getNome());

    }
}
