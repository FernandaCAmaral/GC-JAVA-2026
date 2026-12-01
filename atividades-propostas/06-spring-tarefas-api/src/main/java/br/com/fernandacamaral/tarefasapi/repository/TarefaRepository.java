package br.com.fernandacamaral.tarefasapi.repository;

import br.com.fernandacamaral.tarefasapi.model.Tarefa;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TarefaRepository extends JpaRepository<Tarefa, Long> {
}
