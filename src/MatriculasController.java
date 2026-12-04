
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Date;
import java.util.Scanner;

public class MatriculasController {

    // Inserir uma nova matrícula
    public void inserirMatricula(Connection con) throws SQLException {
        Scanner input = new Scanner(System.in);

        System.out.print("Data de expiracao (AAAA-MM-DD): ");
        String data = input.nextLine();

        System.out.print("Situacao atual: ");
        String situacao = input.nextLine();

        System.out.print("CPF do aluno: ");
        String cpfAluno = input.nextLine();

        String sql = "INSERT INTO matriculas (dataexpiracao, situacaoatual, cpfaluno) VALUES (?, ?, ?)";

        try (PreparedStatement stmt = con.prepareStatement(sql)) {
            stmt.setDate(1, Date.valueOf(data));
            stmt.setString(2, situacao);
            stmt.setString(3, cpfAluno);

            stmt.executeUpdate();
            System.out.println("Matricula cadastrada");
        }
    }

    // Listar todas as matrículas
    public void listarMatriculas(Connection con) throws SQLException {
        String sql = "SELECT * FROM matriculas";

        try (PreparedStatement stmt = con.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                System.out.println();
                System.out.println("ID: " + rs.getInt("idmatricula"));
                System.out.println("Data de expiracao: " + rs.getDate("dataexpiracao"));
                System.out.println("Situacao: " + rs.getString("situacaoatual"));
                System.out.println("CPF do aluno: " + rs.getString("cpfaluno"));
            }
        }
    }

    // Remover uma matrícula pelo ID
    public void removerMatricula(Connection con) throws SQLException {
        Scanner input = new Scanner(System.in);

        System.out.print("Digite o ID da matricula que deseja remover: ");
        int id = Integer.parseInt(input.nextLine());

        String sql = "DELETE FROM matriculas WHERE idmatricula = ?";

        try (PreparedStatement stmt = con.prepareStatement(sql)) {
            stmt.setInt(1, id);

            int linhas = stmt.executeUpdate();

            if (linhas > 0) {
                System.out.println("Matricula removida");
            } else {
                System.out.println("Nenhuma matricula encontrada com esse ID.");
            }
        }
    }
}
