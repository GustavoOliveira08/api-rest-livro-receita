package com.dt2.livroreceita.Controller;

import com.dt2.livroreceita.Entities.Categoria;
import com.dt2.livroreceita.Repositories.CategoriaRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

public class CategoriaController {
    private final CategoriaRepository repository;
    public CategoriaController(CategoriaRepository repository){
        this.repository = repository;
    }

    @GetMapping
    public List<Categoria> mostrar(){
        return repository.findAll();
    }

    @PostMapping
    public Categoria criar(@RequestBody Categoria r){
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
    public void atualizar(@PathVariable int id, @RequestBody Categoria cat){
        Categoria categoria = repository.getReferenceById(id);
        categoria.setNome(cat.getNome());
        categoria.setDescricao(cat.getDescricao());
    }
}

