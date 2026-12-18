package org.bits.firstrestproject.controllers;

import java.util.Iterator;
import org.bits.firstrestproject.dto.ContactDTO;
import org.bits.firstrestproject.services.ContactService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ContactController {

    @Autowired
    ContactService contactService;

    @GetMapping("/allContacts")
    public Iterator<ContactDTO> allContacts() {
        return contactService.getAllContacts();
    }

    @PostMapping("/newContact")
    public void createNewContact(@RequestBody ContactDTO dto) {
        contactService.createContact(dto);
    }
}
