package Atvd02;

public class Estudante extends Pessoa{
    //Declarar os atributos
    private String matricula;

    //construtor

    public Estudante(String nome, int idade, String matricula){
        super(nome, idade);
        this.matricula = matricula;
    }

    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public void matricular(){
        System.out.println("Matricula efetuada com sucesso!");
    }
}
