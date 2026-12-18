package org.bits.firstrestproject.services;

import java.util.Iterator;
import org.bits.firstrestproject.dto.ContactDTO;

public interface ContactService {
    public void createContact(ContactDTO dto);
    public Iterator<ContactDTO> getAllContacts();
}
