
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

public class ContactTest {

    @Test
    void testValidContact() {
        Contact contact = new Contact(
            "12345", "Helen", "Smith",
            "2035551234", "123 Main Street"
        );

        assertEquals("12345", contact.getContactID());
        assertEquals("Helen", contact.getFirstName());
        assertEquals("Smith", contact.getLastName());
        assertEquals("2035551234", contact.getPhone());
        assertEquals("123 Main Street", contact.getAddress());
    }

    @Test
    void testInvalidContactID() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("12345678901", "Helen", "Smith",
                        "2035551234", "123 Main Street");
        });

        assertThrows(IllegalArgumentException.class, () -> {
            new Contact(null, "Helen", "Smith",
                        "2035551234", "123 Main Street");
        });
    }

    @Test
    void testInvalidFirstName() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("12345", "VeryLongFirstName", "Smith",
                        "2035551234", "123 Main Street");
        });

        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("12345", null, "Smith",
                        "2035551234", "123 Main Street");
        });
    }

    @Test
    void testInvalidLastName() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("12345", "Helen", "VeryLongLastName",
                        "2035551234", "123 Main Street");
        });

        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("12345", "Helen", null,
                        "2035551234", "123 Main Street");
        });
    }

    @Test
    void testInvalidPhone() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("12345", "Helen", "Smith",
                        "12345", "123 Main Street");
        });

        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("12345", "Helen", "Smith",
                        "203ABC1234", "123 Main Street");
        });

        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("12345", "Helen", "Smith",
                        null, "123 Main Street");
        });
    }

    @Test
    void testInvalidAddress() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("12345", "Helen", "Smith",
                        "2035551234",
                        "This address is definitely longer than thirty characters");
        });

        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("12345", "Helen", "Smith",
                        "2035551234", null);
        });
    }

    @Test
    void testUpdateContactFields() {
        Contact contact = new Contact(
            "12345", "Helen", "Smith",
            "2035551234", "123 Main Street"
        );

        contact.setFirstName("Sarah");
        contact.setLastName("Jones");
        contact.setPhone("2035555678");
        contact.setAddress("456 Oak Street");

        assertEquals("Sarah", contact.getFirstName());
        assertEquals("Jones", contact.getLastName());
        assertEquals("2035555678", contact.getPhone());
        assertEquals("456 Oak Street", contact.getAddress());
        assertEquals("12345", contact.getContactID());
    }

    @Test
    void testMaximumFieldLengths() {
        Contact contact = new Contact(
            "1234567890",
            "1234567890",
            "ABCDEFGHIJ",
            "2035551234",
            "123456789012345678901234567890"
        );

        assertEquals(10, contact.getContactID().length());
        assertEquals(10, contact.getFirstName().length());
        assertEquals(10, contact.getLastName().length());
        assertEquals(30, contact.getAddress().length());
    }

    @Test
    void testPhoneTooLong() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("12345", "Helen", "Smith",
                        "20355512345", "123 Main Street");
        });
    }

    @Test
    void testInvalidFieldUpdates() {
        Contact contact = new Contact(
            "12345", "Helen", "Smith",
            "2035551234", "123 Main Street"
        );

        assertThrows(IllegalArgumentException.class,
            () -> contact.setFirstName(null));

        assertThrows(IllegalArgumentException.class,
            () -> contact.setLastName("VeryLongLastName"));

        assertThrows(IllegalArgumentException.class,
            () -> contact.setPhone("123"));

        assertThrows(IllegalArgumentException.class,
            () -> contact.setAddress(null));

        // Invalid updates should not change existing values
        assertEquals("Helen", contact.getFirstName());
        assertEquals("Smith", contact.getLastName());
        assertEquals("2035551234", contact.getPhone());
        assertEquals("123 Main Street", contact.getAddress());
    }
}
