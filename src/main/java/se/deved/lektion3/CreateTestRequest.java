package se.deved.lektion3;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

// DTO = Data Transfer Object
@Getter
@Setter
@AllArgsConstructor
public class CreateTestRequest {
    private int rating;
}
