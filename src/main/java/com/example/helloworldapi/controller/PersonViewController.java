package com.example.helloworldapi.controller;

import com.example.helloworldapi.model.Person;
import com.example.helloworldapi.service.PersonService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.propertyeditors.StringTrimmerEditor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.WebDataBinder;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

/**
 * PersonViewController - HTML-Interface für Person CRUD
 * 
 * Features:
 * - Alle CRUD-Operationen (Create, Read, Update, Delete)
 * - Production-Ready Validation
 * - Whitespace-Trimming (@InitBinder)
 * - Professional Error-Handling (404)
 * - Nutzt denselben PersonService wie die REST API
 * 
 * @author Elyndra Valen, Java Fleet Systems Consulting
 */
@Controller
@RequiredArgsConstructor
public class PersonViewController {

    private final PersonService personService;

    /**
     * Whitespace-Trimming für alle Formulare
     * true = leere Strings werden zu null (wichtig für @NotBlank!)
     */
    @InitBinder
    public void initBinder(WebDataBinder binder) {
        StringTrimmerEditor stringTrimmer = new StringTrimmerEditor(true);
        binder.registerCustomEditor(String.class, stringTrimmer);
    }

    /**
     * GET /persons - Liste aller Personen
     */
    @GetMapping("/persons")
    public String showPersonList(Model model) {
        model.addAttribute("persons", personService.getAllPersons());
        return "persons-list";
    }

    /**
     * GET /persons/{id} - Details einer Person
     */
    @GetMapping("/persons/{id}")
    public String showPersonDetails(@PathVariable Long id, Model model) {
        Person person = personService.getPersonById(id);
        if (person == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Person nicht gefunden");
        }
        model.addAttribute("person", person);
        return "person-details";
    }

    /**
     * GET /persons/new - Formular zum Erstellen
     */
    @GetMapping("/persons/new")
    public String showCreateForm(Model model) {
        model.addAttribute("person", new Person());
        return "person-form";
    }

    /**
     * POST /persons/new - Neue Person speichern
     */
    @PostMapping("/persons/new")
    public String createPerson(@Valid @ModelAttribute Person person, BindingResult result) {
        if (result.hasErrors()) {
            return "person-form";
        }
        personService.createPerson(person);
        return "redirect:/persons";
    }

    /**
     * GET /persons/{id}/edit - Formular zum Bearbeiten
     */
    @GetMapping("/persons/{id}/edit")
    public String showEditForm(@PathVariable Long id, Model model) {
        Person person = personService.getPersonById(id);
        if (person == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Person nicht gefunden");
        }
        model.addAttribute("person", person);
        return "person-edit-form";
    }

    /**
     * POST /persons/{id}/edit - Person aktualisieren
     */
    @PostMapping("/persons/{id}/edit")
    public String updatePerson(@PathVariable Long id, 
                              @Valid @ModelAttribute Person person, 
                              BindingResult result) {
        if (result.hasErrors()) {
            return "person-edit-form";
        }
        personService.updatePerson(id, person);
        return "redirect:/persons/" + id;
    }

    /**
     * POST /persons/{id}/delete - Person löschen
     */
    @PostMapping("/persons/{id}/delete")
    public String deletePerson(@PathVariable Long id) {
        personService.deletePerson(id);
        return "redirect:/persons";
    }
}
