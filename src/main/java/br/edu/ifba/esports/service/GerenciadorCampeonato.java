package br.edu.ifba.esports.service;

import br.edu.ifba.esports.datastructures.ListaEncadeada;
import br.edu.ifba.esports.datastructures.No;
import br.edu.ifba.esports.datastructures.PilhaEncadeada;
import br.edu.ifba.esports.model.Estatistica;
import br.edu.ifba.esports.model.Equipe;
import br.edu.ifba.esports.model.Jogador;
import br.edu.ifba.esports.model.RegistroHistorico;

public class GerenciadorCampeonato {
    private ListaEncadeada<Equipe> equipes;
    private ListaEncadeada<Jogador> jogadores;
    private PilhaEncadeada<RegistroHistorico> historicoGlobal;

    public GerenciadorCampeonato() {
        this.equipes = new ListaEncadeada<>();
        this.jogadores = new ListaEncadeada<>();
        this.historicoGlobal = new PilhaEncadeada<>();
    }

    public boolean cadastrarEquipe(int id, String nome, String tag, int maxJogadores) {
        if (buscarEquipePorId(id) != null) {
            System.out.println("ERRO: Já existe uma equipe cadastrada com o ID " + id);
            return false;
        }
        Equipe nova = new Equipe(id, nome, tag, maxJogadores);
        equipes.adicionar(nova);
        System.out.println("SUCESSO: Equipe '" + nome + "' [" + tag + "] cadastrada com sucesso!");
        return true;
    }

    public boolean cadastrarJogador(int id, String nome, String nickname, String posicao) {
        if (buscarJogadorPorId(id) != null) {
            System.out.println("ERRO: Já existe um jogador cadastrado com o ID " + id);
            return false;
        }
        Jogador novo = new Jogador(id, nome, nickname, posicao);
        jogadores.adicionar(novo);
        System.out.println("SUCESSO: Jogador '" + nome + "' ('" + nickname + "') cadastrado com sucesso!");
        return true;
    }

    public boolean adicionarJogadorEquipe(int idJogador, int idEquipe, boolean comoTitular) {
        Jogador jogador = buscarJogadorPorId(idJogador);
        if (jogador == null) {
            System.out.println("ERRO: Jogador ID " + idJogador + " não encontrado.");
            return false;
        }

        if (jogador.getEquipeAtual() != null) {
            System.out.println("ERRO: O jogador " + jogador.getNome() + " já pertence à equipe " + jogador.getEquipeAtual().getNome() + ".");
            return false;
        }

        Equipe equipe = buscarEquipePorId(idEquipe);
        if (equipe == null) {
            System.out.println("ERRO: Equipe ID " + idEquipe + " não encontrada.");
            return false;
        }

        if (equipe.estaCheia()) {
            System.out.println("ERRO: A equipe " + equipe.getNome() + " atingiu o limite máximo de " + equipe.getMaxJogadores() + " jogadores.");
            return false;
        }

        jogador.setEquipeAtual(equipe);
        jogador.setTitular(comoTitular);
        equipe.getJogadores().adicionar(jogador);

        if (!comoTitular) {
            equipe.getFilaReservas().enfileirar(jogador);
        }

        RegistroHistorico registro = new RegistroHistorico(
                obterDataHoraAtual(),
                "Jogador adicionado como " + (comoTitular ? "TITULAR" : "RESERVA"),
                RegistroHistorico.TipoAlteracao.ENTRADA_EQUIPE,
                jogador.getNickname(),
                equipe.getNome()
        );

        equipe.registrarHistorico(registro);
        jogador.adicionarHistorico(registro);
        historicoGlobal.push(registro);

        System.out.println("SUCESSO: Jogador " + jogador.getNickname() + " adicionado à equipe " + equipe.getNome() + ".");
        return true;
    }

