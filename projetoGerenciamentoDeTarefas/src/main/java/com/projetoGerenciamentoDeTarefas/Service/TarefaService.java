package com.projetoGerenciamentoDeTarefas.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.projetoGerenciamentoDeTarefas.Entity.Tarefa;
import com.projetoGerenciamentoDeTarefas.Repository.TarefaRepository;

@Service
public class TarefaService {
	
	final private TarefaRepository tarefaRepository;

	public TarefaService(TarefaRepository tarefaRepository) {
		this.tarefaRepository = tarefaRepository;
	}

	public List<Tarefa> buscarTodosTarefa() {
		return tarefaRepository.findAll();
	}

	public Tarefa buscarTarefaPorId(Long id) {
		Optional<Tarefa> Tarefa = tarefaRepository.findById(id);
		return Tarefa.orElse(null);
	}

	public Tarefa salvarTarefa(Tarefa atTarefa) {
		return tarefaRepository.save(atTarefa);
	}

	public Tarefa atualizarTarefa(Long id, Tarefa atTarefa) {
		Optional<Tarefa> exeTarefa = tarefaRepository.findById(id);
		if (exeTarefa.isPresent()) {
			atTarefa.setId(id);
			return tarefaRepository.save(atTarefa);
		} else {
			return null;
		}
	}

	public Boolean apagarTarefa(Long id) {
		Optional<Tarefa> exeTarefa = tarefaRepository.findById(id);
		if (exeTarefa.isPresent()) {
			tarefaRepository.deleteById(id);
			return true;
		}
		return false;
	}
}