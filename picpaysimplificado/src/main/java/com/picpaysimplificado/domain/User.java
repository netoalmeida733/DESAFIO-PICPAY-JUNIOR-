package com.picpaysimplificado.domain;

import java.math.BigDecimal;

import com.picpaysimplificado.dto.UserDTO;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity(name = "users")
@Table(name = "users")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(of="id")
public class User {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	private String firstName; //primeiro nome do usuario
	
	private String lastName; // Ultimo nome do usuario 
	
	@Column(unique = true)
	private String document; // cpf do usuario 
	
	@Column(unique = true)
	private String email;
	
	private String password;
	
	private BigDecimal balance;
	
	@Enumerated(EnumType.STRING)
	private UserType userType;
	
	public User(UserDTO data) {
		this.firstName = data.firsName();
		this.lastName = data.lastName();
		this.email = data.email();
		this.document = data.document();
		this.balance = data.balance();
		this.userType = data.userType();
		this.password = data.password();
	}
}
