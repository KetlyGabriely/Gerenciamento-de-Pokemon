package com.Pokemon.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.Pokemon.entity.Pokemon;
import com.Pokemon.repository.PokemonRepository;

@Service
public class PokemonService {
	
	private final PokemonRepository pokemonRepository;
	
	public PokemonService(PokemonRepository pokemonRepository) {
		this.pokemonRepository = pokemonRepository;
	}
	
	public List<Pokemon> getAllPokemon(){
		return pokemonRepository.findAll();
	}
	
	public Pokemon getPokemonById(Long id) {
		return pokemonRepository.findById(id).orElse(null);
	}
	
	public Pokemon savePokemon (Pokemon  pokemon) {
		return pokemonRepository.save(pokemon);
	}
	
	public Pokemon alterPokemon(Long id, Pokemon alterPokemon) {
		Optional<Pokemon> existePokemon = pokemonRepository.findById(id);
		if (existePokemon.isPresent()) {
			alterPokemon.setId(id);
			return pokemonRepository.save(alterPokemon);
		} else {
			return null;
		}
	}
	
	public boolean deletePokemon(Long id) {
		Optional<Pokemon> existePokemon = pokemonRepository.findById(id);
		if (existePokemon.isPresent()) {
			pokemonRepository.deleteById(id);
			return true;
		} else {
			return false;
		}
	}
}
