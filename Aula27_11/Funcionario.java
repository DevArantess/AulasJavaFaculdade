public class Funcionario {
    //Atributos da classe

    private String codigo;
    private String nome;
    private String cargo;
    private double salario;

    public Funcionario(String codigo, String nome, String cargo, double salario){
        this.codigo = codigo;
        this.nome = nome;
        this.cargo = cargo;
        this.salario = salario;
    }

    // Declaracao dos getters e setters
    

    
    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCargo() {
        return cargo;
    }

    public void setCargo(String cargo) {
        this.cargo = cargo;
    }

    public double getSalario() {
        return salario;
    }

    public void setSalario(double salario) {
        this.salario = salario;
    }

    public void reajustarSalario(double percentual){
        salario += salario * (percentual/100);
        System.out.println("Novo salario: " + salario);
    }

    public double salarioAnual(){
        double resultado = salario *12;
        return resultado;
    }

    public void Exibir_dados(){
        System.out.println("Dados Funcionario");
        System.out.println("Codigo: " + this.codigo);
        System.out.println("Nome:" + this.nome);
        System.out.println("Cargo:" + this.cargo);
        System.out.println("Salario:" + this.salario);
    }


}
