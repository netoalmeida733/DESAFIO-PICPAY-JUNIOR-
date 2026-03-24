package com.picpaysimplificado.services;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import org.hibernate.mapping.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.picpaysimplificado.domain.Transaction;
import com.picpaysimplificado.domain.User;
import com.picpaysimplificado.dto.TransactionDTO;
import com.picpaysimplificado.repositories.TransactionRepository;

@Service
public class TransactionService {
	@Autowired
	private UserService userService;
	
	@Autowired
	private TransactionRepository repository;
	
	@Autowired
	private RestTemplate restTemplate;
	
	@Autowired
	private NotificationService notificationService;
	
	//METODO VAI SER CHAMADO PARA CRIAR UMA TRANSACAO 
	public Transaction createTransaction(TransactionDTO transaction) throws Exception {
		User sender = this.userService.findUserById(transaction.senderId());
		User reciver = this.userService.findUserById(transaction.reciverId());
		
		userService.validadorTransaction(sender, transaction.value());
		 
		boolean isAutorizada = this.autorizadaTransaction(sender, transaction.value());
		if (!isAutorizada) {
			throw new Exception("Trãnsação nãO autorizada");
		}
		
	    Transaction newTransaction = new Transaction();
	    newTransaction.setAmount(transaction.value());
	    
	    newTransaction.setSender(sender);
	    newTransaction.setReciver(reciver);
	    newTransaction.setTimesTamp(LocalDateTime.now());
	    sender.setBalance(sender.getBalance().subtract(transaction.value()));
	    reciver.setBalance(reciver.getBalance().add(transaction.value()));
			
	    this.repository.save(newTransaction);
	    this.userService.saveUser(sender);
	    this.userService.saveUser(reciver);
	   
	    this.notificationService.sendNotification(sender, "Transaçao realizada com sucesso");
	    this.notificationService.sendNotification(reciver, "Voce recebeu uma transferencia");
	    
	    return newTransaction;
	}	
	
	//METODO DE TRANSICAO AUTORIZADA 
	public boolean autorizadaTransaction(User sender, BigDecimal value) {
	    ResponseEntity<Map> autorizacaoResposta = restTemplate.getForEntity( "https://run.mocky.io/v3/bfad68e8-a090-496f-8c90-3442cf30dae6",Map.class
	    );
	    
	    if (autorizacaoResposta.getStatusCode() == HttpStatus.OK) {
				String message = (String) autorizacaoResposta.getBody().get("message");
				return "Autorizado".equalsIgnoreCase(message);
			}else {
				return false;
			}
	}
}
