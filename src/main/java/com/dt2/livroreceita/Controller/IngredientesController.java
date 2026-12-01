package com.dt2.livroreceita.Controller;

import com.dt2.livroreceita.Entities.Ingredientes;
import com.dt2.livroreceita.Repositories.IngredientesRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

public class IngredientesController {
    private final IngredientesRepository repository;
    public IngredientesController(IngredientesRepository repository){
        this.repository = repository;
    }

    @GetMapping
    public List<Ingredientes> mostrar(){
        return repository.findAll();
    }

    @PostMapping
    public Ingredientes criar(@RequestBody Ingredientes r){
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
    public void atualizar(@PathVariable int id, @RequestBody Ingredientes t){
        Ingredientes ingredientes = repository.getReferenceById(id);
        ingredientes.setNome(t.getNome());
        ingredientes.setImage(t.getImage());
        ingredientes.setUnidade(t.getUnidade());
    }
}

