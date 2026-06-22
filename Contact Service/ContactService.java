import java.util.HashMap;
import java.util.Map;

// Service class used to manage Contact objects in memory
// Supports adding, deleting, updating, and retrieving contacts
public class ContactService {

    // In-memory storage for Contact objects using contact ID as the key
    private final Map<String, Contact> contacts = new HashMap<>();

    // Adds a new contact to the contact service
    public void addContact(Contact contact) {
        // Verify the contact object is not null
        if (contact == null) {
            throw new IllegalArgumentException("Contact cannot be null");
        }

        // Verify the contact ID does not already exist
        if (contacts.containsKey(contact.getContactId())) {
            throw new IllegalArgumentException("Contact ID already exists");
        }

        // Store the contact using the contact ID as the key
        contacts.put(contact.getContactId(), contact);
    }

    // Deletes a contact from the contact service by contact ID
    public void deleteContact(String contactId) {
        // Verify the contact ID exists before attempting deletion
        if (!contacts.containsKey(contactId)) {
            throw new IllegalArgumentException("Contact ID not found");
        }

        // Remove the contact from the map
        contacts.remove(contactId);
    }

    // Updates the first name of an existing contact
    public void updateFirstName(String contactId, String firstName) {
        Contact contact = getContact(contactId);
        contact.setFirstName(firstName);
    }

    // Updates the last name of an existing contact
    public void updateLastName(String contactId, String lastName) {
        Contact contact = getContact(contactId);
        contact.setLastName(lastName);
    }

    // Updates the phone number of an existing contact
    public void updatePhone(String contactId, String phone) {
        Contact contact = getContact(contactId);
        contact.setPhone(phone);
    }

    // Updates the address of an existing contact
    public void updateAddress(String contactId, String address) {
        Contact contact = getContact(contactId);
        contact.setAddress(address);
    }

    // Retrieves a contact object using the contact ID
    public Contact getContact(String contactId) {
        Contact contact = contacts.get(contactId);

        // Verify the requested contact exists
        if (contact == null) {
            throw new IllegalArgumentException("Contact ID not found");
        }

        // Return the matching contact object
        return contact;
    }
}
