package com.trabalho.api_tarefas.repository;

import com.trabalho.api_tarefas.model.Tarefa;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TarefaRepository extends JpaRepository<Tarefa, Long> {
    // Só isso mesmo. O Spring faz a mágica nos bastidores.
}
