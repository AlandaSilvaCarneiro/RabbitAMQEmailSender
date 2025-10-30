package com.ms.email.Comsumer;

import java.util.logging.Logger;
import com.ms.email.Dtos.EmailRecordDto;
import com.ms.email.Model.EmailModel;
import com.ms.email.Sevice.EmailSender;
import org.springframework.amqp.core.*;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Component;
import java.nio.charset.StandardCharsets;



@Component
public class EmailComsumer {

    @Autowired
    private EmailSender emailService;


    @RabbitListener(queues = "${broker.queue.email.name}" )
    public void listenEmailQueue(@Payload EmailRecordDto emailRecordDto) {
        var emailModel = new EmailModel();
        BeanUtils.copyProperties(emailRecordDto, emailModel);
        emailService.sendEmail(emailModel);
    }

}
