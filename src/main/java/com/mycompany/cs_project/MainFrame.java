package com.mycompany.cs_project;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Image;
import java.io.File;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;

public class MainFrame extends JFrame {

    private JTextField inputField;
    private JTextArea resultArea;
    private JButton analyzeButton;
    private JButton clearButton;
    private JButton uploadButton;
    private JButton sampleButton;
    private JLabel fileLabel;
    private JLabel imageLabel;
    private JComboBox<String> sampleBox;
    private File selectedFile;

    public MainFrame() {
        setTitle("Dark Pattern Detector");
        setSize(1000, 650);
        setMinimumSize(new Dimension(900, 600));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel(new BorderLayout(20, 20));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));

        JLabel titleLabel = new JLabel("Dark Pattern Detector", JLabel.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 28));
        mainPanel.add(titleLabel, BorderLayout.NORTH);

        JPanel contentPanel = new JPanel(new BorderLayout(25, 10));

        JPanel leftPanel = new JPanel();
        leftPanel.setLayout(new BoxLayout(leftPanel, BoxLayout.Y_AXIS));

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 5));

        analyzeButton = new JButton("Analyze");
        clearButton = new JButton("Clear");
        uploadButton = new JButton("Upload Image");
        sampleButton = new JButton("Load Sample");

        analyzeButton.setPreferredSize(new Dimension(120, 35));
        clearButton.setPreferredSize(new Dimension(120, 35));
        uploadButton.setPreferredSize(new Dimension(150, 35));
        sampleButton.setPreferredSize(new Dimension(150, 35));

        buttonPanel.add(analyzeButton);
        buttonPanel.add(clearButton);
        buttonPanel.add(uploadButton);
        buttonPanel.add(sampleButton);

        JLabel inputLabel = new JLabel("Enter suspicious UI text:");
        inputLabel.setFont(new Font("Arial", Font.BOLD, 15));
        inputLabel.setAlignmentX(CENTER_ALIGNMENT);

        inputField = new JTextField();
        inputField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 35));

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
        sampleBox.setMaximumSize(new Dimension(Integer.MAX_VALUE, 35));

        fileLabel = new JLabel("No image selected", JLabel.CENTER);
        fileLabel.setFont(new Font("Arial", Font.BOLD, 14));
        fileLabel.setAlignmentX(CENTER_ALIGNMENT);

        resultArea = new JTextArea();
        resultArea.setLineWrap(true);
        resultArea.setWrapStyleWord(true);
        resultArea.setEditable(false);
        resultArea.setFont(new Font("Monospaced", Font.PLAIN, 14));

        JScrollPane resultScrollPane = new JScrollPane(resultArea);
        resultScrollPane.setPreferredSize(new Dimension(620, 260));

        leftPanel.add(buttonPanel);
        leftPanel.add(Box.createVerticalStrut(25));
        leftPanel.add(inputLabel);
        leftPanel.add(Box.createVerticalStrut(8));
        leftPanel.add(inputField);
        leftPanel.add(Box.createVerticalStrut(12));
        leftPanel.add(sampleBox);
        leftPanel.add(Box.createVerticalStrut(12));
        leftPanel.add(fileLabel);
        leftPanel.add(Box.createVerticalStrut(15));
        leftPanel.add(resultScrollPane);

        JPanel rightPanel = new JPanel(new BorderLayout());
        rightPanel.setBorder(BorderFactory.createTitledBorder("Uploaded Image Preview"));
        rightPanel.setPreferredSize(new Dimension(330, 430));

        imageLabel = new JLabel("No Image", JLabel.CENTER);
        imageLabel.setBorder(BorderFactory.createEtchedBorder());
        rightPanel.add(imageLabel, BorderLayout.CENTER);

        contentPanel.add(leftPanel, BorderLayout.CENTER);
        contentPanel.add(rightPanel, BorderLayout.EAST);

        mainPanel.add(contentPanel, BorderLayout.CENTER);

        analyzeButton.addActionListener(e -> analyzeText());

        clearButton.addActionListener(e -> {
            inputField.setText("");
            resultArea.setText("");
            fileLabel.setText("No image selected");
            sampleBox.setSelectedIndex(0);
            imageLabel.setIcon(null);
            imageLabel.setText("No Image");
            selectedFile = null;
        });

        uploadButton.addActionListener(e -> uploadImage());
        sampleButton.addActionListener(e -> loadSampleText());

        add(mainPanel);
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

            Image resizedImage = imageIcon.getImage().getScaledInstance(
                    300,
                    330,
                    Image.SCALE_SMOOTH
            );

            imageLabel.setText("");
            imageLabel.setIcon(new ImageIcon(resizedImage));
        }
    }

    private void loadSampleText() {
        String selectedSample = (String) sampleBox.getSelectedItem();

        if (selectedSample != null && !selectedSample.equals("Select a sample")) {
            inputField.setText(selectedSample);
        }
    }
}
