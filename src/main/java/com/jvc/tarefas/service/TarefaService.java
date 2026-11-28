package com.jvc.tarefas.service;

import com.jvc.tarefas.model.Tarefa;
import com.jvc.tarefas.repository.TarefaRepository;
import jakarta.validation.constraints.Null;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class TarefaService {

    final private TarefaRepository tarefaRepository;

    public TarefaService(TarefaRepository tarefaRepository){
       this.tarefaRepository =  tarefaRepository;
    }

    public List<Tarefa> listarTarefas(){
        return tarefaRepository.findAll();
    }

    public List<Tarefa> listarTarefas(boolean concluido){
        return tarefaRepository.findByConcluido(concluido);
    }

    public Optional<Tarefa> buscarTarefa(Integer id){
        return tarefaRepository.findById(id);
    }

    public Tarefa criarTarefa(Tarefa tarefa){
        return tarefaRepository.save(tarefa);
    }

    public void alterarTarefa(Integer id){
        Tarefa temp = tarefaRepository.findById(id).orElse(null);
        if(temp!=null) {
            temp.setConcluido(!temp.isConcluido());
           tarefaRepository.save(temp);
        }
    }

    public void deletarTarefa(Integer id) {
        tarefaRepository.deleteById(id);

    }



}
