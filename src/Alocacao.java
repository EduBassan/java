public class Alocacao {
    int colaboradorId;
    int recursoId;
    String data;
    String observacao;

    public Alocacao(int colaboradorId, int recursoId, String data, String observacao) {
        this.colaboradorId = colaboradorId;
        this.recursoId = recursoId;
        this.data = data;
        this.observacao = observacao;
    }
}