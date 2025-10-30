package com.ms.email.Model;


import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "Email_Model")
public class EmailModel {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private UUID idEmail;
    private UUID userid;
    private String  emailTo;
    private String subject;
    private StatusEmail statusEmail;
    public String getEmailFrom() {
        return emailFrom;
    }

    public StatusEmail getStatusEmail() {
        return statusEmail;
    }

    public void setStatusEmail(StatusEmail statusEmail) {
        this.statusEmail = statusEmail;
    }

    public void setEmailFrom(String emailFrom) {
        this.emailFrom = emailFrom;
    }

    public EmailModel(UUID userid, String emailTo, String subject, String emailFrom, String text, LocalDateTime sebdDataEmail) {
        this.userid = userid;
        this.emailTo = emailTo;
        this.subject = subject;
        this.emailFrom = emailFrom;
        this.text = text;
        this.sebdDataEmail = sebdDataEmail;
    }

    private String emailFrom;

    public LocalDateTime getSebdDataEmail() {
        return sebdDataEmail;
    }

    public EmailModel(UUID userid, String subject, String emailTo, String text, LocalDateTime sebdDataEmail) {
        this.userid = userid;
        this.subject = subject;
        this.emailTo = emailTo;
        this.text = text;
        this.sebdDataEmail = sebdDataEmail;
    }

    public void setSebdDataEmail(LocalDateTime sebdDataEmail) {
        this.sebdDataEmail = sebdDataEmail;
    }

    @Column(columnDefinition ="TEXT")
    private String text;
    private LocalDateTime sebdDataEmail;

    public EmailModel(UUID userid, String emailTo, String subject, String text) {
        this.userid = userid;
        this.emailTo = emailTo;
        this.subject = subject;
        this.text = text;
    }

    public EmailModel(UUID idEmail, UUID userid, String emailTo, String subject, String text) {
        this.idEmail = idEmail;
        this.userid = userid;
        this.emailTo = emailTo;
        this.subject = subject;
        this.text = text;
    }


    public EmailModel() {
    }

    public UUID getIdEmail() {
        return idEmail;
    }

    public void setIdEmail(UUID idEmail) {
        this.idEmail = idEmail;
    }

    public UUID getUserid() {
        return userid;
    }

    public void setUserid(UUID userid) {
        this.userid = userid;
    }

    public String getEmailTo() {
        return emailTo;
    }

    public void setEmailTo(String emailTo) {
        this.emailTo = emailTo;
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }
}
