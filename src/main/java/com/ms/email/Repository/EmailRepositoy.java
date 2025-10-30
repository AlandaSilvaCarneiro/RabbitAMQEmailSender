package com.ms.email.Repository;

import com.ms.email.Model.EmailModel;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface EmailRepositoy extends JpaRepository<EmailModel, UUID> {
}
