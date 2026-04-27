package com.mycompany.cs_project;

import java.awt.Font;
import java.io.File;
import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.JOptionPane;
public class MainFrame extends JFrame {

    private JTextField inputField;
    private JTextArea resultArea;
    private JButton analyzeButton;
    private JButton clearButton;
    private JButton uploadButton;
    private JButton sampleButton;
    private JLabel titleLabel;
    private JLabel inputLabel;
    private JLabel fileLabel;
    private JLabel imageLabel;
    private JComboBox<String> sampleBox;
    private File selectedFile;

    public MainFrame() {
        setTitle("Dark Pattern Detector");
        setSize(780, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        titleLabel = new JLabel("Dark Pattern Detector");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 22));
        titleLabel.setBounds(250, 10, 300, 30);

        analyzeButton = new JButton("Analyze");
        analyzeButton.setBounds(40, 55, 100, 30);

        clearButton = new JButton("Clear");
        clearButton.setBounds(155, 55, 100, 30);

        uploadButton = new JButton("Upload Image");
        uploadButton.setBounds(270, 55, 120, 30);

        sampleButton = new JButton("Load Sample");
        sampleButton.setBounds(405, 55, 120, 30);

        inputLabel = new JLabel("Enter suspicious UI text:");
        inputLabel.setBounds(40, 100, 250, 20);

        inputField = new JTextField();
        inputField.setBounds(40, 125, 500, 32);

        sampleBox = new JComboBox<>(new String[]{
            "Select a sample",
            "Accept all cookies",
            "Hurry limited time offer",
            "This option is checked by default",
            "Big accept button and small reject",
            "Must continue to proceed",
            "Accept all only today with big accept button and small reject",
            "Welcome to our homepage"
        });
        sampleBox.setBounds(40, 165, 500, 30);

        fileLabel = new JLabel("No image selected");
        fileLabel.setBounds(40, 205, 500, 20);

        imageLabel = new JLabel();
        imageLabel.setBounds(560, 100, 180, 160);
        imageLabel.setBorder(BorderFactory.createEtchedBorder());

        resultArea = new JTextArea();
        resultArea.setLineWrap(true);
        resultArea.setWrapStyleWord(true);
        resultArea.setEditable(false);
        resultArea.setFont(new Font("Monospaced", Font.PLAIN, 14));

        JScrollPane scrollPane = new JScrollPane(resultArea);
        scrollPane.setBounds(40, 240, 700, 280);

        analyzeButton.addActionListener(e -> analyzeText());

        clearButton.addActionListener(e -> {
            inputField.setText("");
            resultArea.setText("");
            fileLabel.setText("No image selected");
            sampleBox.setSelectedIndex(0);
            imageLabel.setIcon(null);
            selectedFile = null;
        });

        uploadButton.addActionListener(e -> uploadImage());
        sampleButton.addActionListener(e -> loadSampleText());

        add(titleLabel);
        add(analyzeButton);
        add(clearButton);
        add(uploadButton);
        add(sampleButton);
        add(inputLabel);
        add(inputField);
        add(sampleBox);
        add(fileLabel);
        add(imageLabel);
        add(scrollPane);

        setVisible(true);
    }

   private void analyzeText() {
    String text = inputField.getText().trim();

    if (text.isEmpty()) {
        JOptionPane.showMessageDialog(
            this,
            "Please enter suspicious UI text before analysis.",
            "Input Required",
            JOptionPane.WARNING_MESSAGE
        );
        return;
    }

    DarkPatternDetector detector = new DarkPatternDetector();
    String result = detector.analyze(text);

    if (selectedFile != null) {
        result += "\nUploaded Image: " + selectedFile.getName();
    }

    resultArea.setText(result);
}   
    private void uploadImage() {
        JFileChooser fileChooser = new JFileChooser();
        int option = fileChooser.showOpenDialog(this);

        if (option == JFileChooser.APPROVE_OPTION) {
            selectedFile = fileChooser.getSelectedFile();
            fileLabel.setText("Selected Image: " + selectedFile.getName());
            resultArea.setText("Uploaded Image: " + selectedFile.getName());

            ImageIcon imageIcon = new ImageIcon(selectedFile.getAbsolutePath());
            ImageIcon resizedImage = new ImageIcon(
                imageIcon.getImage().getScaledInstance(180, 160, java.awt.Image.SCALE_SMOOTH)
            );
            imageLabel.setIcon(resizedImage);
        }
    }

    private void loadSampleText() {
        String selectedSample = (String) sampleBox.getSelectedItem();

        if (selectedSample != null && !selectedSample.equals("Select a sample")) {
            inputField.setText(selectedSample);
        }
    }
}