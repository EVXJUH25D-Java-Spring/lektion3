package se.deved.lektion3.todo;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public class TodoRepository {

    // Här lagrar vi alla todos i minnet. I en riktig app hade vi använt en databas!
    // ArrayList är en dynamisk lista som kan växa/krympa.
    // Arrays.asList skapar en lista från de todos vi skickar in.
    // Detta är bara testdata så vi har något att jobba med från start.
    private final ArrayList<Todo> todos = new ArrayList<>(Arrays.asList(
            new Todo("Complete project proposal", new Date(2026, 0, 15)),
            new Todo("Review pull requests", new Date(2026, 0, 8)),
            new Todo("Schedule team meeting", new Date(2026, 0, 10)),
            new Todo("Update documentation", new Date(2026, 0, 20)),
            new Todo("Fix bug in authentication module", new Date(2026, 0, 9)),
            new Todo("Prepare quarterly report", new Date(2026, 0, 31)),
            new Todo("Refactor database queries", new Date(2026, 0, 25)),
            new Todo("Write unit tests for API endpoints", new Date(2026, 0, 12)),
            new Todo("Deploy to staging environment", new Date(2026, 0, 14)),
            new Todo("Conduct code review training", new Date(2026, 0, 18))
    ));
    
    public void save(Todo todo) {
        if (todos.contains(todo)) {
            return;
        }
        
        todos.add(todo);
    }
    
    public boolean remove(UUID todoId) {
        var todo = findById(todoId);
        if (todo.isEmpty()) {
            return false;
        }

        // .get() hämtar värdet ur Optional:en (vi vet att den finns eftersom isEmpty var false)
        // remove() tar bort objektet från listan
        todos.remove(todo.get());
        return true;
    }
    
    public List<Todo> findAll() {
        return new ArrayList<>(todos);
    }

    // En privat hjälpmetod för att hitta en todo baserat på ID
    // private betyder att den bara kan användas inne i denna klass
    // Optional<Todo> betyder att vi KANSKE hittar en todo, eller kanske inte
    // Detta är bättre än att returnera null, eftersom det tvingar oss att hantera båda fallen
    public Optional<Todo> findById(UUID todoId) {
        // Loopa igenom alla todos
        for (var todo : todos) {
            // equals() jämför två UUID:n för att se om de är samma
            // ANVÄND ALLTID .equals() för objekt, INTE == (== kollar om det är samma objekt i minnet)
            if (todo.getId().equals(todoId)) {
                // Hittade den! Returnera den wrappat i Optional
                return Optional.of(todo);
            }
        }

        // Hittade inte todo:n efter att ha kollat alla
        return Optional.empty();
    }
    
}
