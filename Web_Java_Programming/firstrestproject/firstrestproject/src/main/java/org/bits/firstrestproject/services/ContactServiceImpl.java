package org.bits.firstrestproject.services;

import java.util.ArrayList;
import java.util.Iterator;
import org.bits.firstrestproject.dao.ContactDAO;
import org.bits.firstrestproject.dto.ContactDTO;
import org.bits.firstrestproject.entity.Contact;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ContactServiceImpl implements ContactService {

    @Autowired
    ContactDAO contactDAO;

    @Override
    public void createContact(ContactDTO dto) {
        Contact objContact = new Contact();
        BeanUtils.copyProperties(dto, objContact);
        contactDAO.createContact(objContact);
    }

    @Override
    public Iterator<ContactDTO> getAllContacts() {
        ArrayList<ContactDTO> list = new ArrayList<>();
        Iterator<Contact> iter = contactDAO.allContacts();
        while (iter.hasNext()) {
            Contact objContact = iter.next();
            ContactDTO dto = new ContactDTO();
            BeanUtils.copyProperties(objContact, dto);
            list.add(dto);
        }
        return list.iterator();
    }
}
