
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class AlunosController {

    //inserir um novo aluno
   public void inserirAluno(Connection con) throws SQLException {
    Scanner input = new Scanner(System.in);

    System.out.print("CPF: ");
    String cpf = input.nextLine().trim();

    System.out.print("Nome completo: ");
    String nome = input.nextLine().trim();

    System.out.print("Telefone: ");
    String telefone = input.nextLine().trim();

    System.out.print("Endereco: ");
    String endereco = input.nextLine().trim();

    System.out.print("Email: ");
    String email = input.nextLine().trim();

    System.out.print("CPF do personal trainer (Enter para nenhum): ");
    String cpfPersonal = input.nextLine().trim();

    String sql = "INSERT INTO alunos (cpf, nomecompleto, telefone, endereco, email, cpfpersonal) VALUES (?, ?, ?, ?, ?, ?)";

    try (PreparedStatement stmt = con.prepareStatement(sql)) {
        stmt.setString(1, cpf);
        stmt.setString(2, nome);
        stmt.setString(3, telefone);
        stmt.setString(4, endereco);
        stmt.setString(5, email);


        if (cpfPersonal.isEmpty()) {
            stmt.setNull(6, java.sql.Types.VARCHAR);   
        } else {
            stmt.setString(6, cpfPersonal);
        }

        stmt.executeUpdate();
        System.out.println("Aluno cadastrado");
    }
}

    //listar todos os alunos
    public void listarAlunos(Connection con) throws SQLException {
        String sql = "SELECT * FROM alunos";

        try (PreparedStatement stmt = con.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                System.out.println();
                System.out.println("CPF: " + rs.getString("cpf"));
                System.out.println("Nome: " + rs.getString("nomecompleto"));
                System.out.println("Telefone: " + rs.getString("telefone"));
                System.out.println("Endereco: " + rs.getString("endereco"));
                System.out.println("Email: " + rs.getString("email"));
                System.out.println("CPF Personal: " + rs.getString("cpfpersonal"));
            }
        }
    }


//remover aluno pelo cpf
public void removerAluno(Connection con) throws SQLException {
    Scanner input = new Scanner(System.in);

    System.out.print("Digite o CPF do aluno que deseja remover: ");
    String cpf = input.nextLine().trim();

    String sql = "DELETE FROM alunos WHERE cpf = ?";

    try (PreparedStatement stmt = con.prepareStatement(sql)) {
        stmt.setString(1, cpf);

        int linhas = stmt.executeUpdate();

        if (linhas > 0) {
            System.out.println("Aluno removido");
        } else {
            System.out.println("Nenhum aluno encontrado com esse CPF.");
        }
    } catch (SQLException e) {
        if ("23503".equals(e.getSQLState())) {   // violacao de FK
            System.out.println("Nao e possivel remover: o aluno possui matriculas, avaliacoes ou modalidades vinculadas.");
        } else {
            throw e;
        }
    }
}
}
