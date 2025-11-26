package br.com.vetmais.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import br.com.vetmais.model.Animal;

public interface AnimalRepository extends JpaRepository<Animal, Long>{

}
