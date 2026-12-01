package com.dt2.livroreceita.Controller;

import com.dt2.livroreceita.Entities.Observacao;
import com.dt2.livroreceita.Repositories.ObservacaoRepository;

import org.springframework.web.bind.annotation.*;

import java.util.List;

public class ObservacaoController {
    private final ObservacaoRepository repository;
    public ObservacaoController(ObservacaoRepository repository){
        this.repository = repository;
    }

    @GetMapping
    public List<Observacao> mostrar(){
        return repository.findAll();
    }

    @PostMapping
    public Observacao criar(@RequestBody Observacao r){
        try{
            return repository.save(r);
        }catch (Exception e){
            return null;
        }
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable int id){
        repository.deleteById(id);
    }

    @PutMapping("/{id}")
    public void atualizar(@PathVariable int id, @RequestBody Observacao t){
        Observacao obs = repository.getReferenceById(id);
        obs.setTexto(t.getTexto());
    }
}

