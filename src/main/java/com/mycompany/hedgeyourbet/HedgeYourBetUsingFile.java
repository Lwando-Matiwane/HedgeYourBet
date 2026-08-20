package com.mycompany.hedgeyourbet;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;



public class HedgeYourBetUsingFile extends JFrame implements ActionListener {

    private static final String SCORE_FILE = "score.txt";

    private final String[] choices = {"Real Madrid", "Chelsea", "Inter Milan"};

private final String[] questions = {
    "Which club did Mourinho lead to a continental treble (league, domestic cup, and Champions League) in the 2009-10 season?",
    "Which club kicked off the 'Galácticos' era in 2000 by signing Luis Figo from bitter rivals Barcelona?",
    "Managed by Roberto Di Matteo, which club won its first-ever Champions League title in 2012, beating Bayern Munich on penalties?",
    "Which club won five consecutive Serie A titles between 2006 and 2010?",
    "Mourinho returned for a second spell at which club in 2013, having already won back-to-back Premier League titles there from 2005-06?"
};

private final String[] correctAnswers = {
    "Inter Milan", "Real Madrid", "Chelsea", "Inter Milan", "Chelsea"
};

    private int currentQuestion = 0;
    private int totalScore = 0;
    private int previousScore = 0;

    private JLabel questionLabel;
    private JCheckBox[] checkBoxes;
    private JButton submitButton;
    private JLabel feedbackLabel;
    private JLabel scoreLabel;
    private JLabel previousScoreLabel;
    private JLabel questionNumberLabel;

    public HedgeYourBetUsingFile() {
        super("Hedge Your Bet (saves your score)");
        previousScore = loadPreviousScore();
        buildUI();
        loadQuestion();
    }

    private int loadPreviousScore() {
        Path path = Paths.get(SCORE_FILE);
        if (!Files.exists(path)) {
            return 0;
        }
        try {
            String content = new String(Files.readAllBytes(path)).trim();
            return content.isEmpty() ? 0 : Integer.parseInt(content);
        } catch (IOException | NumberFormatException e) {
            return 0;
        }
    }

    private void saveScore(int score) {
        try {
            Files.write(Paths.get(SCORE_FILE), String.valueOf(score).getBytes());
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Could not save score: " + e.getMessage());
        }
    }

    private void buildUI() {
        setTitle("Hedge Your Bet");
    setSize(700, 520);
    setDefaultCloseOperation(EXIT_ON_CLOSE);
    setLocationRelativeTo(null);

    // Main panel
    JPanel mainPanel = new JPanel(new BorderLayout(15, 15));
    mainPanel.setBorder(
        BorderFactory.createEmptyBorder(20, 25, 20, 25)
    );
    mainPanel.setBackground(Color.WHITE);

   
    JPanel topPanel = new JPanel(new BorderLayout());
    topPanel.setBackground(Color.WHITE);

    JLabel titleLabel = new JLabel(
        "HEDGE YOUR BET",
        SwingConstants.CENTER
    );

    titleLabel.setFont(new Font("Arial", Font.BOLD, 26));
    titleLabel.setForeground(Color.BLACK);

    previousScoreLabel = new JLabel(
        "Previous score: " + previousScore
    );

    previousScoreLabel.setFont(
        new Font("Arial", Font.PLAIN, 14)
    );

    previousScoreLabel.setForeground(Color.BLACK);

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

    JPanel scoreTopPanel = new JPanel(
        new BorderLayout()
    );

    scoreTopPanel.setBackground(
    Color.WHITE
    );

    scoreTopPanel.add(
        previousScoreLabel,
        BorderLayout.WEST
    );

    scoreTopPanel.add(
        questionNumberLabel,
        BorderLayout.EAST
    );

    topPanel.add(
        titleLabel,
        BorderLayout.NORTH
    );

    topPanel.add(
        scoreTopPanel,
        BorderLayout.SOUTH
    );

    mainPanel.add(
        topPanel,
        BorderLayout.NORTH
    );

    JPanel centerPanel = new JPanel(
        new BorderLayout(10, 15)
    );

    centerPanel.setBackground(
        new Color(245, 245, 245)
    );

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

    // Answer choices
    JPanel checkPanel = new JPanel(
        new GridLayout(3, 1, 10, 10)
    );

    checkPanel.setBackground(
        new Color(245, 245, 245)
    );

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

    bottomPanel.setBackground(
       Color.WHITE
    );

    feedbackLabel = new JLabel(" ");

    feedbackLabel.setFont(
        new Font("Arial", Font.BOLD, 14)
    );

    feedbackLabel.setForeground(
        Color.BLACK
    );

    scoreLabel = new JLabel(
        "Score so far: 0"
    );

    scoreLabel.setFont(
        new Font("Arial", Font.BOLD, 15)
    );

    scoreLabel.setForeground(
        new Color(255, 215, 80)
    );

    JPanel informationPanel = new JPanel(
        new GridLayout(2, 1, 0, 3)
    );

    informationPanel.setBackground(
        Color.WHITE
    );

    informationPanel.add(feedbackLabel);
    informationPanel.add(scoreLabel);

    submitButton = new JButton("SUBMIT");

    submitButton.setFont(
        new Font("Arial", Font.BOLD, 15)
    );

    submitButton.setForeground(Color.BLACK);
    submitButton.setBackground(Color.WHITE);
    submitButton.setBorder(
    BorderFactory.createLineBorder(Color.BLACK, 1)
);

    submitButton.setFocusPainted(false);

    submitButton.setBorder(
        BorderFactory.createEmptyBorder(
            10, 25, 10, 25
        )
    );

    submitButton.addActionListener(this);

    bottomPanel.add(
        informationPanel,
        BorderLayout.CENTER
    );

    bottomPanel.add(
        submitButton,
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
        (currentQuestion + 1) + ". " +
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
                if (choices[i].equals(correctAnswers[currentQuestion])) {
                    correctSelected = true;
                }
            }
        }

        if (selectedCount == 0) {
            JOptionPane.showMessageDialog(this, "Please select at least one answer.");
            return;
        }

        int points = 0;
        if (correctSelected) {
            if (selectedCount == 1) points = 5;
            else if (selectedCount == 2) points = 2;
            else if (selectedCount == 3) points = 1;
        }

        totalScore += points;
        scoreLabel.setText("Score so far: " + totalScore);
        feedbackLabel.setText("You earned " + points + " point(s) on that question.");

        currentQuestion++;

        if (currentQuestion < questions.length) {
            Timer timer = new Timer(1200, ev -> loadQuestion());
            timer.setRepeats(false);
            timer.start();
        } else {
            submitButton.setEnabled(false);
            Timer timer = new Timer(1200, ev -> finishGame());
            timer.setRepeats(false);
            timer.start();
        }
    }

    private void finishGame() {
        saveScore(totalScore);

        String message;
        if (totalScore > 21) {
            message = "Fantastic!";
        } else if (totalScore > 15) {
            message = "Very good";
        } else {
            message = "OK";
        }

        JOptionPane.showMessageDialog(this,
            "Final score: " + totalScore + " / 25\n" + message +
            "\n\n(Your previous score was " + previousScore + ")",
            "Quiz Complete",
            JOptionPane.INFORMATION_MESSAGE);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new HedgeYourBetUsingFile().setVisible(true));
    }
}
