package com.dt2.livroreceita.Repositories;

import com.dt2.livroreceita.Entities.Observacao;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ObservacaoRepository extends JpaRepository<Observacao, Integer> {
}
