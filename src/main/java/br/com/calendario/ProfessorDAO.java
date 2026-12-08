package br.com.calendario;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class ProfessorDAO {

    public void cadastrar(String nome, String email) {

        String sql = "INSERT INTO professores (nome, email) VALUES (?, ?)";

        try (Connection conexao = Conexao.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {

            stmt.setString(1, nome);
            stmt.setString(2, email);

            stmt.executeUpdate();

            System.out.println("Professor cadastrado com sucesso!");

        } catch (SQLException e) {
            System.out.println("Erro ao cadastrar professor: " + e.getMessage());
        }
    }

    public void listar() {

        String sql = "SELECT * FROM professores";

        try (Connection conexao = Conexao.conectar();
             Statement stmt = conexao.createStatement();
             ResultSet resultado = stmt.executeQuery(sql)) {

            System.out.println("\n--- LISTA DE PROFESSORES ---");

            while (resultado.next()) {
                System.out.println(
                    "ID: " + resultado.getInt("id") +
                    " | Nome: " + resultado.getString("nome") +
                    " | Email: " + resultado.getString("email")
                );
            }

        } catch (SQLException e) {
            System.out.println("Erro ao listar professores: " + e.getMessage());
        }
    }
    public void editar(int id, String novoNome, String novoEmail) {

    String sql = "UPDATE professores SET nome = ?, email = ? WHERE id = ?";

    try (Connection conexao = Conexao.conectar();
         PreparedStatement comando = conexao.prepareStatement(sql)) {

        comando.setString(1, novoNome);
        comando.setString(2, novoEmail);
        comando.setInt(3, id);

        int linhasAlteradas = comando.executeUpdate();

        if (linhasAlteradas > 0) {
            System.out.println("Professor atualizado com sucesso!");
        } else {
            System.out.println("Professor não encontrado!");
        }

    } catch (SQLException e) {
        System.out.println("Erro ao editar professor: " + e.getMessage());
    }
}
}
