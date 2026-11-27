package pessoas;

public class Utilitarios {
    // copia as pessoas do repositorio A para o repositorio B
    public static void duplica(Repositorio a, Repositorio b) {
        Pessoa pessoa = a.primeiro();
        while (pessoa != null) {
            b.guarda(pessoa);
            pessoa = a.proximo();
        }
    }

    // coloca em C todas as pessoas de A que nao estao em B
    public static void diferenca(Repositorio a, Repositorio b, Repositorio c) {
        Pessoa pessoa = a.primeiro();
        while (pessoa != null) {
            if (b.recupera(pessoa.getCPF()) == null) {
                c.guarda(pessoa);
            }
            pessoa = a.proximo();
        }
    }
}

