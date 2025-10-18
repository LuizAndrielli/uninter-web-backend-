package com.example.demo.controller;

import com.example.demo.entities.Tarefa;
import com.example.demo.repository.TarefaRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@Controller
@RequestMapping("/view/tarefas")
public class TarefaViewController {

    private final TarefaRepository repository;

    public TarefaViewController(TarefaRepository repository) {
        this.repository = repository;
    }


    @GetMapping
    public String list(Model model) {
        List<Tarefa> tarefas = repository.findAll();
        model.addAttribute("tarefas", tarefas);
        model.addAttribute("tarefaNova", new Tarefa());
        return "tarefas";
    }


    @PostMapping("/add")
    public String add(@ModelAttribute Tarefa tarefaNova) {
        repository.save(tarefaNova);
        return "redirect:/view/tarefas";
    }


    @PostMapping("/update/{id}")
    public String update(@PathVariable Long id, @ModelAttribute Tarefa tarefa) {
        repository.findById(id).ifPresent(existing -> {
            existing.setNome(tarefa.getNome());
            existing.setData(tarefa.getData());
            existing.setResponsavel(tarefa.getResponsavel());
            repository.save(existing);
        });
        return "redirect:/view/tarefas";
    }


    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        repository.deleteById(id);
        return "redirect:/view/tarefas";
    }
}
