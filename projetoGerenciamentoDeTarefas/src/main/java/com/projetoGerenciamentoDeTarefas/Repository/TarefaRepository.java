package com.projetoGerenciamentoDeTarefas.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.projetoGerenciamentoDeTarefas.Entity.Tarefa;

public interface TarefaRepository extends JpaRepository<Tarefa, Long>{

}
