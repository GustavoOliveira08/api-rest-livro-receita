package com.dt2.livroreceita.Repositories;

import com.dt2.livroreceita.Entities.Receitas;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ReceitasRepository extends JpaRepository<Receitas, Integer> {
}
