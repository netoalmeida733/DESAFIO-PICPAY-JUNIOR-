package com.picpaysimplificado.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.picpaysimplificado.domain.User;
import com.picpaysimplificado.dto.NotificationDTO;

@Service
public class NotificationService {
	@Autowired
	private RestTemplate restTemplate;
	
	  public void sendNotification(User user, String message) throws Exception {
	        String email = user.getEmail();
	        NotificationDTO notificationRequest = new NotificationDTO(email, message);
	        throw new Exception("Notificacao enviada para o usuario ");
	    }
}