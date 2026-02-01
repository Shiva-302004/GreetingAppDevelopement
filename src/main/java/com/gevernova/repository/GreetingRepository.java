package com.gevernova.repository;

import com.gevernova.entity.Greeting;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public class GreetingRepository {

    private final Map<Long, Greeting> greetingMap = new HashMap<>();
    private long counter = 1;

    // Save greeting (UC4)
    public Greeting save(String message) {
        Greeting greeting = new Greeting(counter++, message);
        greetingMap.put(greeting.getId(), greeting);
        return greeting;
    }

    // Find by ID (UC5)
    public Greeting findById(long id) {
        return greetingMap.get(id);
    }

    // Find all (UC6)
    public List<Greeting> findAll() {
        return new ArrayList<>(greetingMap.values());
    }

    // Update greeting (UC7)
    public Greeting update(long id, String message) {
        Greeting greeting = greetingMap.get(id);
        if (greeting != null) {
            greeting.setMessage(message);
        }
        return greeting;
    }

    // Delete greeting (UC8)
    public void delete(long id) {
        greetingMap.remove(id);
    }
}
