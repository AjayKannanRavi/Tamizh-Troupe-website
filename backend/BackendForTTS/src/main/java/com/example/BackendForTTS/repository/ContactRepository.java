package com.example.BackendForTTS.repository;

import com.example.BackendForTTS.model.Contact;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ContactRepository extends JpaRepository<Contact, Long> {
}
