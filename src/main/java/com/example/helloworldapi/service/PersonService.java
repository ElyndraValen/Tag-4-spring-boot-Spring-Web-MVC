package com.example.helloworldapi.service;

import com.example.helloworldapi.model.Person;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

/**
 * PersonService - Business-Logik für Person CRUD
 * 
 * Dieser Service wird von BEIDEN Controllern genutzt:
 * - PersonController (REST API)
 * - PersonViewController (HTML Interface)
 * 
 * Best Practice: Ein Service, mehrere Interfaces!
 * 
 * @author Elyndra Valen, Java Fleet Systems Consulting
 */
@Service
public class PersonService {

    private final List<Person> persons = new ArrayList<>();
    private long nextId = 1;

    public PersonService() {
        // Initialisiere mit Test-Daten
        persons.add(new Person(nextId++, "Elyndra", "Valen", "elyndra.valen@java-fleet.com", "+49-151-12345678"));
        persons.add(new Person(nextId++, "Marcus", "Weber", "marcus.weber@java-fleet.com", "0151-87654321"));
        persons.add(new Person(nextId++, "Nova", "Trent", "nova.trent@java-fleet.com", "+49 152 98765432"));
    }

    /**
     * Gibt alle Personen zurück
     */
    public List<Person> getAllPersons() {
        return new ArrayList<>(persons);
    }

    /**
     * Gibt eine Person nach ID zurück
     * @param id Die ID der Person
     * @return Person oder null
     */
    public Person getPersonById(Long id) {
        return persons.stream()
                .filter(p -> p.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    /**
     * Erstellt eine neue Person
     * @param person Die zu erstellende Person
     * @return Die erstellte Person mit ID
     */
    public Person createPerson(Person person) {
        person.setId(nextId++);
        persons.add(person);
        return person;
    }

    /**
     * Aktualisiert eine existierende Person
     * @param id Die ID der Person
     * @param updatedPerson Die neuen Daten
     * @return Die aktualisierte Person oder null
     */
    public Person updatePerson(Long id, Person updatedPerson) {
        Person person = getPersonById(id);
        if (person != null) {
            person.setFirstname(updatedPerson.getFirstname());
            person.setLastname(updatedPerson.getLastname());
            person.setEmail(updatedPerson.getEmail());
            person.setPhone(updatedPerson.getPhone());
            return person;
        }
        return null;
    }

    /**
     * Löscht eine Person
     * @param id Die ID der Person
     * @return true wenn erfolgreich, false wenn nicht gefunden
     */
    public boolean deletePerson(Long id) {
        return persons.removeIf(p -> p.getId().equals(id));
    }
}
