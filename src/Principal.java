
import java.sql.Connection;
import java.sql.SQLException;
import java.util.Scanner;

public class Principal {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        Conexao conexao = new Conexao();
        Connection con = conexao.getConnection();

        if (con == null) {
            System.out.println("Nao foi possivel conectar ao banco de dados.");
            input.close();
            return;
        }

        int opcao;

        do {
            System.out.println("\nSistema de academia");
            System.out.println("1 - Alunos");
            System.out.println("2 - Personal Trainers");
            System.out.println("3 - Matriculas");
            System.out.println("4 - Pagamentos");
            System.out.println("5 - Avaliacoes Fisicas");
            System.out.println("6 - Consultas");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opcao: ");

            opcao = input.nextInt();

            try {
                switch (opcao) {
                    case 1:
                        menuAlunos(con, input);
                        break;

                    case 2:
                        menuPersonais(con, input);
                        break;

                    case 3:
                        menuMatriculas(con, input);
                        break;

                    case 4:
                        menuPagamentos(con, input);
                        break;

                    case 5:
                        menuAvaliacoes(con, input);
                        break;

                    case 6:
                        menuConsultas(con, input);
                        break;

                    case 0:
                        System.out.println("Encerrando o sistema...");
                        break;

                    default:
                        System.out.println("Opcao invalida");
                }

            } catch (SQLException e) {
                System.out.println("Erro ao executar operacao: " + e.getMessage());
            }

        } while (opcao != 0);

        conexao.closeConnection();
        input.close();
    }

    //menu de Alunos
    public static void menuAlunos(Connection con, Scanner input) throws SQLException {

        AlunosController controller = new AlunosController();

        System.out.println("\nAlunos");
        System.out.println("1 - Inserir");
        System.out.println("2 - Listar");
        System.out.println("3 - Remover");
        System.out.print("Escolha: ");

        int opcao = input.nextInt();

        switch (opcao) {
            case 1:
                controller.inserirAluno(con);
                break;
            case 2:
                controller.listarAlunos(con);
                break;
            case 3:
                controller.removerAluno(con);
                break;
            default:
                System.out.println("Opcao invalida");
        }
    }

    //menu de Personal Trainers
    public static void menuPersonais(Connection con, Scanner input) throws SQLException {

        PersonalTrainersController controller = new PersonalTrainersController();

        System.out.println("\nPersonal Trainers");
        System.out.println("1 - Inserir");
        System.out.println("2 - Listar");
        System.out.println("3 - Remover");
        System.out.print("Escolha: ");

        int opcao = input.nextInt();

        switch (opcao) {
            case 1:
                controller.inserirPersonal(con);
                break;
            case 2:
                controller.listarPersonais(con);
                break;
            case 3:
                controller.removerPersonal(con);
                break;
            default:
                System.out.println("Opcao invalida");
        }
    }

    //menu de Matriculas
    public static void menuMatriculas(Connection con, Scanner input) throws SQLException {

        MatriculasController controller = new MatriculasController();

        System.out.println("\nMatrículas");
        System.out.println("1 - Inserir");
        System.out.println("2 - Listar");
        System.out.println("3 - Remover");
        System.out.print("Escolha: ");

        int opcao = input.nextInt();

        switch (opcao) {
            case 1:
                controller.inserirMatricula(con);
                break;
            case 2:
                controller.listarMatriculas(con);
                break;
            case 3:
                controller.removerMatricula(con);
                break;
            default:
                System.out.println("Opcao invalida");
        }
    }

    //menu de Pagamentos
    public static void menuPagamentos(Connection con, Scanner input) throws SQLException {

        PagamentosController controller = new PagamentosController();

        System.out.println("\nPagamentos");
        System.out.println("1 - Inserir");
        System.out.println("2 - Listar");
        System.out.println("3 - Remover");
        System.out.print("Escolha: ");

        int opcao = input.nextInt();

        switch (opcao) {
            case 1:
                controller.inserirPagamento(con);
                break;
            case 2:
                controller.listarPagamentos(con);
                break;
            case 3:
                controller.removerPagamento(con);
                break;
            default:
                System.out.println("Opcao invalida");
        }
    }

    //menu de Avaliacoes Fisicas
    public static void menuAvaliacoes(Connection con, Scanner input) throws SQLException {

        AvaliacoesFisicasController controller = new AvaliacoesFisicasController();

        System.out.println("\nAvaliações Físicas");
        System.out.println("1 - Inserir");
        System.out.println("2 - Listar");
        System.out.println("3 - Remover");
        System.out.print("Escolha: ");

        int opcao = input.nextInt();

        switch (opcao) {
            case 1:
                controller.inserirAvaliacao(con);
                break;
            case 2:
                controller.listarAvaliacoes(con);
                break;
            case 3:
                controller.removerAvaliacao(con);
                break;
            default:
                System.out.println("Opcao invalida");
        }
    }

    //menu de Consultas
    public static void menuConsultas(Connection con, Scanner input) throws SQLException {

        ConsultasController controller = new ConsultasController();

        System.out.println("\nConsultas");
        System.out.println("1 - Alunos e Matriculas (JOIN)");
        System.out.println("2 - Faturamento mensal acima da media");
        System.out.print("Escolha: ");

        int opcao = input.nextInt();

        switch (opcao) {
            case 1:
                controller.consultarAlunosMatriculas(con);
                break;
            case 2:
                controller.consultarFaturamentoMensal(con);
                break;
            default:
                System.out.println("Opcao invalida");
        }
    }
    
    private static int lerInt(Scanner input) {
     try {
         return Integer.parseInt(input.nextLine().trim());
        } catch (NumberFormatException e) {
        return -1;
        }
    }
}
