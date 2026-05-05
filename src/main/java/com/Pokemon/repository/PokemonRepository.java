package com.Pokemon.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Pokemon.entity.Pokemon;

public interface PokemonRepository extends JpaRepository<Pokemon, Long>{

}
