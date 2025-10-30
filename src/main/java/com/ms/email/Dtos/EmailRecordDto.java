package com.ms.email.Dtos;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.UUID;

public record EmailRecordDto(
        UUID userid,
       // @JsonProperty("emailTo")
        String  emailTo,
        String subject,
        String text


) {
    @Override
    public String toString() {
        return "EmailRecordDto{" +
                "userid=" + userid +
                ", email='" +  emailTo + '\'' +
                ", subject='" + subject + '\'' +
                ", text='" + text + '\'' +
                '}';
    }
}
