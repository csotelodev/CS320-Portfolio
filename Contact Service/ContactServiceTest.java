import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

// Unit tests for the ContactService class
// Verifies that contacts can be added, deleted, updated, and retrieved correctly
public class ContactServiceTest {
    // Helper method used to create a valid Contact object for repeated test setup
    private Contact createValidContact() {
        return new Contact("12345", "Carlos", "Sotelo", "5759215193", "2014 Forest Hills Dr");
    }

    // Tests adding a valid contact to the contact service
    @Test
    public void testAddContact() {
        // Create a contact service and a valid contact
        ContactService testContactService = new ContactService();
        Contact testContact = createValidContact();

        // Add the contact and verify it can be retrieved by contact ID
        testContactService.addContact(testContact);
        assertEquals(testContact.getContactId(), testContactService.getContact("12345").getContactId());
    }

    // Tests that contacts with duplicate IDs cannot be added
    @Test
    public void testAddDuplicateContact() {
        // Create two contacts with the same contact ID
        ContactService testContactService = new ContactService();
        Contact firstContact = createValidContact();
        Contact secondContact = new Contact("12345", "Levi", "Ackerman", "1234567890", "Shiganshina");
        // Add the first contact successfully
        testContactService.addContact(firstContact);

        // Verify adding a second contact with the same ID throws an exception
        assertThrows(IllegalArgumentException.class, () -> {
            testContactService.addContact(secondContact);
        });
    }

    // Tests deleting an existing contact by contact ID
    @Test
    public void testDeleteContact() {
        // Create a contact service, add a valid contact, then delete it
        ContactService testContactService = new ContactService();
        Contact testContact = createValidContact();
        testContactService.addContact(testContact);
        testContactService.deleteContact(testContact.getContactId());

        // Verify the deleted contact can no longer be retrieved
        assertThrows(IllegalArgumentException.class, () -> {
            testContactService.getContact(testContact.getContactId());
        });
    }

    // Tests deleting a contact ID that does not exist
    @Test
    public void testDeleteInvalidContact() {
        // Create an empty contact service
        ContactService testContactService = new ContactService();

        // Verify deleting a missing contact ID throws an exception
        assertThrows(IllegalArgumentException.class, () -> {
            testContactService.deleteContact("99999");
        });
    }

    // Tests updating the first name of an existing contact
    @Test
    public void testUpdateFirstName() {
        // Create a contact service and add a valid contact
        ContactService testContactService = new ContactService();
        Contact testContact = createValidContact();
        testContactService.addContact(testContact);

        // Update the first name and verify the new value
        testContactService.updateFirstName("12345", "Levi");

        assertEquals("Levi", testContactService.getContact("12345").getFirstName());
    }

    // Tests updating the last name of an existing contact
    @Test
    public void testUpdateLastName() {
        // Create a contact service and add a valid contact
        ContactService testContactService = new ContactService();
        Contact testContact = createValidContact();
        testContactService.addContact(testContact);

        // Update the last name and verify the new value
        testContactService.updateLastName("12345", "Ackerman");

        assertEquals("Ackerman", testContactService.getContact("12345").getLastName());
    }

    // Tests updating the phone number of an existing contact
    @Test
    public void testUpdatePhone() {
        // Create a contact service and add a valid contact
        ContactService testContactService = new ContactService();
        Contact testContact = createValidContact();
        testContactService.addContact(testContact);

        // Update the phone number and verify the new value
        testContactService.updatePhone("12345", "1234567890");

        assertEquals("1234567890", testContactService.getContact("12345").getPhone());
    }

    // Tests updating the address of an existing contact
    @Test
    public void testUpdateAddress() {
        // Create a contact service and add a valid contact
        ContactService testContactService = new ContactService();
        Contact testContact = createValidContact();
        testContactService.addContact(testContact);

        // Update the address and verify the new value
        testContactService.updateAddress("12345", "Shiganshina");

        assertEquals("Shiganshina", testContactService.getContact("12345").getAddress());
    }

    // Tests updating a contact ID that does not exist
    @Test
    public void testUpdateInvalidContact() {
        // Create an empty contact service
        ContactService testContactService = new ContactService();

        // Verify updating a missing contact ID throws an exception
        assertThrows(IllegalArgumentException.class, () -> {
            testContactService.updateFirstName("99999", "Levi");
        });
    }
}
