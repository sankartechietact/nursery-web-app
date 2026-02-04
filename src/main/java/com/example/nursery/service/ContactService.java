package com.example.nursery.service;

import com.example.nursery.entity.ContactMessage;
import com.example.nursery.repository.ContactMessageRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ContactService {

    @Autowired
    private ContactMessageRepository messageRepo;

    public void saveMessage(ContactMessage message) {
        message.setDate(LocalDateTime.now());
        messageRepo.save(message);
    }

    public List<ContactMessage> getAllMessages() {
        return messageRepo.findAll();
    }
}
