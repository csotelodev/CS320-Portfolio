import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

// Unit tests for the Contact class
// Verifies valid object creation and validation requirements
public class ContactTest {

    // Tests successful creation of a valid Contact object
    @Test
    public void testContactCreation() {
        // Create a valid contact object
        Contact testContact = new Contact("12345", "Carlos", "Sotelo", "5759215193", "2014 Forest Hills Dr");

        // Verify all getter methods return the expected values
        assertEquals("12345", testContact.getContactId());
        assertEquals("Carlos", testContact.getFirstName());
        assertEquals("Sotelo", testContact.getLastName());
        assertEquals("5759215193", testContact.getPhone());
        assertEquals("2014 Forest Hills Dr", testContact.getAddress());
    }

    // Tests invalid contact ID values
    @Test
    public void testInvalidContactId() {
        // Verify null contact ID throws an exception
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact(null, "Carlos", "Sotelo", "5759215193", "2014 Forest Hills Dr");
        });

        // Verify contact ID longer than 10 characters throws an exception
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("12345678901", "Carlos", "Sotelo", "5759215193", "2014 Forest Hills Dr");
        });
    }

    // Tests invalid first name values
    @Test
    public void testInvalidFirstName() {
        // Verify null first name throws an exception
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("12345", null, "Sotelo", "5759215193", "2014 Forest Hills Dr");
        });

        // Verify first name longer than 10 characters throws an exception
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("12345", "CarlosLongg", "Sotelo", "5759215193", "2014 Forest Hills Dr");
        });
    }

    // Tests invalid last name values
    @Test
    public void testInvalidLastName() {
        // Verify null last name throws an exception
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("12345", "Carlos", null, "5759215193", "2014 Forest Hills Dr");
        });

        // Verify last name longer than 10 characters throws an exception
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("12345", "Carlos", "SoteloLongg", "5759215193", "2014 Forest Hills Dr");
        });
    }

    // Tests invalid phone number values
    @Test
    public void testInvalidPhone() {
        // Verify null phone number throws an exception
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("12345", "Carlos", "Sotelo", null, "2014 Forest Hills Dr");
        });

        // Verify phone number shorter than 10 digits throws an exception
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("12345", "Carlos", "Sotelo", "575921519", "2014 Forest Hills Dr");
        });

        // Verify phone number longer than 10 digits throws an exception
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("12345", "Carlos", "Sotelo", "57592151933", "2014 Forest Hills Dr");
        });

        // Verify non-numeric phone number throws an exception
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("12345", "Carlos", "Sotelo", "575921519A", "2014 Forest Hills Dr");
        });
    }

    // Tests invalid address values
    @Test
    public void testInvalidAddress() {
        // Verify null address throws an exception
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("12345", "Carlos", "Sotelo", "5759215193", null);
        });

        // Verify address longer than 30 characters throws an exception
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("12345", "Carlos", "Sotelo", "5759215193", "1234567890123456789012345678901");
        });
    }

}
