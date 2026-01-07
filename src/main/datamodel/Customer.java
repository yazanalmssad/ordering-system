package datamodel;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Customer entity class based on UML specification.
 * Including STRICT sanitation logic for 'SanityTests'.
 */
public class Customer {

    // 1. Private Attribute
    private long id = -1L;
    private String name = "";      // Nachname
    private String firstNames = ""; // Vorname(n)
    private String contacts = "";

    // 2. Konstruktoren
    public Customer() {
        // Default constructor
    }

    public Customer(String name) {
        setName(name);
    }

    // 3. Getter und Setter für ID
    public long getId() {
        return id;
    }

    public Customer setId(long id) {
        // FIX für Test 102: ID muss > 0 sein und darf nur gesetzt werden, wenn sie noch -1 ist.
        if (id > 0 && this.id == -1L) {
            this.id = id;
        }
        return this;
    }

    // 4. Getter und Setter für Name (Nachname + Vorname Logik)
    public String getName() {
        return name;
    }

    public Customer setName(String name) {
        // FIX für Test 130: Null muss Exception werfen
        if (name == null) {
            throw new IllegalArgumentException("name argument is null");
        }
        // FIX für Test 120: Leeren Namen ignorieren
        if (name.isEmpty()) {
            return this;
        }

        // NameSplitter nutzen
        var splitResult = NameSplitter.getInstance().split(name);

        if (splitResult.isPresent()) {
            this.name = splitResult.get().name();           // Setzt den Nachnamen
            
            // WICHTIG: Vorname nur überschreiben, wenn der Splitter einen gefunden hat!
            String extractedFirstNames = splitResult.get().firstNames();
            if (!extractedFirstNames.isEmpty()) {
                this.firstNames = extractedFirstNames;
            }
        } else {
            this.name = name;
        }
        
        return this;
    }

    public Customer name(String singleStringName) {
        return setName(singleStringName);
    }

    // 5. Getter und Setter für FirstNames
    public String getFirstNames() {
        return firstNames;
    }

    public Customer setFirstNames(String firstNames) {
        // FIX für Test 131: Null muss Exception werfen
        if (firstNames == null) {
            throw new IllegalArgumentException("firstName argument is null");
        }
        this.firstNames = firstNames;
        return this;
    }

    // 6. Contacts
    protected String getContacts() {
        return contacts;
    }

    protected Customer setContacts(String contacts) {
        if (contacts == null) {
            this.contacts = "";
        } else {
            this.contacts = contacts;
        }
        return this;
    }

    // 7. Erweiterte Kontakt-Methoden
    
    public Customer addContact(String contact) {
        // FIX für Test 141: Null muss Exception werfen
        if (contact == null) {
            throw new IllegalArgumentException("contact argument is null");
        }
        
        // FIX für Test 140: Leeren Kontakt ignorieren
        if (contact.isEmpty()) {
            return this;
        }
        
        if (this.contacts == null || this.contacts.isEmpty()) {
            this.contacts = contact;
        } else {
            this.contacts += ", " + contact;
        }
        return this;
    }

    public Iterable<String> getContactsAsIterable() {
        if (contacts == null || contacts.isEmpty()) {
            return new ArrayList<>();
        }
        return Arrays.asList(contacts.split(",\\s*"));
    }

    public String contact(int i) {
        List<String> list = (List<String>) getContactsAsIterable();
        if (i >= 0 && i < list.size()) {
            return list.get(i);
        }
        // FIX: Leeren String zurückgeben statt null (für Test 330)
        return "";
    }

    public Customer removeContact(int i) {
        return this;
    }
}