public class Colaborador {

    private int matricula;
    private String nome;
    private double salarioBase;
    private String tipo;

    public static final double SALARIO_BASE = 2000;

    public Colaborador(int matricula, String nome) {
        this.matricula = matricula;
        this.nome = nome;
        this.salarioBase = SALARIO_BASE;
        this.tipo = "Padrão";

    }

    public int getMatricula() {
        return matricula;
    }

    public String getNome() {
        return nome;
    }

    public double getSalarioBase() {
        return salarioBase;
    }

    public String getTipo() {
        return tipo;
    }

    public void setMatricula(int matricula) {
        this.matricula = matricula;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public double calcularSalarioFinal(){
        return salarioBase;
    }

    public void exibirDados(){
        System.out.println("Matricula do colaborador: " + matricula);
        System.out.println();
        System.out.println("Nome do colaborador: " + nome);
        System.out.println();
        System.out.println("Tipo do Colaborador: " + getTipo());
        System.out.println();
        System.out.printf("Salário Base: R$ %.2f%n", salarioBase);
    }

}