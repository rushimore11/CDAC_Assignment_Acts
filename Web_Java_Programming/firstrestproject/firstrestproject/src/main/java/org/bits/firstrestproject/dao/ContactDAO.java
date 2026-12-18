package org.bits.firstrestproject.dao;

import java.util.Iterator;
import org.bits.firstrestproject.entity.Contact;

public interface ContactDAO {
    public void createContact(Contact contact);
    public Iterator<Contact> allContacts();
}
