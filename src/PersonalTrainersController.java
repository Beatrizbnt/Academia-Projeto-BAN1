
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class PersonalTrainersController {

    // Inserir um novo personal trainer
    public void inserirPersonal(Connection con) throws SQLException {
        Scanner input = new Scanner(System.in);

        System.out.print("CPF: ");
        String cpf = input.nextLine();

        System.out.print("Nome completo: ");
        String nome = input.nextLine();

        System.out.print("Especialidade: ");
        String especialidade = input.nextLine();

        String sql = "INSERT INTO personaltrainers (cpf, nomecompleto, especialidade) VALUES (?, ?, ?)";

        try (PreparedStatement stmt = con.prepareStatement(sql)) {
            stmt.setString(1, cpf);
            stmt.setString(2, nome);
            stmt.setString(3, especialidade);

            stmt.executeUpdate();
            System.out.println("Personal trainer cadastrado");
        }
    }

    // Listar todos os personal trainers
    public void listarPersonais(Connection con) throws SQLException {
        String sql = "SELECT * FROM personaltrainers";

        try (PreparedStatement stmt = con.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                System.out.println();
                System.out.println("CPF: " + rs.getString("cpf"));
                System.out.println("Nome: " + rs.getString("nomecompleto"));
                System.out.println("Especialidade: " + rs.getString("especialidade"));
            }
        }
    }

    // Remover um personal trainer pelo CPF
    public void removerPersonal(Connection con) throws SQLException {
        Scanner input = new Scanner(System.in);

        System.out.print("Digite o CPF do personal trainer que deseja remover: ");
        String cpf = input.nextLine();

        String sql = "DELETE FROM personaltrainers WHERE cpf = ?";

        try (PreparedStatement stmt = con.prepareStatement(sql)) {
            stmt.setString(1, cpf);

            int linhas = stmt.executeUpdate();

            if (linhas > 0) {
                System.out.println("Personal trainer removido");
            } else {
                System.out.println("Nenhum personal trainer encontrado com esse CPF.");
            }
        }
    }
}
