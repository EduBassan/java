import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        SistemaERS sistema = new SistemaERS();
        Scanner sc = new Scanner(System.in);

        int opcao;

        do {
            System.out.println("\n===== SISTEMA ERS =====");
            System.out.println("1 - Cadastrar Colaborador");
            System.out.println("2 - Cadastrar Recurso");
            System.out.println("3 - Alocar Recurso");
            System.out.println("4 - Devolver Recurso");
            System.out.println("5 - Exibir Custos");
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");

            opcao = sc.nextInt();
            sc.nextLine(); // limpar buffer

            switch (opcao) {

                case 1:
                    System.out.print("ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Nome: ");
                    String nome = sc.nextLine();

                    System.out.print("Cargo: ");
                    String cargo = sc.nextLine();

                    System.out.print("Salário: ");
                    double salario = sc.nextDouble();
                    sc.nextLine();

                    System.out.print("Data de admissão: ");
                    String data = sc.nextLine();

                    sistema.cadastrarColaborador(new Colaborador(id, nome, cargo, salario, data));
                    System.out.println("Colaborador cadastrado!");
                    break;

                case 2:
                    System.out.print("ID: ");
                    int idR = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Nome do recurso: ");
                    String nomeR = sc.nextLine();

                    System.out.print("Categoria: ");
                    String categoria = sc.nextLine();

                    System.out.print("Valor: ");
                    double valor = sc.nextDouble();

                    sistema.cadastrarRecurso(new Recurso(idR, nomeR, categoria, valor));
                    System.out.println("Recurso cadastrado!");
                    break;

                case 3:
                    System.out.print("ID do colaborador: ");
                    int colabId = sc.nextInt();

                    System.out.print("ID do recurso: ");
                    int recursoId = sc.nextInt();

                    sistema.alocarRecurso(colabId, recursoId);
                    break;

                case 4:
                    System.out.print("ID do recurso: ");
                    int devId = sc.nextInt();

                    sistema.devolverRecurso(devId);
                    break;

                case 5:
                    sistema.exibirCustos();
                    break;

                case 0:
                    System.out.println("Saindo...");
                    break;

                default:
                    System.out.println("Opção inválida.");
            }

        } while (opcao != 0);

        sc.close();
    }
}