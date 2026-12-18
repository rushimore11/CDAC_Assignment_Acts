package org.bits.firstrestproject.dao;

import java.util.Iterator;
import org.bits.firstrestproject.entity.Contact;
import org.bits.firstrestproject.repository.ContactRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class ContactDAOImpl implements ContactDAO {

    @Autowired
    ContactRepository contactRepository;

    @Override
    public void createContact(Contact contact) {
        contactRepository.save(contact);
    }

    @Override
    public Iterator<Contact> allContacts() {
        return contactRepository.findAll().iterator();
    }
}