    public boolean removerJogadorEquipe(int idJogador) {
        Jogador jogador = buscarJogadorPorId(idJogador);
        if (jogador == null || jogador.getEquipeAtual() == null) {
            System.out.println("ERRO: Jogador não encontrado ou não está em nenhuma equipe.");
            return false;
        }

        Equipe equipe = jogador.getEquipeAtual();
        equipe.getJogadores().remover(jogador);

        if (!jogador.isTitular()) {
            equipe.getFilaReservas().removerEspecifico(jogador);
        }

        jogador.setEquipeAtual(null);
        jogador.setTitular(false);

        RegistroHistorico registro = new RegistroHistorico(
                obterDataHoraAtual(),
                "Jogador removido da equipe",
                RegistroHistorico.TipoAlteracao.SAIDA_EQUIPE,
                jogador.getNickname(),
                equipe.getNome()
        );

        equipe.registrarHistorico(registro);
        jogador.adicionarHistorico(registro);
        historicoGlobal.push(registro);

        System.out.println("SUCESSO: Jogador " + jogador.getNickname() + " removido da equipe " + equipe.getNome() + ".");
        return true;
    }

    public boolean alterarStatusJogador(int idJogador, boolean novoStatusTitular) {
        Jogador jogador = buscarJogadorPorId(idJogador);
        if (jogador == null || jogador.getEquipeAtual() == null) {
            System.out.println("ERRO: Jogador não encontrado ou não associado a uma equipe.");
            return false;
        }

        if (jogador.isTitular() == novoStatusTitular) {
            System.out.println("AVISO: O jogador já possui este status.");
            return true;
        }

        Equipe equipe = jogador.getEquipeAtual();
        jogador.setTitular(novoStatusTitular);

        if (novoStatusTitular) {
            equipe.getFilaReservas().removerEspecifico(jogador);
        } else {
            equipe.getFilaReservas().enfileirar(jogador);
        }

        RegistroHistorico.TipoAlteracao tipo = novoStatusTitular ? 
                RegistroHistorico.TipoAlteracao.MUDANCA_TITULAR : RegistroHistorico.TipoAlteracao.MUDANCA_RESERVA;

        RegistroHistorico registro = new RegistroHistorico(
                obterDataHoraAtual(),
                "Status alterado para " + (novoStatusTitular ? "TITULAR" : "RESERVA"),
                tipo,
                jogador.getNickname(),
                equipe.getNome()
        );

        equipe.registrarHistorico(registro);
        jogador.adicionarHistorico(registro);
        historicoGlobal.push(registro);

        System.out.println("SUCESSO: Status do jogador " + jogador.getNickname() + " alterado para " + (novoStatusTitular ? "TITULAR" : "RESERVA"));
        return true;
    }

    public boolean realizarSubstituicao(int idTitularSaindo, int idEquipe) {
        Equipe equipe = buscarEquipePorId(idEquipe);
        if (equipe == null) {
            System.out.println("ERRO: Equipe não encontrada.");
            return false;
        }

        Jogador titularSaindo = buscarJogadorPorId(idTitularSaindo);
        if (titularSaindo == null || titularSaindo.getEquipeAtual() != equipe || !titularSaindo.isTitular()) {
            System.out.println("ERRO: O jogador informado não é um titular válido desta equipe.");
            return false;
        }

        Jogador reservaEntrando = equipe.getFilaReservas().desenfileirar();
        if (reservaEntrando == null) {
            System.out.println("ERRO: Não há jogadores reservas na fila de espera para substituição.");
            return false;
        }

        titularSaindo.setTitular(false);
        equipe.getFilaReservas().enfileirar(titularSaindo);

        reservaEntrando.setTitular(true);

        RegistroHistorico registro = new RegistroHistorico(
                obterDataHoraAtual(),
                "Substituição: Saiu " + titularSaindo.getNickname() + " (Titular), Entrou " + reservaEntrando.getNickname() + " (Reserva da Fila)",
                RegistroHistorico.TipoAlteracao.SUBSTITUICAO,
                titularSaindo.getNickname() + " / " + reservaEntrando.getNickname(),
                equipe.getNome()
        );

        equipe.registrarHistorico(registro);
        titularSaindo.adicionarHistorico(registro);
        reservaEntrando.adicionarHistorico(registro);
        historicoGlobal.push(registro);

        System.out.println("SUCESSO: Substituição realizada! Saiu " + titularSaindo.getNickname() + " e Entrou " + reservaEntrando.getNickname() + ".");
        return true;
    }

