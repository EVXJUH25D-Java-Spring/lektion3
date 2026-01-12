package se.deved.lektion3;

// DEPENDENCY INJECTION - Snabb översikt:
// DI = Dependency Injection - mönstret där Spring ger oss dependencies istället för att vi skapar dem själva
// Beans = dependencies - objekt som Spring skapar och hanterar åt oss
// @Autowired = en av flera sätt att få injection (vi använder @RequiredArgsConstructor istället, vilket är bättre!)

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

// Detta är SERVICE-lagret! Precis som TodoService är detta "hjärnan".
// @Service markerar att detta är en service-klass och gör den till en bean.
// Spring kommer att skapa EN instans av TestService som kan injiceras i andra klasser.
// @RequiredArgsConstructor ger oss DEPENDENCY INJECTION via konstruktor igen!
// Lombok skapar konstruktorn, Spring kallar den med TestRepository.
@Service
@RequiredArgsConstructor
public class TestService {

    // Här får vi TestRepository INJICERAT från Spring.
    // Vi deklarerar bara att vi behöver den - Spring fixar resten!
    // Detta är dependency chain: TestController -> TestService -> TestRepository
    // Varje klass har sitt ansvar: Controller=HTTP, Service=Business Logic, Repository=Data
    private final TestRepository testRepository;
    
    // BUSINESS LOGIC ligger här! Precis som TodoService validerar vi data och tillämpar regler.
    // Service-lagrets ansvar: Validera, applicera affärsregler, koordinera med repository.
    public Test createTest(CreateTestRequest request) {
        // Här är en BUSINESS RULE: Rating måste vara mellan 1 och 10.
        // Detta är services ansvar, inte controllers eller repositorys!
        if (request.getRating() <= 0 || request.getRating() > 10) {
            throw new IllegalArgumentException("Rating must be between 1 and 10");
        }

        // När valideringen är klar skapar vi objektet och ber repository spara det.
        // Service koordinerar, men gör inte själva datalagringen - det är repositorys jobb!
        var test = new Test(request.getRating());
        testRepository.save(test);
        return test;
    }
}
