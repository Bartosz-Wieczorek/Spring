package org.example.people;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class PersonController {

    private final PersonService personService;

    public PersonController(PersonService personService) {
        this.personService = personService;
    }

    @GetMapping("/people")
    public String list(Model model) {
        model.addAttribute("people", personService.getPeople());
        return "people/list";
    }

    @GetMapping("/people/{id}")
    public String show(@PathVariable int id, Model model) {
        model.addAttribute("person", personService.getPerson(id));
        model.addAttribute("id", id);
        return "people/show";
    }
    @GetMapping("/people/new")
    public String newForm(Model model) {
        model.addAttribute("person", new Person());
        return "people/form";
    }

    @PostMapping("/people")
    public String create(@ModelAttribute Person person) {
        personService.addPerson(person);
        return "redirect:/people";
    }
}