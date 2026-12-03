public class ColaboradorComissionado extends Colaborador {


    private double valorVendas;
    private double percentualComissao;

    public ColaboradorComissionado(int matricula, String nome, double valorVendas, double percentualComissao) {
        super(matricula, nome);
        setTipo("Comissionado");
        this.valorVendas = valorVendas;
        this.percentualComissao = percentualComissao;
    }

    public double calcularComissao(){
        return (valorVendas * percentualComissao) / 100;
    }

    @Override
    public double calcularSalarioFinal() {
        return getSalarioBase() + calcularComissao();
    }

    public double getValorVendas() {
        return valorVendas;
    }

    public void setValorVendas(double valorVendas) {
        this.valorVendas = valorVendas;
    }

    public double getPercentualComissao() {
        return percentualComissao;
    }

    public void setPercentualComissao(double percentualComissao) {
        this.percentualComissao = percentualComissao;
    }

    @Override
    public void exibirDados() {
        super.exibirDados();
        System.out.printf("Valor de vendas do colaborador: R$ %.2f%n", this.valorVendas);
        System.out.println();
        System.out.printf("Comissão: R$ %.2f%n", calcularComissao());
        System.out.println();
        System.out.println("Percentual de comissão do colaborador: " + this.percentualComissao);
        System.out.printf("Salário Final: R$ %.2f%n", calcularSalarioFinal());
    }
}