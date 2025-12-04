package com.sesame.prospection.services;

import com.sesame.prospection.entities.Collaborator;
import com.sesame.prospection.entities.Contact;
import com.sesame.prospection.repository.ICollaboratorRepository;
import com.sesame.prospection.repository.IContactRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ContactServiceImpl implements IContactService {
    @Autowired
    IContactRepository contactRepository;

    @Override
    public Contact addContact(Contact contact) {
        return contactRepository.save(contact);
    }

    @Override
    public List<Contact> getAllContacts() {
        return contactRepository.findAll();
    }

    @Override
    public Contact updateContact(Contact contact) {
        return contactRepository.save(contact);
    }


}
