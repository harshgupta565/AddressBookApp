package App.AddressBookApp.service;
import com.example.addressbookapp.model.Contact;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

    @Service
    public class AddressBookService {

        private List<Contact> contacts = new ArrayList<>();

        public List<Contact> getAllContacts() {
            return contacts;
        }

        public Contact getContactById(int id) {
            return contacts.stream()
                    .filter(c -> c.getId() == id)
                    .findFirst()
                    .orElse(null);
        }

        public Contact addContact(Contact contact) {
            contacts.add(contact);
            return contact;
        }

        public Contact updateContact(int id, Contact updatedContact) {

            Contact contact = getContactById(id);

            if (contact != null) {
                contact.setName(updatedContact.getName());
            }

            return contact;
        }

        public void deleteContact(int id) {
            contacts.removeIf(c -> c.getId() == id);
        }

    }

