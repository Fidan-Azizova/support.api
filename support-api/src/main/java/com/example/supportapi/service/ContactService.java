package com.example.supportapi.service;

import com.example.supportapi.dto.ContactRequest;
import com.example.supportapi.dto.ContactResponseData;
import com.example.supportapi.entity.ContactMessage;
import com.example.supportapi.exception.BadRequestException;
import com.example.supportapi.repository.ContactMessageRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class ContactService {

    private final ContactMessageRepository contactMessageRepository;

    public ContactService(ContactMessageRepository contactMessageRepository) {
        this.contactMessageRepository = contactMessageRepository;
    }

    public ContactResponseData saveMessage(ContactRequest request) {
        validate(request);

        ContactMessage entity = new ContactMessage();
        entity.setFirstName(request.getFirstName().trim());
        entity.setLastName(request.getLastName().trim());
        entity.setEmail(request.getEmail().trim());
        entity.setPhoneCountryCode(request.getPhoneCountryCode().trim());
        entity.setPhoneNumber(request.getPhoneNumber().trim());
        entity.setMessage(request.getMessage().trim());
        entity.setIsRead(false);
        entity.setCreatedAt(LocalDateTime.now());

        ContactMessage saved = contactMessageRepository.save(entity);

        return new ContactResponseData(saved.getId(), saved.getCreatedAt());
    }

    // Validasiyalar tapşırıqdakı sıra ilə yoxlanılır
    private void validate(ContactRequest request) {
        if (isBlank(request.getFirstName())) {
            throw new BadRequestException("First name is required");
        }
        if (isBlank(request.getLastName())) {
            throw new BadRequestException("Last name is required");
        }
        if (isBlank(request.getEmail()) || !isValidEmail(request.getEmail().trim())) {
            throw new BadRequestException("Invalid email format");
        }
        if (isBlank(request.getPhoneCountryCode())) {
            throw new BadRequestException("Phone country code is required");
        }
        if (isBlank(request.getPhoneNumber())) {
            throw new BadRequestException("Phone number is required");
        }
        if (!request.getPhoneNumber().trim().matches("[0-9]+")) {
            throw new BadRequestException("Phone number must contain only digits");
        }
        if (isBlank(request.getMessage())) {
            throw new BadRequestException("Message is required");
        }
        if (request.getMessage().trim().length() < 20) {
            throw new BadRequestException("Message must be at least 20 characters");
        }
    }

    private boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }

    private boolean isValidEmail(String email) {
        return email.matches("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");
    }
}