    public boolean registrarEstatisticaJogador(int idJogador, int abates, int assistencias, boolean foiMvp) {
        Jogador jogador = buscarJogadorPorId(idJogador);
        if (jogador == null) {
            System.out.println("ERRO: Jogador não encontrado.");
            return false;
        }

        jogador.getEstatistica().registrarPartida(abates, assistencias, foiMvp);
        System.out.println("SUCESSO: Estatísticas atualizadas para " + jogador.getNickname() + "!");
        return true;
    }

    public void consultarJogadoresEquipe(int idEquipe) {
        Equipe equipe = buscarEquipePorId(idEquipe);
        if (equipe == null) {
            System.out.println("ERRO: Equipe não encontrada.");
            return;
        }

        System.out.println("\n=== JOGADORES DA EQUIPE: " + equipe.getNome() + " [" + equipe.getTag() + "] ===");
        No<Jogador> atual = equipe.getJogadores().getPrimeiroNo();
        if (atual == null) {
            System.out.println("Nenhum jogador cadastrado nesta equipe.");
            return;
        }

        while (atual != null) {
            System.out.println(" - " + atual.getDado().toString());
            atual = atual.getProximo();
        }
    }

    public Jogador buscarJogadorPorId(int id) {
        No<Jogador> atual = jogadores.getPrimeiroNo();
        while (atual != null) {
            if (atual.getDado().getId() == id) {
                return atual.getDado();
            }
            atual = atual.getProximo();
        }
        return null;
    }

    public void pesquisarJogadorPorNomeOuNickname(String termo) {
        System.out.println("\n=== RESULTADO DA BUSCA POR: '" + termo + "' ===");
        boolean encontrou = false;
        No<Jogador> atual = jogadores.getPrimeiroNo();

        while (atual != null) {
            Jogador j = atual.getDado();
            if (j.getNome().toLowerCase().contains(termo.toLowerCase()) || 
                j.getNickname().toLowerCase().contains(termo.toLowerCase())) {
                System.out.println(" - " + j.toString());
                encontrou = true;
            }
            atual = atual.getProximo();
        }

        if (!encontrou) {
            System.out.println("Nenhum jogador encontrado com o termo pesquisado.");
        }
    }

    public void listarJogadoresOrdenadosPorEstatistica(int opcaoCriterio) {
        int n = jogadores.getTamanho();
        if (n == 0) {
            System.out.println("Nenhum jogador cadastrado.");
            return;
        }

        Jogador[] vet = new Jogador[n];
        No<Jogador> atual = jogadores.getPrimeiroNo();
        int idx = 0;
        while (atual != null) {
            vet[idx++] = atual.getDado();
            atual = atual.getProximo();
        }

        mergeSort(vet, 0, n - 1, opcaoCriterio);

        String criterioNome = switch (opcaoCriterio) {
            case 1 -> "Pontuação Total";
            case 2 -> "Abates (Kills/Gols)";
            case 3 -> "Assistências";
            case 4 -> "MVPs";
            case 5 -> "Partidas Disputadas";
            default -> "Pontuação Total";
        };

        System.out.println("\n=== RANKING DE JOGADORES (Ordenados por: " + criterioNome + " - Decrescente) ===");
        for (int i = 0; i < n; i++) {
            System.out.printf("%dº Pos - %s\n", (i + 1), vet[i].toString());
        }
    }

