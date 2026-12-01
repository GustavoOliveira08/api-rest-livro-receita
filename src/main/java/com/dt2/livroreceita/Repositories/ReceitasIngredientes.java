package com.dt2.livroreceita.Repositories;

import com.dt2.livroreceita.Entities.ReceitaIngredientes;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ReceitasIngredientes extends JpaRepository<ReceitaIngredientes, Integer> {
}
