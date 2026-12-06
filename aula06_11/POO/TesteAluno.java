package aula06_11.POO;

public class TesteAluno {
    public static void main(String[] args) {
        Aluno aluno1 = new Aluno();
        aluno1.Matricula = "0323883";
        aluno1.nome = "Fabio Henrique";
        aluno1.nota1 = 7.2;
        aluno1.nota2 = 10;

        System.out.print("Media: ");
        System.out.println(aluno1.calcularMedia());
        System.out.print("Voce foi: ");
        System.out.print(aluno1.VerificarAprovacao()); 
    }
}
