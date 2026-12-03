public class ColaboradorPadrao extends Colaborador{

    public ColaboradorPadrao(int matricula, String nome) {
        super(matricula, nome);
    }

    @Override
    public void exibirDados() {
        super.exibirDados();
        System.out.printf("Salário Final: R$ %.2f%n" , calcularSalarioFinal());
    }
}