package com.example.BackendForTTS.service;

import com.example.BackendForTTS.model.Contact;
import com.example.BackendForTTS.repository.ContactRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ContactService {

    @Autowired
    private ContactRepository repository;

    public Contact save(Contact contact) {
        return repository.save(contact);
    }

    public List<Contact> getAllContacts() {
        return null;
    }
}
