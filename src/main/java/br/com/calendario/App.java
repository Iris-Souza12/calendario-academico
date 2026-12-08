package br.com.calendario;

import java.util.Scanner;

public class App {

    public static void main(String[] args) {

        BancoDados.criarTabelas();

        Scanner teclado = new Scanner(System.in);
        int opcao;

        do {
            System.out.println("\n===== CALENDÁRIO ACADÊMICO =====");
            System.out.println("1 - Cadastrar professor");
            System.out.println("2 - Listar professores");
            System.out.println("3 - Cadastrar disciplina");
            System.out.println("4 - Listar disciplinas");
            System.out.println("5 - Cadastrar atividade");
            System.out.println("6 - Listar atividades");
            System.out.println("7 - Editar professor");
            System.out.println("8 - Consultar atividades por disciplina");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");

            if (teclado.hasNextInt()) {
                opcao = teclado.nextInt();
                teclado.nextLine();
            } else {
                System.out.println("Digite um número válido!");
                teclado.nextLine();
                opcao = -1;
            }

            switch (opcao) {
                case 0:
                    System.out.println("Encerrando o programa...");
                    break;

                
            case 1:
                System.out.print("Digite o nome do professor: ");
                String nome = teclado.nextLine();

                System.out.print("Digite o email do professor: ");
                String email = teclado.nextLine();

                ProfessorDAO professorDAO = new ProfessorDAO();
                professorDAO.cadastrar(nome, email);
                break;

            case 2:
                ProfessorDAO consultaProfessor = new ProfessorDAO();
                consultaProfessor.listar();
                break;
            case 3:
                System.out.print("Digite o nome da disciplina: ");
                String nomeDisciplina = teclado.nextLine();

                System.out.println("\nProfessores cadastrados:");
                ProfessorDAO professores = new ProfessorDAO();
                professores.listar();

                System.out.print("Digite o ID do professor: ");
                int idProfessor = Integer.parseInt(teclado.nextLine());

                DisciplinaDAO disciplinaDAO = new DisciplinaDAO();
                disciplinaDAO.cadastrar(nomeDisciplina, idProfessor);

                break;
            case 4:
                DisciplinaDAO consultaDisciplina = new DisciplinaDAO();
                consultaDisciplina.listar();
                break;
            case 5:
                System.out.print("Digite o título da atividade: ");
                String titulo = teclado.nextLine();

                System.out.print("Digite o tipo (Prova, Trabalho, Exercício): ");
                String tipo = teclado.nextLine();

                System.out.print("Digite a data de entrega (AAAA-MM-DD): ");
                String dataEntrega = teclado.nextLine();

                System.out.println("\nDisciplinas cadastradas:");
                DisciplinaDAO disciplinas = new DisciplinaDAO();
                disciplinas.listar();

                System.out.print("Digite o ID da disciplina: ");
                int idDisciplina = Integer.parseInt(teclado.nextLine());

                AtividadeDAO atividadeDAO = new AtividadeDAO();
                atividadeDAO.cadastrar(titulo, tipo, dataEntrega, idDisciplina);

                break;
            case 6:
                AtividadeDAO consultaAtividade = new AtividadeDAO();
                consultaAtividade.listar();
                break;
            case 7:
                System.out.println("\n--- EDITAR PROFESSOR ---");

                ProfessorDAO professorEdicao = new ProfessorDAO();
                professorEdicao.listar();

                System.out.print("Digite o ID do professor que deseja editar: ");
                int idEditar = Integer.parseInt(teclado.nextLine());

                System.out.print("Digite o novo nome: ");
                String novoNome = teclado.nextLine();

                System.out.print("Digite o novo email: ");
                String novoEmail = teclado.nextLine();

                professorEdicao.editar(idEditar, novoNome, novoEmail);
                break;
            case 8:
                System.out.println("\n--- CONSULTAR ATIVIDADES POR DISCIPLINA ---");

                System.out.println("\nDisciplinas cadastradas:");
                DisciplinaDAO consultaDisciplinas = new DisciplinaDAO();
                consultaDisciplinas.listar();

                System.out.print("Digite o ID da disciplina: ");
                int idConsulta = Integer.parseInt(teclado.nextLine());

                System.out.println("\n--- ATIVIDADES ENCONTRADAS ---");

                AtividadeDAO consultaAtividades = new AtividadeDAO();
                consultaAtividades.listarPorDisciplina(idConsulta);
                break;


                default:
                    System.out.println("Opção inválida!");
            }

        } while (opcao != 0);

        teclado.close();
    }
}
