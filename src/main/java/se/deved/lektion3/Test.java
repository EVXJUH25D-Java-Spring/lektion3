package se.deved.lektion3;

import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

// Detta är vår MODEL-klass (eller "entity" om vi hade en databas).
// En model representerar ett objekt/koncept i vårt system - i det här fallet ett "Test" med rating.
// Models är "dumma" - de har bara data (fält) och ingen business logic.
// Jämför med Todo-klassen - båda är models som bara håller data!
//
// @Getter och @Setter från Lombok genererar automatiskt getter/setter-metoder.
// getRating(), setRating(), getId() etc. skapas automatiskt - vi slipper skriva dem!
@Getter
@Setter
public class Test {

    // ID:t är final - det sätts när objektet skapas och kan aldrig ändras.
    // Varje Test får ett unikt UUID, precis som varje Todo gjorde.
    private final UUID id;

    // Rating är det enda "riktiga" datat i denna enkla model.
    // Notera att vi INTE validerar rating här - det gör TestService!
    // Models ska vara "dumma" - validering är business logic och hör hemma i Service-lagret.
    private int rating;

    // Konstruktorn tar bara rating som parameter.
    // ID genereras automatiskt med UUID.randomUUID() - samma mönster som i Todo-klassen.
    public Test(int rating) {
        this.id = UUID.randomUUID();
        this.rating = rating;
    }
}
