package aula06_11.POO;

public class Aluno {
    //Declar os Atributos(Variaveis de instancua)
     public String Matricula;
     public String nome;
     public double nota1;
     public double nota2;

    //declarar metodos
    public double calcularMedia(){
        double media = (nota1 + nota2) / 2;
        return media;
    }

    public String VerificarAprovacao(){
        double media = calcularMedia();

        if (media >= 7 && media <=10) {
            return "Aprovado";
        }else if (media >= 4 && media < 7) {
            return "Final";
        }else if (media >= 0){
            return "Reprovado";
        }else {
            return "Dado invalido!";
        }
            
    }
    
}
