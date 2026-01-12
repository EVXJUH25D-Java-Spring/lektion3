package se.deved.lektion3.exercises;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
public class ExerciseController {

    // Övning 1
    @GetMapping("/exercise1")
    public String exercise1() {
        return "Hello World!";
    }

    // Övning 2
    @GetMapping("/exercise2")
    public Exercise2Response exercise2() {
        return new Exercise2Response("Hello World!");
    }

    // Övning 2
    @Getter
    @Setter
    @AllArgsConstructor
    public static class Exercise2Response {
        private String message;
    }

    // Övning 3
    @GetMapping("/exercise3")
    public ResponseEntity<String> exercise3() {
        return ResponseEntity.status(HttpStatus.OK)
                .contentType(MediaType.TEXT_HTML)
                .body("<!doctype html>\n" +
                        "<html>\n" +
                        "  <head></head>\n" +
                        "  <body>\n" +
                        "    <h1>Welcome!</h1>\n" +
                        "    <script>\n" +
                        "      alert(\"Hello World!\");\n" +
                        "    </script>\n" +
                        "  </body>\n" +
                        "</html>");
    }

    // Övning 4
    @GetMapping("/exercise4/{name}")
    public String exercise4(@PathVariable String name) {
        return "Hello, " + name;
    }

    // Övning 5
    @GetMapping("/exercise5/{name}")
    public Exercise5Response exercise5(@PathVariable String name) {
        return new Exercise5Response("Hello, " + name + ".");
    }

    @Getter
    @Setter
    @AllArgsConstructor
    public static class Exercise5Response {
        private String message;
    }

    // Övning 6
    @GetMapping("/exercise6")
    public int exercise6(@RequestParam int a, @RequestParam int b) {
        return a + b;
    }

    // Övning 7
    @GetMapping("/exercise7/{operation}")
    public ResponseEntity<Exercise7Response> exercise7(
            @PathVariable String operation,
            @RequestBody Exercise7Request request
    ) {
        int result = 0;
        switch (operation) {
            case "addition":
                result = request.firstNumber + request.secondNumber;
                break;
            case "subtraction":
                result = request.firstNumber - request.secondNumber;
                break;
            case "multiplication":
                result = request.firstNumber * request.secondNumber;
                break;
            case "division":
                result = request.firstNumber / request.secondNumber;
                break;
            default:
                return ResponseEntity.badRequest().build();
        }

        return ResponseEntity.ok(new Exercise7Response(
                operation,
                request.firstNumber,
                request.secondNumber,
                result
        ));
    }

    @Getter
    @Setter
    @AllArgsConstructor
    public static class Exercise7Response {
        private String operation;
        private int firstNumber;
        private int secondNumber;
        private int result;
    }

    @Getter
    @Setter
    @AllArgsConstructor
    public static class Exercise7Request {
        private int firstNumber;
        private int secondNumber;
    }

    // Övning 8
    private int exercise8Counter = 0;
    @PutMapping("/exercise8")
    public int exercise8() {
        return ++exercise8Counter;
    }
}
