package Atvd02;
public class App {
    public static void main(String[] args) {
        Pessoa pessoa1 = new Pessoa("Binho", 20);
        pessoa1.exibirDados();
        pessoa1.setNome("Henrique");
        pessoa1.exibirDados();

        Estudante estudante1 = new Estudante(pessoa1.getNome(), pessoa1.getIdade(), "2973");
        estudante1.exibirDados();
        System.out.println("Matricula " + estudante1.getMatricula());
    }
}