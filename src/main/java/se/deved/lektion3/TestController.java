package se.deved.lektion3;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

// Här är ett annat exempel på CONTROLLER-lagret!
// Precis som TodoController är detta en "receptionist" som tar emot HTTP requests.
//
// @RestController gör detta till en REST controller - samma som i TodoController.
// @RequiredArgsConstructor ger oss DEPENDENCY INJECTION via konstruktor.
// Notera att vi INTE har @RequestMapping här - det betyder att våra endpoints
// är på "root level" (t.ex. POST /create-test istället för POST /test/create-test)
@RestController
@RequiredArgsConstructor
public class TestController {

    // Här DEKLARERAR vi att vi behöver TestService, precis som TodoController behövde TodoService.
    // Spring INJICERAR TestService automatiskt när den skapar denna controller.
    // Detta är "Constructor Injection" - Lombok skapar konstruktorn, Spring kallar den med rätt bean.
    // Vi skapar ALDRIG själva en TestService med "new TestService(...)" - det är Springs jobb!
    private final TestService testService;

    // POST /create-test - Skapar ett nytt test
    // @PostMapping("/create-test") betyder att detta är endpoint POST /create-test
    // @RequestBody gör att Spring automatiskt omvandlar JSON från requesten till CreateTestRequest
    @PostMapping("/create-test")
    public ResponseEntity<?> createTest(@RequestBody CreateTestRequest request) {
        try {
            // Controllers jobb: Delegera till service! Vi validerar INTE här, det gör service.
            // Vi sparar INTE här, det gör repository. Controller är bara en "dörrvakt".
            var test = testService.createTest(request);
            return ResponseEntity.ok(test);
        } catch (Exception exception) {
            // Om något går fel (t.ex. dålig rating), returnera 400 Bad Request
            return ResponseEntity.badRequest().build();
        }
    }
}
