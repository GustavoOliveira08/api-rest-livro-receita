package com.dt2.livroreceita.Controller;

import com.dt2.livroreceita.Entities.Receitas;
import com.dt2.livroreceita.Repositories.ReceitasRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

public class ReceitasController {
    private final ReceitasRepository repository;
    public ReceitasController(ReceitasRepository repository){
        this.repository = repository;
    }

    @GetMapping
    public List<Receitas> mostrar(){
        return repository.findAll();
    }

    @PostMapping
    public Receitas criar(@RequestBody Receitas r){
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
    public void atualizar(@PathVariable int id, @RequestBody Receitas t){
        Receitas receitas = repository.getReferenceById(id);
        receitas.setNome(t.getNome());
        receitas.setCategoria(t.getCategoria());
        receitas.setPorcao(t.getPorcao());
        receitas.setModo_preparo(t.getModo_preparo());
        receitas.setTempo_preparo(t.getTempo_preparo());
        receitas.setImage(t.getImage());
    }
}
