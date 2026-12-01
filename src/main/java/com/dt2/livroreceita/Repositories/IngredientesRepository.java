package com.dt2.livroreceita.Repositories;

import com.dt2.livroreceita.Entities.Ingredientes;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IngredientesRepository extends JpaRepository<Ingredientes, Integer> {
}
