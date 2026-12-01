package com.dt2.livroreceita.Controller;

import com.dt2.livroreceita.Entities.ReceitaIngredientes;
import com.dt2.livroreceita.Entities.Receitas;
import com.dt2.livroreceita.Repositories.ReceitasIngredientes;
import com.dt2.livroreceita.Repositories.ReceitasRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

public class ReceitaIngredientesController {
    private final ReceitasIngredientes repository;
    public ReceitaIngredientesController(ReceitasIngredientes repository){
        this.repository = repository;
    }

    @GetMapping
    public List<ReceitaIngredientes> mostrar(){
        return repository.findAll();
    }

    @PostMapping
    public ReceitaIngredientes criar(@RequestBody ReceitaIngredientes r){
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
    public void atualizar(@PathVariable int id, @RequestBody ReceitasIngredientes t){
        ReceitaIngredientes receitaIngredientes = repository.getReferenceById(id);
    }
}
