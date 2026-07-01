package br.edu.ifsuldeminas.mch.webii.crudmanager.spring.model.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import br.edu.ifsuldeminas.mch.webii.crudmanager.spring.model.entities.Coffee;

public interface CoffeeRepository extends JpaRepository<Coffee, Integer> {
}