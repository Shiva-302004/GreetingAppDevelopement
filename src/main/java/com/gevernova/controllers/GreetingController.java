package com.gevernova.controllers;


import com.gevernova.entity.Greeting;
import com.gevernova.services.GreetingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/greeting")
public class GreetingController {

    @Autowired
    private GreetingService service;

    // UC1, UC2, UC3
    @GetMapping
    public String getGreeting(
            @RequestParam(required = false) String firstName,
            @RequestParam(required = false) String lastName) {
        return service.getGreeting(firstName, lastName);
    }

    // UC4
    @PostMapping
    public Greeting saveGreeting(@RequestBody String message) {
        return service.saveGreeting(message);
    }

    // UC5
    @GetMapping("/{id}")
    public Greeting getGreetingById(@PathVariable long id) {
        return service.getGreetingById(id);
    }

    // UC6
    @GetMapping("/all")
    public List<Greeting> getAllGreetings() {
        return service.getAllGreetings();
    }

    // UC7
    @PutMapping("/{id}")
    public Greeting updateGreeting(@PathVariable long id,
                                   @RequestBody String message) {
        return service.updateGreeting(id, message);
    }

    // UC8
    @DeleteMapping("/{id}")
    public String deleteGreeting(@PathVariable long id) {
        service.deleteGreeting(id);
        return "Greeting deleted successfully";
    }
}

