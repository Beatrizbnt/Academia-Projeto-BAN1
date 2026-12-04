
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ConsultasController {

    //JOIN entre Alunos e Matriculas
    public void consultarAlunosMatriculas(Connection con) throws SQLException {

        String sql = """
            SELECT a.cpf, a.nomecompleto,
                   m.idmatricula, m.dataexpiracao,
                   m.situacaoatual
            FROM alunos a
            INNER JOIN matriculas m
            ON a.cpf = m.cpfaluno
            ORDER BY a.nomecompleto
        """;

        PreparedStatement stmt = con.prepareStatement(sql);
        ResultSet rs = stmt.executeQuery();

        System.out.println("\nAlunos e Matrículas");

        while (rs.next()) {
            System.out.println();
            System.out.println("CPF: " + rs.getString("cpf"));
            System.out.println("Nome: " + rs.getString("nomecompleto"));
            System.out.println("ID Matricula: " + rs.getInt("idmatricula"));
            System.out.println("Data de expiracao: " + rs.getDate("dataexpiracao"));
            System.out.println("Situacao: " + rs.getString("situacaoatual"));
        }

        rs.close();
        stmt.close();
    }

    // faturamento mensal acima da media
    public void consultarFaturamentoMensal(Connection con) throws SQLException {

        String sql = """
            SELECT
                EXTRACT(YEAR FROM datapagamento) AS ano,
                EXTRACT(MONTH FROM datapagamento) AS mes,
                SUM(valor) AS faturamento
            FROM pagamentos
            WHERE status = 'Pago'
            GROUP BY
                EXTRACT(YEAR FROM datapagamento),
                EXTRACT(MONTH FROM datapagamento)
            HAVING SUM(valor) > (
                SELECT AVG(faturamento_mensal)
                FROM (
                    SELECT SUM(valor) AS faturamento_mensal
                    FROM pagamentos
                    WHERE status = 'Pago'
                    GROUP BY
                        EXTRACT(YEAR FROM datapagamento),
                        EXTRACT(MONTH FROM datapagamento)
                ) AS media
            )
            ORDER BY ano, mes
        """;

        PreparedStatement stmt = con.prepareStatement(sql);
        ResultSet rs = stmt.executeQuery();

        System.out.println("\nFaturamento mensal acima da média");

        while (rs.next()) {
            System.out.println();
            System.out.println("Ano: " + rs.getInt("ano"));
            System.out.println("Mes: " + rs.getInt("mes"));
            System.out.println("Faturamento: R$ " + rs.getBigDecimal("faturamento"));
        }

        rs.close();
        stmt.close();
    }
}
