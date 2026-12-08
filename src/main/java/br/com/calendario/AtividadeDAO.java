package br.com.calendario;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class AtividadeDAO {

    public void cadastrar(String titulo, String tipo,
                          String dataEntrega, int disciplinaId) {

        String sql = """
            INSERT INTO atividades
            (titulo, tipo, data_entrega, disciplina_id)
            VALUES (?, ?, ?, ?)
            """;

        try (Connection conexao = Conexao.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {

            stmt.setString(1, titulo);
            stmt.setString(2, tipo);
            stmt.setString(3, dataEntrega);
            stmt.setInt(4, disciplinaId);

            stmt.executeUpdate();

            System.out.println("Atividade cadastrada com sucesso!");

        } catch (SQLException e) {
            System.out.println("Erro ao cadastrar atividade: " + e.getMessage());
        }
    }

    public void listar() {

        String sql = """
            SELECT a.id, a.titulo, a.tipo,
                   a.data_entrega, d.nome AS disciplina
            FROM atividades a
            JOIN disciplinas d ON a.disciplina_id = d.id
            ORDER BY a.data_entrega
            """;

        try (Connection conexao = Conexao.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql);
             ResultSet resultado = stmt.executeQuery()) {

            System.out.println("\n--- LISTA DE ATIVIDADES ---");

            while (resultado.next()) {

                System.out.println(
                    "ID: " + resultado.getInt("id") +
                    " | Título: " + resultado.getString("titulo") +
                    " | Tipo: " + resultado.getString("tipo") +
                    " | Entrega: " + resultado.getString("data_entrega") +
                    " | Disciplina: " + resultado.getString("disciplina")
                );
            }

        } catch (SQLException e) {
            System.out.println("Erro ao listar atividades: " + e.getMessage());
        }
    }

public void listarPorDisciplina(int disciplinaId) {

    String sql = """
        SELECT a.id, a.titulo, a.tipo, a.data_entrega,
               d.nome AS disciplina
        FROM atividades a
        JOIN disciplinas d ON a.disciplina_id = d.id
        WHERE a.disciplina_id = ?
        ORDER BY a.data_entrega
        """;

    try (Connection conexao = Conexao.conectar();
         PreparedStatement comando = conexao.prepareStatement(sql)) {

        comando.setInt(1, disciplinaId);

        try (ResultSet resultado = comando.executeQuery()) {

            boolean encontrou = false;

            while (resultado.next()) {
                encontrou = true;

                System.out.println(
                    "ID: " + resultado.getInt("id") +
                    " | Título: " + resultado.getString("titulo") +
                    " | Tipo: " + resultado.getString("tipo") +
                    " | Entrega: " + resultado.getString("data_entrega") +
                    " | Disciplina: " + resultado.getString("disciplina")
                );
            }

            if (!encontrou) {
                System.out.println("Nenhuma atividade encontrada para essa disciplina.");
            }
        }

    } catch (SQLException e) {
        System.out.println("Erro ao consultar atividades: " + e.getMessage());
    }
}

}
