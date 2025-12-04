package com.sesame.prospection.controller;

import com.sesame.prospection.entities.Collaborator;
import com.sesame.prospection.entities.Contact;
import com.sesame.prospection.services.IContactService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping
public class ContactController {
    @Autowired
    IContactService contactService;
    @PostMapping("/addContact")
    public Contact addContact(@RequestBody Contact contact) {
        return contactService.addContact(contact);
    }
    @GetMapping("/getAllContacts")
    public List<Contact> getAllContacts() {
        return contactService.getAllContacts();
    }
    @PutMapping("/updateContact")
    public Contact updateContact(@RequestBody Contact contact) {
        return contactService.updateContact(contact);
    }

}
