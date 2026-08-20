## GitHub About

> A Java Swing football quiz game where players answer Mourinho-themed questions, earn points, save their scores, and compete on a persistent leaderboard.

---

# Hedge Your Bet

**Hedge Your Bet** is a Java Swing football quiz game where players test their knowledge of football clubs and José Mourinho's managerial career.

Players enter their name before starting the quiz, answer five multiple-choice questions, and earn points based on how accurately they select their answers. Scores are saved to a local file, allowing multiple players to appear on a leaderboard.

## Features

* Player name input before starting the quiz
* Five football-related questions
* Three answer choices per question
* Multiple-answer selection using checkboxes
* Question progress indicator
* Score displayed throughout the quiz
* Feedback after each question
* Final score out of 25
* Player scores saved to `scores.txt`
* Persistent leaderboard
* Leaderboard sorted from highest to lowest score
* Displays the top 10 scores
* Simple white Java Swing graphical interface

## Scoring System

The game rewards players for selecting the correct answer while avoiding unnecessary selections.

| Selection                                            | Points |
| ---------------------------------------------------- | -----: |
| One answer selected and it is correct                |      5 |
| Two answers selected, including the correct answer   |      2 |
| Three answers selected, including the correct answer |      1 |
| Correct answer not selected                          |      0 |

The maximum possible score is **25 points**.

## Quiz Topics

The questions are based mainly on José Mourinho's managerial career and include topics such as:

* Chelsea
* Real Madrid
* Inter Milan
* UEFA Champions League
* Serie A
* Premier League
* Mourinho's major achievements

## Leaderboard

After a player completes the quiz, their name and score are saved to:

```text
scores.txt
```

For example:

```text
John,20
Sarah,25
David,18
Michael,22
```

The leaderboard reads these scores and sorts them from highest to lowest.

Example:

```text
HEDGE YOUR BET - LEADERBOARD

1. Sarah - 25 points
2. Michael - 22 points
3. John - 20 points
4. David - 18 points
```

The leaderboard displays up to the **top 10 scores**.

## Technologies Used

* Java
* Java Swing
* Java AWT
* Java NIO
* File handling
* Event handling
* Arrays
* Object-oriented programming

## How the Application Works

### 1. Enter Player Name

When the application starts, the player is asked to enter their name.

### 2. Answer Questions

The player is presented with five football questions and three possible answers for each question.

### 3. Submit Answers

The player selects one or more answers and clicks **SUBMIT**.

The application calculates the points based on the number of answers selected and whether the correct answer was included.

### 4. Complete the Quiz

After all five questions, the player's final score is displayed.

### 5. Save the Score

The player's name and score are automatically added to `scores.txt`.

### 6. View the Leaderboard

Players can select the **LEADERBOARD** button to see the highest scores.

## Project Structure

```text
HedgeYourBet/
│
├── src/
│   └── main/
│       └── java/
│           └── com/
│               └── mycompany/
│                   └── hedgeyourbet/
│                       └── HedgeYourBet.java
│
├── scores.txt
└── README.md
```

> `scores.txt` is created automatically when the first player completes the quiz.

## Running the Project

1. Clone or download the repository.
2. Open the project in a Java IDE such as NetBeans.
3. Make sure Java is installed.
4. Build the project.
5. Run `HedgeYourBet.java`.
6. Enter your name.
7. Complete the five questions.
8. View the leaderboard to compare scores.

## Future Improvements

Possible future additions include:

* More quiz questions
* Different football categories
* Difficulty levels
* A countdown timer
* Football club logos
* Improved leaderboard design
* Player statistics
* Multiple quiz categories
* High-score records
* A reset leaderboard option
* Database storage instead of a text file

## Author

Developed as a Java programming project to practise graphical user interfaces, event handling, file handling, arrays, conditional logic, and object-oriented programming.
