# MonstersApp 

This is a MVVM structured Android project based on Kotlin and it contains the following technologies within:

- [MVVM structure]

- [Retrofit and coroutines]

- [Dagger Hilt - Dependency Injection]

- [Unit Test, and Instrumented Test]

---

- [API]
I have my local API configured inside the project, this will serve all the endpoints necessary 
- for the proper operation of the app.

- [ENDPOINTS]
- GET /monsters: returns all the needed info for the monster's list.
Example Response
JSON

- [ { "id": "monster-1", "name": "Monster 1", "attack": 60, "defense": 40, "hp": 10, "speed": 80, "type": "Type", "imageUrl": "image url" } ]

- POST /battle: receives a body with monster ids and returns the battle result.
Example Request Body
JSON
{ "monster1Id": "monster-1", "monster2Id": "monster-2" }

Example Response
JSON 
- { "winner": { "id": "monster-1", "name": "Monster 1", "attack": 60, "defense": 40, "hp": 10, "speed": 80, "type": "Type", "imageUrl": "image url" }, "tie": false }

- [PROJECT SET UP]
- You need to install Node.js on your machine. I recommend you use version v16.13.1 because it's the version I created the API app.


- - [RUNNING THE LOCAL SERVER]
- cd server
Install the dependencies.
npm i

- Start the server.
npm start

- Assemble the APK for the application.
./gradlew assembleDebug

- Launch the emulator and then install the APK.
./gradlew installDebug

- Depending the emulator you are running, you may have to change the IP address the app will 
perform the requests; you will have to change to your local IP address (not localhost or 127.0.0.1) 
inside the project. You can search for localhost and make the replacement on your IDE.