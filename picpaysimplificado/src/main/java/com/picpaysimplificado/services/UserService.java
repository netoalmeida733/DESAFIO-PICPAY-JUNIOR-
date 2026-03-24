package com.picpaysimplificado.services;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.stereotype.Service;

import com.picpaysimplificado.domain.User;
import com.picpaysimplificado.domain.UserType;
import com.picpaysimplificado.dto.UserDTO;
import com.picpaysimplificado.repositories.UserRepository;

@Service
public class UserService {

    private final UserRepository repository;

    public UserService(UserRepository repository) {
        this.repository = repository;
    }
	
	//METODO VALIDADOR DE TRANSICAO
	public void validadorTransaction(User sender , BigDecimal amount) throws Exception {
		if (sender.getUserType() == UserType.MERCHANT) {
			throw new Exception("Usuario do tipo lojista nao esta autorizado a fazer o transaçao ");
		}
		if (sender.getBalance().compareTo(amount) < 0) {
			throw new Exception("Saldo insuficiente");
		}
	}
	
	// METODO VALIDADOR DE USUARIO 
	public User findUserById(Long id) throws Exception {
			return this.repository.findUserById(id).orElseThrow(() ->
			new Exception("Usuario nao encontrado: " + id));
		}
	//METODO PARA SALVAR USUARIO 
	public void saveUser(User user) {
		this.repository.save(user);
	}
	
	//METODO PARA CRIAR USUARIO 
	public User createUser(UserDTO data) {
		User newUser = new User(data);
		this.saveUser(newUser);
		return newUser;
	}
    
	//METODO PARA OBTER A LISTA DOS USUARIOS 
	public List<User> getAllUsers() {
		return this.repository.findAll();
	}
}
