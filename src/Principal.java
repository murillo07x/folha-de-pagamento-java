import java.util.Scanner;
import java.util.ArrayList;

public class Principal {
    static Scanner sc = new Scanner(System.in);

    static ArrayList<Colaborador> colaboradores = new ArrayList<>();

    public static void main(String[] args) {

        int opcao = -1;

        while (opcao != 0) {

            System.out.println("--- Menu de colaboradores ---");
            System.out.println("Digite 1 - Para cadastrar colaborador Padrão");
            System.out.println("Digite 2 - Para cadastrar colaborador Comissionado");
            System.out.println("Digite 3 - Para cadastrar colaborador Produção");
            System.out.println("Digite 4 - Para gerar folha de Pagamento");
            System.out.println("Digite 5 - Exibir resumo da Folha");
            System.out.println("Digite 0 - Para sair do Programa");
            opcao = sc.nextInt();

            switch (opcao) {
                case 0:
                    System.out.println("Encerrando programa...");
                    break;
                case 1:
                    cadastrarPadrao();
                    break;
                case 2:
                    cadastrarComissionado();
                    break;
                case 3:
                    cadastrarProducao();
                    break;
                case 4:
                    gerarFolha();
                    break;
                case 5:
                    exibirResumo();
                    break;
                default:
                    System.out.println("Opção inválida!");
            }

        }
    }

    public static void cadastrarPadrao() {
        int matricula;
        String nome;
        System.out.println("Informe a matricula do colaborador: ");
        matricula = sc.nextInt();
        while (matricula <= 0) {
            System.out.println("Matrícula inválida, digite novamente: ");
            matricula = sc.nextInt();}
        sc.nextLine();
        System.out.println("Informe o nome do colaborador: ");
        nome = sc.nextLine();
        while (nome.trim().isEmpty()) {
            System.out.println("O nome não pode ficar vazio, digite novamente: ");
            nome = sc.nextLine();
        }

        ColaboradorPadrao c = new ColaboradorPadrao(matricula, nome);

        System.out.println("Colaborador Cadastrado com sucesso!");
        colaboradores.add(c);
    }

    public static void cadastrarComissionado() {
        int matricula;
        String nome;
        double valorVendas;
        double percentualComissao;
        System.out.println("Informe a matricula do colaborador: ");
        matricula = sc.nextInt();
        while (matricula <= 0) {
            System.out.println("Matrícula inválida, digite novamente: ");
            matricula = sc.nextInt();}
        sc.nextLine();
        System.out.println("Informe o nome do colaborador: ");
        nome = sc.nextLine();
        while (nome.trim().isEmpty()) {
            System.out.println("O nome não pode ficar vazio, digite novamente: ");
            nome = sc.nextLine();
        }
        System.out.println("Informe o valor de vendas: ");
        valorVendas = sc.nextDouble();

        while (valorVendas < 0) {
            System.out.println("Não pode ser negativo, digite novamente: ");
            valorVendas = sc.nextDouble();
        }

        System.out.println("Informe o percentual de comissão: ");
        percentualComissao = sc.nextDouble();

        while (percentualComissao < 0 || percentualComissao > 100) {
            System.out.println("Não pode ser negativo, nem maior que 100: ");
            percentualComissao = sc.nextDouble();
        }

        ColaboradorComissionado c = new ColaboradorComissionado(matricula, nome, valorVendas, percentualComissao);

        System.out.println("Colaborador Cadastrado com sucesso!");
        colaboradores.add(c);
    }

    public static void cadastrarProducao() {
        int matricula;
        String nome;
        int quantidadePecas;
        double valorPorPeca;
        System.out.println("Informe a matricula do colaborador: ");
        matricula = sc.nextInt();
        while (matricula <= 0) {
            System.out.println("Matrícula inválida, digite novamente: ");
            matricula = sc.nextInt();}
        sc.nextLine();
        System.out.println("Informe o nome do colaborador: ");
        nome = sc.nextLine();
        while (nome.trim().isEmpty()) {
            System.out.println("O nome não pode ficar vazio, digite novamente: ");
            nome = sc.nextLine();
        }
        System.out.println("Informe a quantidade de peças: ");
        quantidadePecas = sc.nextInt();

        while (quantidadePecas < 0) {
            System.out.println("Não pode ser negativo, digite novamente: ");
            quantidadePecas = sc.nextInt();
        }

        System.out.println("Informe o valor por peça: ");
        valorPorPeca = sc.nextDouble();

        while (valorPorPeca < 0) {
            System.out.println("Não pode ser negativo, digite novamente: ");
            valorPorPeca = sc.nextDouble();
        }

        ColaboradorProducao c = new ColaboradorProducao(matricula, nome, quantidadePecas, valorPorPeca);

        System.out.println("Colaborador Cadastrado com sucesso!");
        colaboradores.add(c);
    }

    public static void gerarFolha() {
        if (colaboradores.size() == 0) {
            System.out.println("Nenhum Colaborador Cadastrado!");
        } else {
            for (int i = 0; i < colaboradores.size(); i++) {
                Colaborador cola = colaboradores.get(i);
                cola.exibirDados();
                System.out.println("---------------------");
            }
        }
    }

    public static double calcularTotalFolha() {
        double total = 0;
        for (int i = 0; i < colaboradores.size(); i++) {
            Colaborador cola = colaboradores.get(i);
            total = total + cola.calcularSalarioFinal();
        }
        return total;
    }

    public static double calcularMedia() {
        return calcularTotalFolha() / colaboradores.size();
    }

    public static void exibirResumo() {
        if (colaboradores.size() == 0) {
            System.out.println("Nenhum colaborador cadastrado!");
        } else {
            System.out.println("===== Resumo da Folha =====");
            System.out.println("Quantidade de colaboradores: " + colaboradores.size());
            System.out.printf("Soma total da folha: R$ %.2f%n", calcularTotalFolha());
            System.out.printf("Média salarial: R$ %.2f%n", calcularMedia());
        }
    }
}