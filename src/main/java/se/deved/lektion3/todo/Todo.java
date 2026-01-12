package se.deved.lektion3.todo;

import lombok.Getter;
import lombok.Setter;

import java.util.Date;
import java.util.UUID;

// Detta är vår "model"-klass (eller "entity" om vi hade en databas).
// Den representerar en Todo-uppgift i vårt system.
// @Getter och @Setter är Lombok annotations som automatiskt genererar
// getter- och setter-metoder för alla fält. Det sparar massor av kod!
// Utan Lombok hade vi behövt skriva getTitle(), setTitle(), etc. för alla fält.
@Getter
@Setter
public class Todo {

    // final betyder att värdet inte kan ändras efter att objektet skapats.
    // ID:t ska aldrig ändras, så vi gör det final.
    private final UUID id;
    private String title;
    private Date deadline;
    private boolean completed;

    // Konstruktor som tar emot bara title och deadline.
    // ID skapas automatiskt med UUID.randomUUID() - ger ett unikt ID varje gång.
    // completed startar alltid som false - en ny todo är ju inte klar än!
    public Todo(String title, Date deadline) {
        this.id = UUID.randomUUID();
        this.completed = false;
        this.title = title;
        this.deadline = deadline;
    }
}
