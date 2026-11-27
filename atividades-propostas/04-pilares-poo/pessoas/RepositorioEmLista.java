package pessoas;

import java.util.ArrayList;
import java.util.List;

public class RepositorioEmLista implements Repositorio {
    private List<Pessoa> pessoas = new ArrayList<>();
    private int posicaoAtual = 0;

    @Override
    public void guarda(Pessoa novaPessoa) {
        pessoas.add(novaPessoa);
    }

    @Override
    public Pessoa recupera(String cpf) {
        for (Pessoa pessoa : pessoas) {
            if (pessoa.getCPF().equals(cpf)) {
                return pessoa;
            }
        }
        return null;
    }

    @Override
    public Pessoa primeiro() {
        posicaoAtual = 0;
        if (pessoas.isEmpty()) {
            return null;
        }
        return pessoas.get(posicaoAtual);
    }

    @Override
    public Pessoa proximo() {
        posicaoAtual++;
        if (posicaoAtual >= pessoas.size()) {
            return null; // chegou ao fim
        }
        return pessoas.get(posicaoAtual);
    }
}
