THE WRECK OF WINDWARD KEY

What this is
------------
A complete playable console adventure game for beginning Java students.
The game uses a nautical shipwreck theme and ties progress to Java questions.
Students explore an island, collect items, relight a lighthouse, and repair a dinghy.

Files
-----
src/com/pluralsight/ShipwreckAdventureGame.java
src/com/pluralsight/Player.java
src/com/pluralsight/Dinghy.java

Why this version fits a beginning course
----------------------------------------
This project intentionally stays basic:
- console input with Scanner
- String input with nextLine()
- if / else logic
- switch for the main menu
- while loop for the game loop
- arrays for multiple-choice options and inventory storage
- static helper methods in the main game class
- simple classes with private fields and getters/setters
- one derived boolean getter in Dinghy: isReadyToLaunch()
- StringBuilder for formatted inventory and missing-item text

How to compile and run
----------------------
From the shipwreck-adventure-basic folder:

1. Compile
   javac -d out src/com/pluralsight/*.java

2. Run
   java -cp out com.pluralsight.ShipwreckAdventureGame

Suggested classroom uses
------------------------
1. Play as a whole class and have students vote on answers.
2. Ask students to add a new island location and a new Java question.
3. Ask students to add a new item to the inventory.
4. Ask students to change the wrong-answer penalty.
5. Ask students to refactor the inventory from String[] to ArrayList later in the course.
6. Ask students to create a Boat or Lighthouse class as an OOP extension.

Easy extension ideas
--------------------
- Add more questions from Strings, methods, constructors, and arrays.
- Add a score file once file I/O is covered.
- Add random events once Math.random() is covered.
- Add a save/load feature later in the course.
- Turn locations into separate classes after OOP is introduced.
