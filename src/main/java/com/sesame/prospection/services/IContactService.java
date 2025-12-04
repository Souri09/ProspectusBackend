package com.sesame.prospection.services;

import com.sesame.prospection.entities.Collaborator;
import com.sesame.prospection.entities.Contact;

import java.util.List;

public interface IContactService {
    public Contact addContact(Contact contact);
    public List<Contact> getAllContacts();
    public  Contact updateContact(Contact contact);

}
