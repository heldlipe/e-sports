package br.edu.ifba.esports.model;

public class Estatistica {
    private int partidasDisputadas;
    private int abates;
    private int assistencias;
    private int mvps;

    public Estatistica() {
        this.partidasDisputadas = 0;
        this.abates = 0;
        this.assistencias = 0;
        this.mvps = 0;
    }

    public void registrarPartida(int abates, int assistencias, boolean foiMvp) {
        this.partidasDisputadas++;
        this.abates += abates;
        this.assistencias += assistencias;
        if (foiMvp) {
            this.mvps++;
        }
    }

    public double getPontuacaoTotal() {
        return (abates * 2.0) + (assistencias * 1.0) + (mvps * 5.0);
    }

    public int getPartidasDisputadas() {
        return partidasDisputadas;
    }

    public int getAbates() {
        return abates;
    }

    public int getAssistencias() {
        return assistencias;
    }

    public int getMvps() {
        return mvps;
    }

    @Override
    public String toString() {
        return String.format("Partidas: %d | Abates: %d | Assistências: %d | MVPs: %d | Score: %.1f",
                partidasDisputadas, abates, assistencias, mvps, getPontuacaoTotal());
    }
}
