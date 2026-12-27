package com.examly.springapp.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.EmailSender;

@Service
public class MailService {

    @Autowired
    private JavaMailSender javaMailSender;

    public void sendMessageToUser(EmailSender sender)
	{
		SimpleMailMessage message = new SimpleMailMessage();
		message.setFrom("autocarservices711@gmail.com");
		message.setTo(sender.getRecipient_email());
		message.setSubject(sender.getSubject());
		message.setText(sender.getText());
		javaMailSender.send(message);		
	}

}
