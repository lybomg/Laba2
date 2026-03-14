package task1;

import javax.swing.*;
import java.awt.*;

public class AnalyzerGUI extends JFrame {

    private JTextField inputField;
    private JTextArea outputArea;

    public AnalyzerGUI() {

        setTitle("Аналізатор класу");
        setSize(600,400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JPanel top = new JPanel();
        top.setLayout(new FlowLayout());

        JLabel label = new JLabel("Введіть ім'я класу:");
        inputField = new JTextField(25);

        JButton analyzeBtn = new JButton("Аналіз");
        JButton clearBtn = new JButton("Очистити");

        top.add(label);
        top.add(inputField);
        top.add(analyzeBtn);
        top.add(clearBtn);

        add(top, BorderLayout.NORTH);

        outputArea = new JTextArea();
        JScrollPane scroll = new JScrollPane(outputArea);

        add(scroll, BorderLayout.CENTER);

        analyzeBtn.addActionListener(e -> {
            String name = inputField.getText();
            String result = ClassAnalyzer.analyze(name);
            outputArea.setText(result);
        });

        clearBtn.addActionListener(e -> {
            inputField.setText("");
            outputArea.setText("");
        });
    }

    public static void main(String[] args) {
        new AnalyzerGUI().setVisible(true);
    }
}