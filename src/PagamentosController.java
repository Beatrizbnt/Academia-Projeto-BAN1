
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Date;
import java.util.Scanner;

public class PagamentosController {

    // Inserir um novo pagamento
    public void inserirPagamento(Connection con) throws SQLException {
        Scanner input = new Scanner(System.in);

        System.out.print("Data do pagamento (AAAA-MM-DD): ");
        String data = input.nextLine();

        System.out.print("Status (Pago/Pendente): ");
        String status = input.nextLine();

        System.out.print("Valor: ");
        double valor = Double.parseDouble(input.nextLine().replace(",", "."));

        System.out.print("Forma de pagamento: ");
        String forma = input.nextLine();

        System.out.print("ID da matricula: ");
        int idMatricula = Integer.parseInt(input.nextLine());

        String sql = "INSERT INTO pagamentos (datapagamento, status, valor, formapagamento, idmatricula) VALUES (?, ?, ?, ?, ?)";

        try (PreparedStatement stmt = con.prepareStatement(sql)) {
            stmt.setDate(1, Date.valueOf(data));
            stmt.setString(2, status);
            stmt.setDouble(3, valor);
            stmt.setString(4, forma);
            stmt.setInt(5, idMatricula);

            stmt.executeUpdate();
            System.out.println("Pagamento cadastrado");
        }
    }

    // Listar todos os pagamentos
    public void listarPagamentos(Connection con) throws SQLException {
        String sql = "SELECT * FROM pagamentos";

        try (PreparedStatement stmt = con.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                System.out.println();
                System.out.println("ID: " + rs.getInt("idpagamento"));
                System.out.println("Data: " + rs.getDate("datapagamento"));
                System.out.println("Status: " + rs.getString("status"));
                System.out.println("Valor: " + rs.getDouble("valor"));
                System.out.println("Forma de pagamento: " + rs.getString("formapagamento"));
                System.out.println("ID da matricula: " + rs.getInt("idmatricula"));
            }
        }
    }

    // Remover um pagamento pelo ID
    public void removerPagamento(Connection con) throws SQLException {
        Scanner input = new Scanner(System.in);

        System.out.print("Digite o ID do pagamento que deseja remover: ");
        int id = Integer.parseInt(input.nextLine());

        String sql = "DELETE FROM pagamentos WHERE idpagamento = ?";

        try (PreparedStatement stmt = con.prepareStatement(sql)) {
            stmt.setInt(1, id);

            int linhas = stmt.executeUpdate();

            if (linhas > 0) {
                System.out.println("Pagamento removido");
            } else {
                System.out.println("Nenhum pagamento encontrado com esse ID.");
            }
        }
    }
}
