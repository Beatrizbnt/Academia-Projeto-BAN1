import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Date;
import java.util.Scanner;

public class AvaliacoesFisicasController {

    // Inserir uma nova avaliação física
    public void inserirAvaliacao(Connection con) throws SQLException {
        Scanner input = new Scanner(System.in);

        System.out.print("Peso: ");
        double peso = Double.parseDouble(input.nextLine().replace(",", "."));

        System.out.print("Altura: ");
        double altura = Double.parseDouble(input.nextLine().replace(",", "."));

        System.out.print("Data da avaliacao (AAAA-MM-DD): ");
        String data = input.nextLine();

        System.out.print("CPF do aluno: ");
        String cpfAluno = input.nextLine();

        String sql = "INSERT INTO avaliacoesfisicas (peso, altura, datarealizacao, cpfaluno) VALUES (?, ?, ?, ?)";

        try (PreparedStatement stmt = con.prepareStatement(sql)) {
            stmt.setDouble(1, peso);
            stmt.setDouble(2, altura);
            stmt.setDate(3, Date.valueOf(data));
            stmt.setString(4, cpfAluno);

            stmt.executeUpdate();
            System.out.println("Avaliacao cadastrada");
        }
    }

    // Listar todas as avaliações físicas
    public void listarAvaliacoes(Connection con) throws SQLException {
        String sql = "SELECT * FROM avaliacoesfisicas";

        try (PreparedStatement stmt = con.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                System.out.println();
                System.out.println("ID: " + rs.getInt("idavaliacao"));
                System.out.println("Peso: " + rs.getDouble("peso"));
                System.out.println("Altura: " + rs.getDouble("altura"));
                System.out.println("Data: " + rs.getDate("datarealizacao"));
                System.out.println("CPF do aluno: " + rs.getString("cpfaluno"));
            }
        }
    }

    // Remover uma avaliação pelo ID
    public void removerAvaliacao(Connection con) throws SQLException {
        Scanner input = new Scanner(System.in);

        System.out.print("Digite o ID da avaliacao que deseja remover: ");
        int id = Integer.parseInt(input.nextLine());

        String sql = "DELETE FROM avaliacoesfisicas WHERE idavaliacao = ?";

        try (PreparedStatement stmt = con.prepareStatement(sql)) {
            stmt.setInt(1, id);

            int linhas = stmt.executeUpdate();

            if (linhas > 0) {
                System.out.println("Avaliacao removida");
            } else {
                System.out.println("Nenhuma avaliacao encontrada com esse ID.");
            }
        }
    }
}
