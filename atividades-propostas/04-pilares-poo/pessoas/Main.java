package pessoas;

public class Main {
    public static void main(String[] args) {
        Repositorio a = new RepositorioEmLista();
        a.guarda(new PessoaSimples("111", "Larissa"));
        a.guarda(new PessoaSimples("222", "Luisa"));
        a.guarda(new PessoaSimples("333", "Barbara"));

        Repositorio b = new RepositorioEmLista();
        b.guarda(new PessoaSimples("222", "Luisa"));

        // teste duplica: copia A para um repositorio novo
        Repositorio copia = new RepositorioEmLista();
        Utilitarios.duplica(a, copia);
        System.out.println("Cópia de A:");
        imprimir(copia);

        // teste do diferenca: pessoas de A que nao estao em B
        Repositorio c = new RepositorioEmLista();
        Utilitarios.diferenca(a, b, c);
        System.out.println("\nPessoas de A que não estão em B:");
        imprimir(c);
    }

    private static void imprimir(Repositorio repositorio) {
        Pessoa pessoa = repositorio.primeiro();
        while (pessoa != null) {
            System.out.println("- " + pessoa);
            pessoa = repositorio.proximo();
        }
    }
}

