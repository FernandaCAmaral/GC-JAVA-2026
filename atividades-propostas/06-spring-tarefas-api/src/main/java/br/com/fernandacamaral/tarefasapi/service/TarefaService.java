package br.com.fernandacamaral.tarefasapi.service;

import br.com.fernandacamaral.tarefasapi.model.Tarefa;
import br.com.fernandacamaral.tarefasapi.repository.TarefaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TarefaService {

    private final TarefaRepository repository;

    public TarefaService(TarefaRepository repository) {
        this.repository = repository;
    }

    public Tarefa criar(Tarefa tarefa) {
        if (tarefa.getPrioridade() < 1 || tarefa.getPrioridade() > 5) {
            throw new IllegalArgumentException("A prioridade deve ser de 1 a 5");
        }
        tarefa.setId(null);          // sempre gerado pelo banco
        tarefa.setConcluida(false);
        return repository.save(tarefa);
    }

    public List<Tarefa> listarTodas() {
        return repository.findAll();
    }

    public Tarefa buscarPorId(Long id) {
        return repository.findById(id).orElse(null);
    }

    public Tarefa concluir(Long id) {
        Tarefa tarefa = buscarPorId(id);
        if (tarefa == null) {
            return null;
        }
        tarefa.setConcluida(true);
        return repository.save(tarefa);
    }

    public boolean deletar(Long id) {
        if (!repository.existsById(id)) {
            return false;
        }
        repository.deleteById(id);
        return true;
    }
}