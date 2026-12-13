
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class ContactServiceTest {

    private ContactService service;
    private Contact contact;

    @BeforeEach
    void setUp() {
        service = new ContactService();
        contact = new Contact(
            "12345", "Helen", "Smith",
            "2035551234", "123 Main Street"
        );
        service.addContact(contact);
    }

    @Test
    void testAddContact() {
        assertEquals(contact, service.getContact("12345"));
    }

    @Test
    void testDuplicateContactID() {
        Contact duplicate = new Contact(
            "12345", "Sarah", "Jones",
            "2035555678", "456 Oak Street"
        );

        assertThrows(IllegalArgumentException.class,
            () -> service.addContact(duplicate));
    }

    @Test
    void testDeleteContact() {
        service.deleteContact("12345");
        assertNull(service.getContact("12345"));
    }

    @Test
    void testDeleteNonexistentContact() {
        assertThrows(IllegalArgumentException.class,
            () -> service.deleteContact("99999"));
    }

    @Test
    void testUpdateFirstName() {
        service.updateFirstName("12345", "Sarah");
        assertEquals("Sarah",
            service.getContact("12345").getFirstName());
    }

    @Test
    void testUpdateLastName() {
        service.updateLastName("12345", "Jones");
        assertEquals("Jones",
            service.getContact("12345").getLastName());
    }

    @Test
    void testUpdatePhoneAndAddress() {
        service.updatePhone("12345", "2035555678");
        service.updateAddress("12345", "456 Oak Street");

        assertEquals("2035555678",
            service.getContact("12345").getPhone());

        assertEquals("456 Oak Street",
            service.getContact("12345").getAddress());
    }

    @Test
    void testUpdateNonexistentContact() {
        assertThrows(IllegalArgumentException.class,
            () -> service.updateFirstName("99999", "Sarah"));

        assertThrows(IllegalArgumentException.class,
            () -> service.updateLastName("99999", "Jones"));

        assertThrows(IllegalArgumentException.class,
            () -> service.updatePhone("99999", "2035555678"));

        assertThrows(IllegalArgumentException.class,
            () -> service.updateAddress("99999", "456 Oak Street"));
    }
}
