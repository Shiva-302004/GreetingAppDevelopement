package com.gevernova.services;


import com.gevernova.entity.Greeting;
import com.gevernova.repository.GreetingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GreetingServiceImpl implements GreetingService {

    @Autowired
    private GreetingRepository repository;

    // UC1, UC2, UC3
    @Override
    public String getGreeting(String firstName, String lastName) {
        if (firstName != null && lastName != null) {
            return "Hello " + firstName + " " + lastName;
        } else if (firstName != null) {
            return "Hello " + firstName;
        } else if (lastName != null) {
            return "Hello " + lastName;
        }
        return "Hello World";
    }

    // UC4
    @Override
    public Greeting saveGreeting(String message) {
        return repository.save(message);
    }

    // UC5
    @Override
    public Greeting getGreetingById(long id) {
        return repository.findById(id);
    }

    // UC6
    @Override
    public List<Greeting> getAllGreetings() {
        return repository.findAll();
    }

    // UC7
    @Override
    public Greeting updateGreeting(long id, String message) {
        return repository.update(id, message);
    }

    // UC8
    @Override
    public void deleteGreeting(long id) {
        repository.delete(id);
    }
}

