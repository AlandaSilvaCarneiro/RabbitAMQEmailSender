package com.ms.email.Sevice;


import com.ms.email.Model.EmailModel;
import com.ms.email.Model.StatusEmail;
import com.ms.email.Repository.EmailRepositoy;
import jakarta.validation.constraints.Email;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.MailException;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
public class EmailSender {

     final EmailRepositoy emailRepositoy;

     final JavaMailSender mailSender;

    public EmailSender(EmailRepositoy emailRepositoy, JavaMailSender mailSender) {
        this.emailRepositoy = emailRepositoy;
        this.mailSender = mailSender;
    }

    @Value(value = "${spring.mail.username}")
    private String emaifrom;


    @Transactional
    public EmailModel sendEmail(EmailModel emailModel){
        try {
            emailModel.setSebdDataEmail(LocalDateTime.now());
            emailModel.setEmailFrom(emaifrom);

            SimpleMailMessage message = new SimpleMailMessage();
            message.setTo(emailModel.getEmailTo());
            message.setSubject(emailModel.getSubject());
            message.setText(emailModel.getText());
            mailSender.send(message);


            emailModel.setStatusEmail(StatusEmail.SENT);

        }catch (MailException e){
            emailModel.setStatusEmail(StatusEmail.ERROR);
        }finally {
            return emailRepositoy.save(emailModel);
        }
    }



}
