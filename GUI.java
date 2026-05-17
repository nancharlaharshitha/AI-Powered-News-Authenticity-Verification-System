package src;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class GUI {

    JFrame frame;
    JTextArea inputArea;
    JButton analyzeButton;
    JLabel resultLabel;
    JProgressBar progressBar;

    public GUI() {

        // Create Frame
        frame = new JFrame("Fake News Detector");

        // Create Components
        inputArea = new JTextArea(10, 30);

        analyzeButton = new JButton("Analyze News");

        resultLabel = new JLabel("Result will appear here");

        progressBar = new JProgressBar(0, 100);

        // Button Click Event
        analyzeButton.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {

                String news = inputArea.getText();

                // Analyze News
                NewsAnalyzer analyzer = new NewsAnalyzer();

                int score = analyzer.analyze(news);

                String result;

                if(score >= 50) {

                    result = "FAKE NEWS";
                }
                else {

                    result = "REAL NEWS";
                }

                // Show Result
                resultLabel.setText(
                        "Prediction: " + result +
                        " | Score: " + score + "%"
                );

                // Update Progress Bar
                progressBar.setValue(score);

                // Save Report
                ReportGenerator.saveReport(
                        news,
                        result,
                        score
                );
            }
        });

        // Layout
        frame.setLayout(new FlowLayout());

        frame.add(new JScrollPane(inputArea));

        frame.add(analyzeButton);

        frame.add(resultLabel);

        frame.add(progressBar);

        // Frame Settings
        frame.setSize(450, 350);

        frame.setVisible(true);

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}