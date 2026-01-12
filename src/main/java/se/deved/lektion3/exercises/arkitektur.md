## 1.

Du vill skapa ett API med en endpoint som kan användas för att ladda upp bilder. Följande steg behöver göras:

Hämta användare som skickade upp bild
Se till att användare har korrekt lösenord
Hämta in bild från användare
Se till att det som skickas in faktiskt är en bild
Gör om bild till ett format som Java förstår
Se till att bild har rätt storlek och format
Ladda upp bild till databas bland användarens data
Se till att uppladdningen lyckades
Skicka tillbaka status information till användaren (lyckades bilden laddas upp? gick något snett?)

### Controller

- Hämta användare som skickade upp bild: hämta ut ID eller token från request
- Hämta in bild från användare: användare skickar med bilden i requesten
- Gör om bild till ett format som Java förstår: Spring omvandlar format åt oss
- Se till att uppladdningen lyckades: användaren måste få info tillbaka om status
- Skicka tillbaka status information till användaren: detta är kommunikation och hanteras därför av controller

### Service

- Hämta användare som skickade upp bild: service behöver detta för validering och olika checks
- Se till att användare har korrekt lösenord: service ansvarar för validering
- Se till att det som skickas in faktiskt är en bild: service ansvarar för validering
- Gör om bild till ett format som Java förstår: service ansvarar för omvandling som logik (om inte Spring gör det)
- Se till att bild har rätt storlek och format: service ansvarar för validering
- Ladda upp bild till databas bland användarens data: service måste anropa repository
- Se till att uppladdningen lyckades: servicen får själva info om det lyckades eller inte

### Repository

- Hämta användare som skickade upp bild: hämta ut mer info om användaren i databasen
- Ladda upp bild till databas bland användarens data: repo ansvarar för datahantering

## 2.

Du vill skapa ett API med en endpoint som kan användas för att radera inlägg (låtsas att det är som facebook, reddit och instagram). Följande steg behöver göras:

Hämta användare som vill radera inlägg
Se till att användare har korrekt lösenord
Hämta in vilket inlägg de vill radera
Se till att inlägget finns
Se till att inlägget ägs av användaren
Se till att inlägges kan raderas
Radera inlägg från databas
Se till att raderingen lyckades
Skicka tillbaka status information till användaren (lyckades inlägget tas bort? gick något snett?)

### Controller

- Hämta användare som vill radera inlägg
- Hämta in vilket inlägg de vill radera
- Skicka tillbaka status information till användaren

### Service

- Hämta användare som vill radera inlägg
- Se till att användare har korrekt lösenord
- Hämta in vilket inlägg de vill radera: för att se om det finns
- Se till att inlägget finns
- Se till att inlägget ägs av användaren
- Se till att inlägges kan raderas
- Se till att raderingen lyckades

### Repository

- Hämta användare som vill radera inlägg
- Hämta in vilket inlägg de vill radera: se om det finns
- Se till att inlägget finns
- Se till att inlägget ägs av användaren
- Se till att inlägges kan raderas
- Radera inlägg från databas