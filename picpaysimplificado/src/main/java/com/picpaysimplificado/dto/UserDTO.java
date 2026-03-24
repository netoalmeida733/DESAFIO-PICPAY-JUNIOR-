package com.picpaysimplificado.dto;

import java.math.BigDecimal;

import com.picpaysimplificado.domain.UserType;

public record UserDTO(String firsName, String lastName , String document , BigDecimal balance , String email , String password, UserType userType ) {

}
