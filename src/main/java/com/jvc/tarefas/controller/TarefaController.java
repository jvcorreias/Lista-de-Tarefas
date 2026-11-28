package com.jvc.tarefas.controller;

import com.jvc.tarefas.model.Tarefa;
import com.jvc.tarefas.service.TarefaService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/tarefas")
public class TarefaController {

    private final TarefaService tarefaService;

    public TarefaController(TarefaService tarefaService) {
        this.tarefaService = tarefaService;
    }

    @GetMapping
    public List<Tarefa> listar(@RequestParam (required = false) Boolean concluido){
       if(concluido == null) {
           return tarefaService.listarTarefas();
       }else{
           return tarefaService.listarTarefas(concluido);
       }
    }

    @GetMapping("/{id}")
    public Tarefa buscar(@PathVariable Integer id){
        if(tarefaService.buscarTarefa(id).isPresent()){
            return tarefaService.buscarTarefa(id).get();
        }
        return null;

        }


    @PostMapping
    public Tarefa salvar(@Valid @RequestBody Tarefa tarefa){
        return tarefaService.criarTarefa(tarefa);
    }

    @PutMapping("/{id}/alterar")
    public void alterar ( @PathVariable Integer id){
        tarefaService.alterarTarefa(id);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Integer id){
        tarefaService.deletarTarefa(id);
    }

}