    private void mergeSort(Jogador[] arr, int esq, int dir, int criterio) {
        if (esq < dir) {
            int meio = (esq + dir) / 2;
            mergeSort(arr, esq, meio, criterio);
            mergeSort(arr, meio + 1, dir, criterio);
            intercalar(arr, esq, meio, dir, criterio);
        }
    }

    private void intercalar(Jogador[] arr, int esq, int meio, int dir, int criterio) {
        int n1 = meio - esq + 1;
        int n2 = dir - meio;

        Jogador[] L = new Jogador[n1];
        Jogador[] R = new Jogador[n2];

        for (int i = 0; i < n1; ++i) L[i] = arr[esq + i];
        for (int j = 0; j < n2; ++j) R[j] = arr[meio + 1 + j];

        int i = 0, j = 0;
        int k = esq;

        while (i < n1 && j < n2) {
            if (comparar(L[i], R[j], criterio) >= 0) {
                arr[k] = L[i];
                i++;
            } else {
                arr[k] = R[j];
                j++;
            }
            k++;
        }

        while (i < n1) {
            arr[k] = L[i];
            i++;
            k++;
        }

        while (j < n2) {
            arr[k] = R[j];
            j++;
            k++;
        }
    }

    private int comparar(Jogador j1, Jogador j2, int criterio) {
        Estatistica e1 = j1.getEstatistica();
        Estatistica e2 = j2.getEstatistica();

        return switch (criterio) {
            case 1 -> Double.compare(e1.getPontuacaoTotal(), e2.getPontuacaoTotal());
            case 2 -> Integer.compare(e1.getAbates(), e2.getAbates());
            case 3 -> Integer.compare(e1.getAssistencias(), e2.getAssistencias());
            case 4 -> Integer.compare(e1.getMvps(), e2.getMvps());
            case 5 -> Integer.compare(e1.getPartidasDisputadas(), e2.getPartidasDisputadas());
            default -> Double.compare(e1.getPontuacaoTotal(), e2.getPontuacaoTotal());
        };
    }

    public void consultarHistoricoJogador(int idJogador) {
        Jogador j = buscarJogadorPorId(idJogador);
        if (j == null) {
            System.out.println("ERRO: Jogador não encontrado.");
            return;
        }

        System.out.println("\n=== HISTÓRICO DE ALTERAÇÕES DO JOGADOR: " + j.getNickname() + " (Mais recente primeiro) ===");
        PilhaEncadeada<RegistroHistorico> historico = j.getHistoricoPessoal();
        exibirPilhaHistorico(historico);
    }

    public void consultarHistoricoEquipe(int idEquipe) {
        Equipe e = buscarEquipePorId(idEquipe);
        if (e == null) {
            System.out.println("ERRO: Equipe não encontrada.");
            return;
        }

        System.out.println("\n=== HISTÓRICO DE ALTERAÇÕES DA EQUIPE: " + e.getNome() + " (Mais recente primeiro) ===");
        exibirPilhaHistorico(e.getHistoricoEquipe());
    }

    private void exibirPilhaHistorico(PilhaEncadeada<RegistroHistorico> pilha) {
        No<RegistroHistorico> atual = pilha.getTopoNo();
        if (atual == null) {
            System.out.println("Nenhum histórico registrado.");
            return;
        }

        while (atual != null) {
            System.out.println(" - " + atual.getDado().toString());
            atual = atual.getProximo();
        }
    }

    public Equipe buscarEquipePorId(int id) {
        No<Equipe> atual = equipes.getPrimeiroNo();
        while (atual != null) {
            if (atual.getDado().getId() == id) {
                return atual.getDado();
            }
            atual = atual.getProximo();
        }
        return null;
    }

    public ListaEncadeada<Equipe> getEquipes() {
        return equipes;
    }

    public ListaEncadeada<Jogador> getJogadores() {
        return jogadores;
    }

    private String obterDataHoraAtual() {
        java.time.LocalDateTime agora = java.time.LocalDateTime.now();
        java.time.format.DateTimeFormatter fmt = java.time.format.DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
        return agora.format(fmt);
    }
}
