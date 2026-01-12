package se.deved.lektion3;

import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

// Detta är REPOSITORY-lagret - det understa lagret i vår tre-lagers arkitektur!
// Repositorys ansvar: Hantera data, spara och hämta objekt. Tänk "databaslager".
//
// @Repository är Springs annotation för att markera detta som ett repository.
// Den gör klassen till en bean så Spring kan injicera den i andra klasser (som TestService).
// I en riktig app hade repository pratat med en databas (t.ex. via JPA/Hibernate).
// Här använder vi bara en ArrayList för enkelhetens skull, men principen är densamma!
@Repository
public class TestRepository {

    // Här lagrar vi alla Test-objekt i minnet (i en lista).
    // I en riktig app hade detta varit t.ex. en databas-tabell.
    // Repository är ansvarig för hur data lagras - Service och Controller bryr sig inte om detaljerna!
    private final List<Test> tests = new ArrayList<>();

    // Save-metoden lägger till ett Test-objekt i vår "databas" (listan).
    // Repository har inga regler eller validering - det är Services jobb!
    // Repository gör bara det enkla: "ta emot objekt, spara objekt".
    public void save(Test test) {
        this.tests.add(test);
    }
}
