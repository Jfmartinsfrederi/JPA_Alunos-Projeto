package pacote.testes;


import pacote.dao.AlunoDao;
import jakarta.persistence.EntityManager;
import pacote.model.Aluno;
import pacote.services.AlterarDadosAlunoService;
import pacote.services.GerenciarAlunoService;
import pacote.services.NotasAlunosService;
import pacote.util.JPAUtil;

import java.math.BigDecimal;
import java.util.Scanner;


public class CadastroAlunos {
    static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        EntityManager em = JPAUtil.getEntityManager();
        AlunoDao alunoDao = new AlunoDao(em);
        GerenciarAlunoService gerenciarAlunoService = new GerenciarAlunoService(alunoDao, em);
        NotasAlunosService notasAlunosService = new NotasAlunosService(alunoDao, em);
        AlterarDadosAlunoService alterarDadosAlunoService = new AlterarDadosAlunoService(alunoDao, em);

        String menu = """
                
                ** Gerenciamento de Alunos **
                1 - Cadastrar aluno
                2 - Excluir aluno
                3 - Alterar aluno
                4 - Buscar aluno pelo nome
                5 - Listar alunos (com status aprovação)
                0 - FIM
                Escolha uma opção:""";

        String submenu = """
                Submenu Alterar Alunos
                1 - Alterar Nome
                2 - Alterar Ra
                3 - Alterar Email
                4 - Alterar Notas
                5 - Alterar Nota 1
                6 - Alterar Nota 2
                7 - Alterar Nota 3
                8 - Alterar Tudo
                """;
        int opcao,opcaoAlteracao;
        String ra, name, email, alt1;
        String v1, v2, v3;


        do {
            System.out.println(menu);

            opcao = Integer.parseInt(scanner.nextLine());


            switch (opcao) {

                case 1:
                    System.out.println("\n--- CADASTRAR ALUNO ---");

                    System.out.print("RA: ");
                    ra = scanner.nextLine();

                    System.out.print("Nome: ");
                    name = scanner.nextLine();

                    System.out.print("Email: ");
                    email = scanner.nextLine();

                    System.out.println("Nota 1:");
                    v1 = scanner.nextLine();

                    System.out.println("Nota 2:");
                    v2 = scanner.nextLine();

                    System.out.println("Nota 3:");
                    v3 = scanner.nextLine();


                    gerenciarAlunoService.cadastrarAluno(new Aluno(name, ra, email,
                            new BigDecimal(v1), new BigDecimal(v2), new BigDecimal(v3)));


                    break;

                case 2:
                    try {
                        System.out.println("\n--- EXCLUIR ALUNO ---");

                        System.out.println("Digite o nome do aluno:");
                        name = scanner.nextLine();
                        gerenciarAlunoService.excluirAlunoByName(name);
                    } catch (Exception e) {
                        System.out.println(e);
                    }


                    break;

                case 3:
                    System.out.println("\n--- ALTERAR ALUNO ---");
                    System.out.print("Digite o Nome: ");
                    name = scanner.nextLine();
                    System.out.println(submenu);
                    opcaoAlteracao = Integer.parseInt(scanner.nextLine());


                    try {
                        switch (opcaoAlteracao) {
                            case 1:
                                System.out.println(notasAlunosService.findAlunoByName(name));
                                System.out.println("Novo Nome:");
                                alt1 = scanner.nextLine();
                                alterarDadosAlunoService.alterarNome(name, alt1);
                                break;
                            case 2:
                                System.out.println(notasAlunosService.findAlunoByName(name));
                                System.out.println("Novo Ra:");
                                alt1 = scanner.nextLine();
                                alterarDadosAlunoService.alterarRa(name, alt1);
                                break;
                            case 3:
                                System.out.println(notasAlunosService.findAlunoByName(name));
                                System.out.println("Novo Email:");
                                alt1 = scanner.nextLine();
                                alterarDadosAlunoService.alterarEmail(name, alt1);
                                break;
                            case 4:
                                System.out.println(notasAlunosService.findAlunoByName(name));
                                System.out.println("Digite a Nota 1:");
                                v1 = scanner.nextLine();
                                alterarDadosAlunoService.alterarNota1(name, v1);
                                System.out.println("Digite a Nota 2:");
                                v2 = scanner.nextLine();
                                alterarDadosAlunoService.alterarNota2(name, v2);
                                System.out.println("Digite a Nota 3:");
                                v3 = scanner.nextLine();
                                alterarDadosAlunoService.alterarNota3(name, v3);
                                break;
                            case 5:
                                System.out.println(notasAlunosService.findAlunoByName(name));
                                System.out.println("Digite a Nota 1:");
                                v1 = scanner.nextLine();
                                alterarDadosAlunoService.alterarNota1(name, v1);
                                break;
                            case 6:
                                System.out.println(notasAlunosService.findAlunoByName(name));
                                System.out.println("Digite a Nota 2:");
                                v2 = scanner.nextLine();
                                alterarDadosAlunoService.alterarNota2(name, v2);
                                break;
                            case 7:
                                System.out.println(notasAlunosService.findAlunoByName(name));
                                System.out.println("Digite a Nota 3:");
                                v3 = scanner.nextLine();
                                alterarDadosAlunoService.alterarNota3(name, v3);
                                break;
                            case 8:
                                System.out.println(notasAlunosService.findAlunoByName(name));
                                System.out.println("Novo Nome:");
                                alt1 = scanner.nextLine();
                                alterarDadosAlunoService.alterarNome(name, alt1);
                                System.out.println("Novo Ra:");
                                ra = scanner.nextLine();
                                alterarDadosAlunoService.alterarRa(alt1, ra);
                                System.out.println("Novo Email:");
                                email = scanner.nextLine();
                                alterarDadosAlunoService.alterarEmail(alt1, email);
                                System.out.println("Digite a Nota 1:");
                                v1 = scanner.nextLine();
                                alterarDadosAlunoService.alterarNota1(alt1, v1);
                                System.out.println("Digite a Nota 2:");
                                v2 = scanner.nextLine();
                                alterarDadosAlunoService.alterarNota2(alt1, v2);
                                System.out.println("Digite a Nota 3:");
                                v3 = scanner.nextLine();
                                alterarDadosAlunoService.alterarNota3(alt1, v3);
                                break;
                            default:
                                System.out.println("\nOpção inválida!");

                        }
                    } catch (Exception e) {
                        System.out.println(e);
                    }


                    break;

                case 4:
                    try {
                        System.out.println("\n--- BUSCAR ALUNO ---");

                        System.out.print("Nome: ");
                        name = scanner.nextLine();

                        System.out.println(notasAlunosService.findAlunoByName(name));
                    } catch (Exception e) {
                        System.out.println(e);
                    }
                    break;

                case 5:
                    System.out.println("\n--- LISTA DE ALUNOS ---");

                    notasAlunosService.resultadoAlunos().forEach(System.out::println);

                    break;

                case 0:
                    System.out.println("\nEncerrando...");
                    break;

                default:
                    System.out.println("\nOpção inválida!");
            }

        } while (opcao != 0);

        em.close();
        scanner.close();


    }
}

