package br.edu.ifba.esports.model;

public class RegistroHistorico {
    public enum TipoAlteracao {
        ENTRADA_EQUIPE,
        SAIDA_EQUIPE,
        MUDANCA_TITULAR,
        MUDANCA_RESERVA,
        SUBSTITUICAO
    }

    private static long contadorId = 1;

    private long idRegistro;
    private String dataHora;
    private String descricao;
    private TipoAlteracao tipo;
    private String nomeJogador;
    private String nomeEquipe;

    public RegistroHistorico(String dataHora, String descricao, TipoAlteracao tipo, String nomeJogador, String nomeEquipe) {
        this.idRegistro = contadorId++;
        this.dataHora = dataHora;
        this.descricao = descricao;
        this.tipo = tipo;
        this.nomeJogador = nomeJogador;
        this.nomeEquipe = nomeEquipe;
    }

    public long getIdRegistro() {
        return idRegistro;
    }

    public String getDataHora() {
        return dataHora;
    }

    public String getDescricao() {
        return descricao;
    }

    public TipoAlteracao getTipo() {
        return tipo;
    }

    public String getNomeJogador() {
        return nomeJogador;
    }

    public String getNomeEquipe() {
        return nomeEquipe;
    }

    @Override
    public String toString() {
        return String.format("[%s] [%s] Equipe: %s | Jogador: %s | Detalhes: %s",
                dataHora, tipo, nomeEquipe != null ? nomeEquipe : "Sem Equipe", nomeJogador, descricao);
    }
}
