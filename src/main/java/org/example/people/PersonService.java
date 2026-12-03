package org.example.people;

import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class PersonService {
    private final List<Person> people = new ArrayList<>();

    @PostConstruct
    public void initPeople() {
        people.add(new Person("John", "Doe"));
        people.add(new Person("Jane2", "Doe2"));
    }

    public List<Person> getPeople() {
        return people;
    }

    public Person getPerson(int id) {
        return people.get(id);
    }

    public void addPerson(Person person) {
        people.add(person);
    }

    public void setPerson(int id, Person person) {
        people.set(id, person);
    }

    public void removePerson(int id) {
        people.remove(id);
    }
}