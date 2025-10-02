package org.pizzeria.pizzeria.repository;

import java.util.List;

import org.pizzeria.pizzeria.model.Pizza;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PizzaRepository extends JpaRepository<Pizza, Integer> {

    public List<Pizza> findByNomeContainingIgnoreCase(String nome);
}
