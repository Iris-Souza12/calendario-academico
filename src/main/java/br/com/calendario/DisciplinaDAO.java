package br.com.calendario;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class DisciplinaDAO {

    public void cadastrar(String nome, int professorId) {

        String sql = "INSERT INTO disciplinas (nome, professor_id) VALUES (?, ?)";

        try (Connection conexao = Conexao.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {

            stmt.setString(1, nome);
            stmt.setInt(2, professorId);

            stmt.executeUpdate();

            System.out.println("Disciplina cadastrada com sucesso!");

        } catch (SQLException e) {
            System.out.println("Erro ao cadastrar disciplina: " + e.getMessage());
        }
    }

    public void listar() {

        String sql = """
            SELECT d.id, d.nome, p.nome AS professor
            FROM disciplinas d
            LEFT JOIN professores p ON d.professor_id = p.id
            """;

        try (Connection conexao = Conexao.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql);
             ResultSet resultado = stmt.executeQuery()) {

            System.out.println("\n--- LISTA DE DISCIPLINAS ---");

            while (resultado.next()) {
                System.out.println(
                    "ID: " + resultado.getInt("id") +
                    " | Disciplina: " + resultado.getString("nome") +
                    " | Professor: " + resultado.getString("professor")
                );
            }

        } catch (SQLException e) {
            System.out.println("Erro ao listar disciplinas: " + e.getMessage());
        }
    }
}
