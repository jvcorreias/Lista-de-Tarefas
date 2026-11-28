package com.jvc.tarefas.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.jvc.tarefas.model.Tarefa;
import java.util.List;

public interface TarefaRepository extends JpaRepository<Tarefa, Integer> {

    List<Tarefa> findByConcluido(boolean concluido);





}
