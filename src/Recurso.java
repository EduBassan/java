public class Recurso {
    int id;
    String nomeDoRecurso;
    String categoria;
    boolean disponivel;
    double valorEstimado;

    public Recurso(int id, String nomeDoRecurso, String categoria, double valorEstimado) {
        this.id = id;
        this.nomeDoRecurso = nomeDoRecurso;
        this.categoria = categoria;
        this.valorEstimado = valorEstimado;
        this.disponivel = true;
    }

    public boolean podeSerAlocado() {
        return disponivel && valorEstimado <= 5000;
    }
}