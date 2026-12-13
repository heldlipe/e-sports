package br.edu.ifba.esports.app;

import br.edu.ifba.esports.datastructures.No;
import br.edu.ifba.esports.model.Equipe;
import br.edu.ifba.esports.model.Jogador;
import br.edu.ifba.esports.service.GerenciadorCampeonato;

import java.util.Scanner;

public class MainApp {
    private static GerenciadorCampeonato sistema = new GerenciadorCampeonato();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        carregarDadosDeExemplo();

        int opcao = -1;
        while (opcao != 0) {
            exibirMenu();
            System.out.print("Escolha uma opção: ");
            try {
                opcao = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Opção inválida! Digite um número.");
                continue;
            }

            switch (opcao) {
                case 1 -> cadastrarEquipe();
                case 2 -> cadastrarJogador();
                case 3 -> associarJogadorEquipe();
                case 4 -> removerJogadorEquipe();
                case 5 -> alterarStatusJogador();
                case 6 -> realizarSubstituicao();
                case 7 -> registrarEstatistica();
                case 8 -> consultarJogadoresEquipe();
                case 9 -> pesquisarJogador();
                case 10 -> listarOrdenadoPorEstatistica();
                case 11 -> consultarHistoricoJogador();
                case 12 -> consultarHistoricoEquipe();
                case 13 -> listarTodasEquipesEJogadores();
                case 0 -> System.out.println("\nEncerrando o sistema de Campeonato e-Sports. Bons estudos!");
                default -> System.out.println("Opção inválida! Tente novamente.");
            }
        }
    }

    private static void exibirMenu() {
        System.out.println("\n=======================================================");
        System.out.println("   SISTEMA DE GERENCIAMENTO DE E-SPORTS (ED MANUAL)");
        System.out.println("=======================================================");
        System.out.println(" 1. Cadastrar Equipe [Req 1]");
        System.out.println(" 2. Cadastrar Jogador [Req 2]");
        System.out.println(" 3. Associar Jogador a Equipe (Titular/Reserva) [Req 3, 4]");
        System.out.println(" 4. Remover Jogador de Equipe [Req 5]");
        System.out.println(" 5. Definir Status de Jogador (Titular <-> Reserva) [Req 6]");
        System.out.println(" 6. Realizar Substituição (Usando Fila de Reservas) [Req 7]");
        System.out.println(" 7. Registrar Partida e Estatísticas [Req 9, 10]");
        System.out.println(" 8. Consultar Jogadores de uma Equipe [Req 11]");
        System.out.println(" 9. Pesquisar Jogador (ID ou Nome/Nick) [Req 12]");
        System.out.println("10. Ranking de Jogadores (Ordenação MergeSort) [Req 13]");
        System.out.println("11. Consultar Histórico de um Jogador (Pilha) [Req 8, 14]");
        System.out.println("12. Consultar Histórico de uma Equipe (Pilha) [Req 8]");
        System.out.println("13. Listar Geral (Equipes e Jogadores)");
        System.out.println(" 0. Sair");
        System.out.println("=======================================================");
    }

    private static void cadastrarEquipe() {
        System.out.println("\n--- Cadastrar Nova Equipe ---");
        System.out.print("ID da Equipe (ex: 1): ");
        int id = Integer.parseInt(scanner.nextLine());
        System.out.print("Nome da Equipe (ex: Loud Esports): ");
        String nome = scanner.nextLine();
        System.out.print("TAG da Equipe (ex: LOUD): ");
        String tag = scanner.nextLine();
        System.out.print("Limite Máximo de Jogadores (ex: 3): ");
        int max = Integer.parseInt(scanner.nextLine());

        sistema.cadastrarEquipe(id, nome, tag, max);
    }

    private static void cadastrarJogador() {
        System.out.println("\n--- Cadastrar Novo Jogador ---");
        System.out.print("ID do Jogador (ex: 101): ");
        int id = Integer.parseInt(scanner.nextLine());
        System.out.print("Nome Completo: ");
        String nome = scanner.nextLine();
        System.out.print("Nickname (ex: aspas): ");
        String nick = scanner.nextLine();
        System.out.print("Posição de Perfil (ex: Duelista / Atacante): ");
        String pos = scanner.nextLine();

        sistema.cadastrarJogador(id, nome, nick, pos);
    }

    private static void associarJogadorEquipe() {
        System.out.println("\n--- Associar Jogador à Equipe ---");
        System.out.print("ID do Jogador: ");
        int idJ = Integer.parseInt(scanner.nextLine());
        System.out.print("ID da Equipe: ");
        int idE = Integer.parseInt(scanner.nextLine());
        System.out.print("Entrará como Titular? (s/n): ");
        boolean titular = scanner.nextLine().equalsIgnoreCase("s");

        sistema.adicionarJogadorEquipe(idJ, idE, titular);
    }

    private static void removerJogadorEquipe() {
        System.out.println("\n--- Remover Jogador de Equipe ---");
        System.out.print("ID do Jogador: ");
        int idJ = Integer.parseInt(scanner.nextLine());

        sistema.removerJogadorEquipe(idJ);
    }

    private static void alterarStatusJogador() {
        System.out.println("\n--- Alterar Status de Jogador ---");
        System.out.print("ID do Jogador: ");
        int idJ = Integer.parseInt(scanner.nextLine());
        System.out.print("Novo Status será TITULAR? (s = Titular / n = Reserva): ");
        boolean titular = scanner.nextLine().equalsIgnoreCase("s");

        sistema.alterarStatusJogador(idJ, titular);
    }

    private static void realizarSubstituicao() {
        System.out.println("\n--- Substituição em Jogo ---");
        System.out.print("ID da Equipe: ");
        int idE = Integer.parseInt(scanner.nextLine());
        System.out.print("ID do Titular que irá SAIR: ");
        int idT = Integer.parseInt(scanner.nextLine());

        sistema.realizarSubstituicao(idT, idE);
    }

    private static void registrarEstatistica() {
        System.out.println("\n--- Registrar Partida/Estatística ---");
        System.out.print("ID do Jogador: ");
        int idJ = Integer.parseInt(scanner.nextLine());
        System.out.print("Abates (Gols/Kills) nesta partida: ");
        int abates = Integer.parseInt(scanner.nextLine());
        System.out.print("Assistências nesta partida: ");
        int ass = Integer.parseInt(scanner.nextLine());
        System.out.print("Foi MVP da partida? (s/n): ");
        boolean mvp = scanner.nextLine().equalsIgnoreCase("s");

        sistema.registrarEstatisticaJogador(idJ, abates, ass, mvp);
    }

    private static void consultarJogadoresEquipe() {
        System.out.print("ID da Equipe para consulta: ");
        int idE = Integer.parseInt(scanner.nextLine());
        sistema.consultarJogadoresEquipe(idE);
    }

    private static void pesquisarJogador() {
        System.out.println("\n--- Pesquisar Jogador ---");
        System.out.println("1. Buscar por ID");
        System.out.println("2. Buscar por Nome ou Nickname");
        System.out.print("Opção: ");
        int op = Integer.parseInt(scanner.nextLine());

        if (op == 1) {
            System.out.print("Digite o ID: ");
            int id = Integer.parseInt(scanner.nextLine());
            Jogador j = sistema.buscarJogadorPorId(id);
            if (j != null) {
                System.out.println("Encontrado: " + j.toString());
            } else {
                System.out.println("Jogador ID " + id + " não encontrado.");
            }
        } else if (op == 2) {
            System.out.print("Digite o Nome ou Nickname: ");
            String termo = scanner.nextLine();
            sistema.pesquisarJogadorPorNomeOuNickname(termo);
        } else {
            System.out.println("Opção inválida.");
        }
    }

    private static void listarOrdenadoPorEstatistica() {
        System.out.println("\n--- Ranking de Jogadores (MergeSort) ---");
        System.out.println("Escolha o critério de ordenação:");
        System.out.println("1. Pontuação Total (Calculada)");
        System.out.println("2. Abates (Kills/Gols)");
        System.out.println("3. Assistências");
        System.out.println("4. MVPs");
        System.out.println("5. Partidas Disputadas");
        System.out.print("Critério: ");
        int crit = Integer.parseInt(scanner.nextLine());

        sistema.listarJogadoresOrdenadosPorEstatistica(crit);
    }

    private static void consultarHistoricoJogador() {
        System.out.print("ID do Jogador para consultar Histórico: ");
        int idJ = Integer.parseInt(scanner.nextLine());
        sistema.consultarHistoricoJogador(idJ);
    }

    private static void consultarHistoricoEquipe() {
        System.out.print("ID da Equipe para consultar Histórico: ");
        int idE = Integer.parseInt(scanner.nextLine());
        sistema.consultarHistoricoEquipe(idE);
    }

    private static void listarTodasEquipesEJogadores() {
        System.out.println("\n=== LISTA DE TODAS AS EQUIPES CADASTRADAS ===");
        No<Equipe> eq = sistema.getEquipes().getPrimeiroNo();
        if (eq == null) System.out.println("Nenhuma equipe cadastrada.");
        while (eq != null) {
            System.out.println(eq.getDado().toString());
            eq = eq.getProximo();
        }

        System.out.println("\n=== LISTA DE TODOS OS JOGADORES CADASTRADOS ===");
        No<Jogador> jog = sistema.getJogadores().getPrimeiroNo();
        if (jog == null) System.out.println("Nenhum jogador cadastrado.");
        while (jog != null) {
            System.out.println(jog.getDado().toString());
            jog = jog.getProximo();
        }
    }

    private static void carregarDadosDeExemplo() {
        System.out.println(">> Inicializando sistema com dados de teste...");
        sistema.cadastrarEquipe(1, "Loud Esports", "LOUD", 3);
        sistema.cadastrarEquipe(2, "Furia Esports", "FUR", 3);

        sistema.cadastrarJogador(101, "Erick Santos", "aspas", "Duelista");
        sistema.cadastrarJogador(102, "Felipe Andrade", "Less", "Controlador");
        sistema.cadastrarJogador(103, "Matias Delipetro", "Saadhak", "Iniciador");
        sistema.cadastrarJogador(104, "Gabriel Seta", "qck", "Sentinela");
        sistema.cadastrarJogador(105, "Kassyo Santos", "cauanzin", "Iniciador");

        sistema.adicionarJogadorEquipe(101, 1, true);
        sistema.adicionarJogadorEquipe(102, 1, true);
        sistema.adicionarJogadorEquipe(103, 1, false);
        sistema.adicionarJogadorEquipe(104, 2, true);
        sistema.adicionarJogadorEquipe(105, 2, false);

        sistema.registrarEstatisticaJogador(101, 25, 5, true);
        sistema.registrarEstatisticaJogador(102, 18, 12, false);
        sistema.registrarEstatisticaJogador(103, 10, 20, false);
        sistema.registrarEstatisticaJogador(104, 30, 2, true);
        System.out.println(">> Dados de teste carregados com sucesso!\n");
    }
}
