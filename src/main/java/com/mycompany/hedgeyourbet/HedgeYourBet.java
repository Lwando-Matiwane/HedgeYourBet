package com.mycompany.hedgeyourbet;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class HedgeYourBet extends JFrame implements ActionListener {

    private static final String SCORE_FILE = "scores.txt";

    
    private final String[] choices = {
        "Real Madrid",
        "Chelsea",
        "Inter Milan"
    };


    private final String[] questions = {
        "Which club did Mourinho lead to a continental treble (league, domestic cup, and Champions League) in the 2009-10 season?",
        "Which club kicked off the 'Galácticos' era in 2000 by signing Luis Figo from bitter rivals Barcelona?",
        "Managed by Roberto Di Matteo, which club won its first-ever Champions League title in 2012, beating Bayern Munich on penalties?",
        "Which club won five consecutive Serie A titles between 2006 and 2010?",
        "Mourinho returned for a second spell at which club in 2013, having already won back-to-back Premier League titles there from 2005-06?"
    };

  
    private final String[] correctAnswers = {
        "Inter Milan",
        "Real Madrid",
        "Chelsea",
        "Inter Milan",
        "Chelsea"
    };

    private int currentQuestion = 0;
    private int totalScore = 0;


    private String playerName;

 
    private JLabel questionLabel;
    private JCheckBox[] checkBoxes;
    private JButton submitButton;
    private JButton leaderboardButton;
    private JLabel feedbackLabel;
    private JLabel scoreLabel;
    private JLabel questionNumberLabel;
    private JLabel playerLabel;

    public HedgeYourBet() {
        super("Hedge Your Bet");

        
        playerName = JOptionPane.showInputDialog(
            this,
            "Please enter your name:",
            "Player Name",
            JOptionPane.QUESTION_MESSAGE
        );

        if (playerName == null || playerName.trim().isEmpty()) {
            playerName = "Player";
        }

        playerName = playerName.trim();

        buildUI();
        loadQuestion();
    }

    private void buildUI() {

       

        setTitle("Hedge Your Bet");
        setSize(700, 560);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

     

        JPanel mainPanel = new JPanel(
            new BorderLayout(15, 15)
        );

        mainPanel.setBorder(
            BorderFactory.createEmptyBorder(
                20, 25, 20, 25
            )
        );

        mainPanel.setBackground(Color.WHITE);

        

        JPanel topPanel = new JPanel(
            new BorderLayout()
        );

        topPanel.setBackground(Color.WHITE);

        JLabel titleLabel = new JLabel(
            "HEDGE YOUR BET",
            SwingConstants.CENTER
        );

        titleLabel.setFont(
            new Font("Arial", Font.BOLD, 26)
        );

        titleLabel.setForeground(Color.BLACK);

        
        playerLabel = new JLabel(
            "Player: " + playerName
        );

        playerLabel.setFont(
            new Font("Arial", Font.PLAIN, 14)
        );

        playerLabel.setForeground(Color.BLACK);

        questionNumberLabel = new JLabel(
            "Question 1 of 5"
        );

        questionNumberLabel.setFont(
            new Font("Arial", Font.PLAIN, 14)
        );

        questionNumberLabel.setForeground(Color.BLACK);

        questionNumberLabel.setHorizontalAlignment(
            SwingConstants.RIGHT
        );

        JPanel playerTopPanel = new JPanel(
            new BorderLayout()
        );

        playerTopPanel.setBackground(Color.WHITE);

        playerTopPanel.add(
            playerLabel,
            BorderLayout.WEST
        );

        playerTopPanel.add(
            questionNumberLabel,
            BorderLayout.EAST
        );

        topPanel.add(
            titleLabel,
            BorderLayout.NORTH
        );

        topPanel.add(
            playerTopPanel,
            BorderLayout.SOUTH
        );

        mainPanel.add(
            topPanel,
            BorderLayout.NORTH
        );

      

        JPanel centerPanel = new JPanel(
            new BorderLayout(10, 15)
        );

        centerPanel.setBackground(Color.WHITE);

        centerPanel.setBorder(
            BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(
                    new Color(210, 210, 210),
                    1
                ),
                BorderFactory.createEmptyBorder(
                    20, 20, 20, 20
                )
            )
        );

        questionLabel = new JLabel();

        questionLabel.setFont(
            new Font("Arial", Font.BOLD, 20)
        );

        questionLabel.setForeground(
            new Color(35, 35, 35)
        );

        centerPanel.add(
            questionLabel,
            BorderLayout.NORTH
        );

    

        JPanel checkPanel = new JPanel(
            new GridLayout(3, 1, 10, 10)
        );

        checkPanel.setBackground(Color.WHITE);

        checkBoxes = new JCheckBox[3];

        for (int i = 0; i < 3; i++) {

            checkBoxes[i] = new JCheckBox(
                choices[i]
            );

            checkBoxes[i].setFont(
                new Font("Arial", Font.PLAIN, 17)
            );

            checkBoxes[i].setForeground(
                new Color(40, 40, 40)
            );

            checkBoxes[i].setBackground(
                Color.WHITE
            );

            checkBoxes[i].setFocusPainted(false);

            checkBoxes[i].setBorder(
                BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(
                        new Color(210, 210, 210),
                        1
                    ),
                    BorderFactory.createEmptyBorder(
                        10, 12, 10, 12
                    )
                )
            );

            checkPanel.add(checkBoxes[i]);
        }

        centerPanel.add(
            checkPanel,
            BorderLayout.CENTER
        );

        mainPanel.add(
            centerPanel,
            BorderLayout.CENTER
        );

        

        JPanel bottomPanel = new JPanel(
            new BorderLayout(10, 8)
        );

        bottomPanel.setBackground(Color.WHITE);

       
        feedbackLabel = new JLabel(" ");

        feedbackLabel.setFont(
            new Font("Arial", Font.BOLD, 14)
        );

        feedbackLabel.setForeground(Color.BLACK);

        
        scoreLabel = new JLabel(
            "Score so far: 0"
        );

        scoreLabel.setFont(
            new Font("Arial", Font.BOLD, 15)
        );

        scoreLabel.setForeground(Color.BLACK);

        
        JPanel informationPanel = new JPanel(
            new GridLayout(2, 1, 0, 3)
        );

        informationPanel.setBackground(Color.WHITE);

        informationPanel.add(feedbackLabel);
        informationPanel.add(scoreLabel);


        submitButton = new JButton("SUBMIT");

        submitButton.setFont(
            new Font("Arial", Font.BOLD, 15)
        );

        submitButton.setForeground(Color.BLACK);
        submitButton.setBackground(Color.WHITE);

        submitButton.setFocusPainted(false);

        submitButton.setBorder(
            BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(
                    Color.BLACK,
                    1
                ),
                BorderFactory.createEmptyBorder(
                    10, 25, 10, 25
                )
            )
        );

        submitButton.addActionListener(this);

     

        leaderboardButton = new JButton(
            "LEADERBOARD"
        );

        leaderboardButton.setFont(
            new Font("Arial", Font.PLAIN, 13)
        );

        leaderboardButton.setForeground(Color.BLACK);
        leaderboardButton.setBackground(Color.WHITE);

        leaderboardButton.setFocusPainted(false);

        leaderboardButton.setBorder(
            BorderFactory.createLineBorder(
                Color.BLACK,
                1
            )
        );

        leaderboardButton.addActionListener(e -> showLeaderboard());

        JPanel buttonPanel = new JPanel(
            new FlowLayout(
                FlowLayout.RIGHT,
                10,
                0
            )
        );

        buttonPanel.setBackground(Color.WHITE);

        buttonPanel.add(leaderboardButton);
        buttonPanel.add(submitButton);

        bottomPanel.add(
            informationPanel,
            BorderLayout.CENTER
        );

        bottomPanel.add(
            buttonPanel,
            BorderLayout.EAST
        );

        mainPanel.add(
            bottomPanel,
            BorderLayout.SOUTH
        );

        setContentPane(mainPanel);
    }

   

    private void loadQuestion() {

        questionLabel.setText(
            "<html><div style='width:600px'>" +
            (currentQuestion + 1) +
            ". " +
            questions[currentQuestion] +
            "</div></html>"
        );

        questionNumberLabel.setText(
            "Question " +
            (currentQuestion + 1) +
            " of " +
            questions.length
        );

        for (JCheckBox box : checkBoxes) {
            box.setSelected(false);
        }

        feedbackLabel.setText(" ");
    }


    @Override
    public void actionPerformed(ActionEvent e) {

        int selectedCount = 0;
        boolean correctSelected = false;

        for (int i = 0; i < 3; i++) {

            if (checkBoxes[i].isSelected()) {

                selectedCount++;

                if (choices[i].equals(
                    correctAnswers[currentQuestion]
                )) {
                    correctSelected = true;
                }
            }
        }

        if (selectedCount == 0) {

            JOptionPane.showMessageDialog(
                this,
                "Please select at least one answer."
            );

            return;
        }

     

        int points = 0;

        if (correctSelected) {

            if (selectedCount == 1) {
                points = 5;
            }
            else if (selectedCount == 2) {
                points = 2;
            }
            else if (selectedCount == 3) {
                points = 1;
            }
        }

        totalScore += points;

        scoreLabel.setText(
            "Score so far: " + totalScore
        );

        feedbackLabel.setText(
            "You earned " +
            points +
            " point(s) on that question."
        );

        currentQuestion++;



        if (currentQuestion < questions.length) {

            Timer timer = new Timer(
                1200,
                ev -> loadQuestion()
            );

            timer.setRepeats(false);
            timer.start();

        } else {

            submitButton.setEnabled(false);

            Timer timer = new Timer(
                1200,
                ev -> showFinalResult()
            );

            timer.setRepeats(false);
            timer.start();
        }
    }

 

    private void saveScore() {

        String scoreEntry =
            playerName + "," + totalScore;

        try {

            Files.write(
                Paths.get(SCORE_FILE),
                (scoreEntry + System.lineSeparator()).getBytes(),
                StandardOpenOption.CREATE,
                StandardOpenOption.APPEND
            );

        } catch (IOException e) {

            JOptionPane.showMessageDialog(
                this,
                "Could not save score: " +
                e.getMessage()
            );
        }
    }


    private void showFinalResult() {


        saveScore();

        String message;

        if (totalScore > 21) {
            message = "Fantastic!";
        }
        else if (totalScore > 15) {
            message = "Very good";
        }
        else {
            message = "OK";
        }

        JOptionPane.showMessageDialog(
            this,
            "Player: " + playerName +
            "\nFinal score: " +
            totalScore +
            " / 25\n" +
            message,
            "Quiz Complete",
            JOptionPane.INFORMATION_MESSAGE
        );

       
        showLeaderboard();
    }



    private void showLeaderboard() {

        Path path = Paths.get(SCORE_FILE);

        if (!Files.exists(path)) {

            JOptionPane.showMessageDialog(
                this,
                "No scores have been recorded yet.",
                "Leaderboard",
                JOptionPane.INFORMATION_MESSAGE
            );

            return;
        }

        try {

            List<String> lines =
                Files.readAllLines(path);

            List<PlayerScore> scores =
                new ArrayList<>();

            for (String line : lines) {

                String[] parts =
                    line.split(",", 2);

                if (parts.length == 2) {

                    try {

                        String name =
                            parts[0].trim();

                        int score =
                            Integer.parseInt(
                                parts[1].trim()
                            );

                        scores.add(
                            new PlayerScore(
                                name,
                                score
                            )
                        );

                    } catch (NumberFormatException e) {
                        
                    }
                }
            }
            
            scores.sort(

                Comparator.comparingInt(
                    PlayerScore::getScore
                ).reversed()
            );

            if (scores.isEmpty()) {

                JOptionPane.showMessageDialog(
                    this,
                    "No valid scores have been recorded.",
                    "Leaderboard",
                    JOptionPane.INFORMATION_MESSAGE
                );

                return;
            }

            
            StringBuilder leaderboard =
                new StringBuilder();

            leaderboard.append(
                "HEDGE YOUR BET - LEADERBOARD\n\n"
            );

            int position = 1;

            for (PlayerScore player : scores) {

                leaderboard.append(
                    position
                );

                leaderboard.append(". ");

                leaderboard.append(
                    player.getName()
                );

                leaderboard.append(
                    " - "
                );

                leaderboard.append(
                    player.getScore()
                );

                leaderboard.append(
                    " points\n"
                );

                position++;

                // Show only the top 10
                if (position > 10) {
                    break;
                }
            }

            JOptionPane.showMessageDialog(
                this,
                leaderboard.toString(),
                "Leaderboard",
                JOptionPane.INFORMATION_MESSAGE
            );

        } catch (IOException e) {

            JOptionPane.showMessageDialog(
                this,
                "Could not read leaderboard: " +
                e.getMessage(),
                "Error",
                JOptionPane.ERROR_MESSAGE
            );
        }
    }

    // =========================
    // PLAYER SCORE CLASS
    // =========================

    private static class PlayerScore {

        private final String name;
        private final int score;

        public PlayerScore(
            String name,
            int score
        ) {
            this.name = name;
            this.score = score;
        }

        public String getName() {
            return name;
        }

        public int getScore() {
            return score;
        }
    }

    // =========================
    // MAIN
    // =========================

    public static void main(String[] args) {

        SwingUtilities.invokeLater(
            () -> new HedgeYourBet().setVisible(true)
        );
    }
}