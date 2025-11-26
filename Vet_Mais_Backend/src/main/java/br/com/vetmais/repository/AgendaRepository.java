package br.com.vetmais.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import br.com.vetmais.model.Agenda;

public interface AgendaRepository extends JpaRepository<Agenda, Long>{

}
