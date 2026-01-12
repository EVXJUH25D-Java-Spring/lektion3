1. 
   1. Start line, headers & body (start line består av metod, uri, version)
   2. Start line: metod, uri, version
   3. Query parameter (på grund av frågetecken ?)
   4. Path variabler
   5. En header med: Content-Type: application/json
   6. I GET requests kan man inte skicka med en body

2.
   1. Start line, headers & body (start line består av version, status kod, status meddelande)
   2. Start line: version, status kod, status meddelande
   3. 200 Ok, 500 Internal Server Error, 404 Not Found
   4. Headers, eller mer vanligt med en body
   5. En header med: Content-Type: application/json
   6. Content-Length

3. 
   1. POST, returnera en JSON body med info om användaren, eller bara 201 Created
   2. GET, returnera sökresultat i form av matrecept i JSON
   3. DELETE, returnera en JSON body med info om användaren, eller bara 204 No Content

4. 
   1. Authorization
   2. 403 Forbidden
   3. Om du som användare/klient ansvarar för en token, blir du en "bearer". Man brukar säga att man har en "Bearer token".

5. a

6. ```json
[
    {
        "_comment": "Detta är en kommentar, men undvik detta då det faktiskt parsas",
        "favoriteFood": "Tacos",
        "favoriteNumber": 8,
        "favoriteBoolean": true
    },
    {
        "favoriteFood": "Pannkakor",
        "favoriteNumber": 4,
        "favoriteBoolean": true
    },
    {
        "favoriteFood": "Hamburgare",
        "favoriteNumber": 56,
        "favoriteBoolean": false
    }
]
```

7. 
    - POST Register User
    - DELETE Delete User
    - PUT Update User (password, profil, email etc)
    - PUT Send Friend Request
    - PUT Change User Status
    - POST Create Post
    - POST Create Comment
    - PUT Like Post
    - PUT Like Comment
    - GET Search Users
    - GET Search Posts

8. 
    - POST Register User
    - DELETE Delete User
    - PUT Update User (password, profil, email etc)
    - POST Admin Create Product
    - POST Place Order
    - POST Create Wishlist

9.

GET /chats - Hämtar alla chattar som finns
Query params:
    - page
    - limit
    - title
    - members
Reponses:
    - 200 Ok, med chat JSON body
    - 404 Not Found, när title inte hittas
    - 400 Bad Request, om limit är för hög