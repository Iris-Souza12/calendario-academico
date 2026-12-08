package br.com.calendario;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

public class BancoDados {

    public static void criarTabelas() {

        String professores = """
            CREATE TABLE IF NOT EXISTS professores (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                nome VARCHAR(100) NOT NULL,
                email VARCHAR(150)
            )
            """;

        String disciplinas = """
            CREATE TABLE IF NOT EXISTS disciplinas (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                nome VARCHAR(100) NOT NULL,
                professor_id INTEGER,
                FOREIGN KEY (professor_id)
                    REFERENCES professores(id)
            )
            """;

        String atividades = """
            CREATE TABLE IF NOT EXISTS atividades (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                titulo VARCHAR(150) NOT NULL,
                tipo VARCHAR(30) NOT NULL,
                data_entrega DATE NOT NULL,
                disciplina_id INTEGER NOT NULL,
                FOREIGN KEY (disciplina_id)
                    REFERENCES disciplinas(id)
            )
            """;

        try (Connection conexao = Conexao.conectar();
             Statement stmt = conexao.createStatement()) {

            stmt.execute(professores);
            stmt.execute(disciplinas);
            stmt.execute(atividades);

            System.out.println("Tabelas criadas com sucesso!");

        } catch (SQLException e) {
            System.out.println("Erro ao criar tabelas: " + e.getMessage());
        }
    }
}
