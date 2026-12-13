
import java.util.HashMap;
import java.util.Map;

public class ContactService {

    private final Map<String, Contact> contacts = new HashMap<>();

    // Add a new contact with a unique ID
    public void addContact(Contact contact) {
        if (contact == null) {
            throw new IllegalArgumentException("Contact cannot be null");
        }

        if (contacts.containsKey(contact.getContactID())) {
            throw new IllegalArgumentException("Contact ID already exists");
        }

        contacts.put(contact.getContactID(), contact);
    }

    // Delete a contact using its ID
    public void deleteContact(String contactID) {
        if (!contacts.containsKey(contactID)) {
            throw new IllegalArgumentException("Contact not found");
        }

        contacts.remove(contactID);
    }

    // Find a contact using its ID
    public Contact getContact(String contactID) {
        return contacts.get(contactID);
    }

    // Update a contact's first name
    public void updateFirstName(String contactID, String firstName) {
        getExistingContact(contactID).setFirstName(firstName);
    }

    // Update a contact's last name
    public void updateLastName(String contactID, String lastName) {
        getExistingContact(contactID).setLastName(lastName);
    }

    // Update a contact's phone number
    public void updatePhone(String contactID, String phone) {
        getExistingContact(contactID).setPhone(phone);
    }

    // Update a contact's address
    public void updateAddress(String contactID, String address) {
        getExistingContact(contactID).setAddress(address);
    }

    // Check that a contact exists before updating it
    private Contact getExistingContact(String contactID) {
        Contact contact = contacts.get(contactID);

        if (contact == null) {
            throw new IllegalArgumentException("Contact not found");
        }

        return contact;
    }
    
}
