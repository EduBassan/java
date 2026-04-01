import java.util.ArrayList;

public class SistemaERS {

    ArrayList<Colaborador> colaboradores = new ArrayList<>();
    ArrayList<Recurso> recursos = new ArrayList<>();
    ArrayList<Alocacao> alocacoes = new ArrayList<>();

    public void cadastrarColaborador(Colaborador c) {
        colaboradores.add(c);
    }

    public void cadastrarRecurso(Recurso r) {
        recursos.add(r);
    }

    public Colaborador buscarColaborador(int id) {
        for (Colaborador c : colaboradores) {
            if (c.id == id) return c;
        }
        return null;
    }

    public Recurso buscarRecurso(int id) {
        for (Recurso r : recursos) {
            if (r.id == id) return r;
        }
        return null;
    }

    public void alocarRecurso(int colaboradorId, int recursoId) {
        Colaborador c = buscarColaborador(colaboradorId);
        Recurso r = buscarRecurso(recursoId);

        if (c == null || r == null) {
            System.out.println("Erro: não encontrado.");
            return;
        }

        if (!r.disponivel) {
            System.out.println("Recurso indisponível.");
            return;
        }

        if (!r.podeSerAlocado()) {
            System.out.println("Recurso caro demais. Precisa de autorização.");
            return;
        }

        r.disponivel = false;

        Alocacao a = new Alocacao(colaboradorId, recursoId, "01/04/2026", "Alocação padrão");
        alocacoes.add(a);

        System.out.println("Alocado com sucesso!");
    }

    public void devolverRecurso(int recursoId) {
        Recurso r = buscarRecurso(recursoId);

        if (r != null) {
            r.disponivel = true;
            System.out.println("Recurso devolvido!");
        }
    }

    // 🔥 INOVAÇÃO
    public double calcularCustoPorColaborador(int colaboradorId) {
        double total = 0;

        for (Alocacao a : alocacoes) {
            if (a.colaboradorId == colaboradorId) {
                Recurso r = buscarRecurso(a.recursoId);
                if (r != null) {
                    total += r.valorEstimado;
                }
            }
        }

        return total;
    }

    public void exibirCustos() {
        for (Colaborador c : colaboradores) {
            double custo = calcularCustoPorColaborador(c.id);
            System.out.println(c.nome + " -> Custo total: R$" + custo);
        }
    }
}