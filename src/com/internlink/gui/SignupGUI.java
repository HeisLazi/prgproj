// SignupGUI.java
// No package declaration for simplicity

import java.io.*;
import java.util.ArrayList;
import java.util.Random;
import java.util.concurrent.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.text.SimpleDateFormat;

/**
 * A GUI for user registration
 * This class provides a graphical interface for users to sign up to the system
 */
public class SignupGUI extends JFrame {
    // UI Components
    private JTextField firstNameField;
    private JTextField surnameField;
    private JComboBox<String> levelOfStudyComboBox;
    private JTextField institutionField;
    private JComboBox<String> regionComboBox;
    private JPasswordField passwordField;
    private JPasswordField confirmPasswordField;
    private JButton registerButton;
    private JButton backButton;
    private JLabel statusLabel;

    // File path for user data
    private static final String FILE_PATH = "users_database.txt";

    // Reference to login screen for navigation
    private LoginGUI loginGUI;

    // OTP related fields
    private String generatedOTP;
    private long otpGenerationTime;
    private static final long OTP_VALIDITY_PERIOD = 20 * 60 * 1000; // 20 minutes in milliseconds

    /**
     * Constructor for the SignupGUI
     * @param loginGUI reference to the login screen
     */
    public SignupGUI(LoginGUI loginGUI) {
        this.loginGUI = loginGUI;

        // Set up the frame
        setTitle("Sign Up");
        setSize(500, 600);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        // Create components
        JLabel firstNameLabel = new JLabel("First Name:");
        firstNameField = new JTextField(20);

        JLabel surnameLabel = new JLabel("Surname:");
        surnameField = new JTextField(20);

        JLabel levelOfStudyLabel = new JLabel("Level of Study:");
        String[] studyLevels = {"High School", "Certificate", "Diploma", "Bachelor's Degree", "Master's Degree", "PhD", "Other"};
        levelOfStudyComboBox = new JComboBox<>(studyLevels);

        JLabel institutionLabel = new JLabel("Institution:");
        institutionField = new JTextField(20);

        JLabel regionLabel = new JLabel("Region:");
        String[] regions = {
            "ERONGO", "HARDAP", "KARAS", "KAVANGO_EAST", "KAVANGO_WEST",
            "KHOMAS", "KUNENE", "OHANGWENA", "OMAHEKE", "OMUSATI",
            "OSHANA", "OSHIKOTO", "OTJOZONDJUPA", "ZAMBEZI"
        };
        regionComboBox = new JComboBox<>(regions);

        JLabel emailLabel = new JLabel("Email:");
        JTextField emailField = new JTextField(20);

        JLabel passwordLabel = new JLabel("Password:");
        passwordField = new JPasswordField(20);

        JLabel confirmPasswordLabel = new JLabel("Confirm Password:");
        confirmPasswordField = new JPasswordField(20);

        registerButton = new JButton("Register");
        backButton = new JButton("Back to Login");

        statusLabel = new JLabel("Please fill in all fields");
        statusLabel.setForeground(Color.BLUE);

        // Set up layout
        JPanel panel = new JPanel();
        panel.setLayout(new GridBagLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(5, 5, 5, 5);

        // Add components to panel
        gbc.gridx = 0;
        gbc.gridy = 0;
        panel.add(firstNameLabel, gbc);

        gbc.gridx = 1;
        gbc.gridy = 0;
        panel.add(firstNameField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        panel.add(surnameLabel, gbc);

        gbc.gridx = 1;
        gbc.gridy = 1;
        panel.add(surnameField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 2;
        panel.add(levelOfStudyLabel, gbc);

        gbc.gridx = 1;
        gbc.gridy = 2;
        panel.add(levelOfStudyComboBox, gbc);

        gbc.gridx = 0;
        gbc.gridy = 3;
        panel.add(institutionLabel, gbc);

        gbc.gridx = 1;
        gbc.gridy = 3;
        panel.add(institutionField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 4;
        panel.add(regionLabel, gbc);

        gbc.gridx = 1;
        gbc.gridy = 4;
        panel.add(regionComboBox, gbc);

        gbc.gridx = 0;
        gbc.gridy = 5;
        panel.add(emailLabel, gbc);

        gbc.gridx = 1;
        gbc.gridy = 5;
        panel.add(emailField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 6;
        panel.add(passwordLabel, gbc);

        gbc.gridx = 1;
        gbc.gridy = 6;
        panel.add(passwordField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 7;
        panel.add(confirmPasswordLabel, gbc);

        gbc.gridx = 1;
        gbc.gridy = 7;
        panel.add(confirmPasswordField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 8;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        panel.add(registerButton, gbc);

        gbc.gridx = 0;
        gbc.gridy = 9;
        panel.add(backButton, gbc);

        JPanel statusPanel = new JPanel();
        statusPanel.add(statusLabel);

        // Add panels to frame
        add(new JScrollPane(panel), BorderLayout.CENTER);
        add(statusPanel, BorderLayout.SOUTH);

        // Add action listener to register button
        registerButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                attemptRegistration(emailField.getText());
            }
        });

        // Add action listener to back button
        backButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                goBackToLogin();
            }
        });

        // Handle window closing
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                goBackToLogin();
            }
        });

        // Show the window
        setVisible(true);
    }

    /**
     * Attempt to register a new user
     * @param email User's email
     */
    private void attemptRegistration(String email) {
        // Validate input fields
        if (!validateInputs(email)) {
            return;
        }

        // Generate OTP
        generateOTP();

        // In a real application, you would send the OTP via email
        // For this example, we'll just show it in a dialog
        JOptionPane.showMessageDialog(this,
            "Your OTP is: " + generatedOTP + "\nIt will expire in 20 minutes.",
            "OTP Sent",
            JOptionPane.INFORMATION_MESSAGE);

        // Show OTP verification dialog
        verifyOTP();
    }

    /**
     * Validate all input fields
     * @param email User's email
     * @return true if all inputs are valid, false otherwise
     */
    private boolean validateInputs(String email) {
        // Check if any field is empty
        if (firstNameField.getText().isEmpty() ||
            surnameField.getText().isEmpty() ||
            institutionField.getText().isEmpty() ||
            email.isEmpty()) {
            statusLabel.setText("Please fill in all fields");
            statusLabel.setForeground(Color.RED);
            return false;
        }

        // Check if passwords match
        String password = new String(passwordField.getPassword());
        String confirmPassword = new String(confirmPasswordField.getPassword());

        if (password.isEmpty() || confirmPassword.isEmpty()) {
            statusLabel.setText("Please enter a password");
            statusLabel.setForeground(Color.RED);
            return false;
        }

        if (!password.equals(confirmPassword)) {
            statusLabel.setText("Passwords do not match");
            statusLabel.setForeground(Color.RED);
            return false;
        }

        // Check if email is valid (simple check)
        if (!email.contains("@") || !email.contains(".")) {
            statusLabel.setText("Please enter a valid email address");
            statusLabel.setForeground(Color.RED);
            return false;
        }

        // Check if email already exists
        if (emailExists(email)) {
            statusLabel.setText("Email already registered");
            statusLabel.setForeground(Color.RED);
            return false;
        }

        return true;
    }

    /**
     * Check if an email already exists in the database
     * @param email Email to check
     * @return true if email exists, false otherwise
     */
    private boolean emailExists(String email) {
        String[][] users = getAllUsers();

        for (String[] user : users) {
            if (user.length >= 5 && user[3].equals(email)) {
                return true;
            }
        }

        return false;
    }

    /**
     * Generate a random 6-digit OTP
     */
    private void generateOTP() {
        Random random = new Random();
        int otp = 100000 + random.nextInt(900000); // 6-digit number
        generatedOTP = String.valueOf(otp);
        otpGenerationTime = System.currentTimeMillis();
    }

    /**
     * Show OTP verification dialog
     */
    private void verifyOTP() {
        String enteredOTP = JOptionPane.showInputDialog(this,
            "Enter the OTP sent to your email:",
            "OTP Verification",
            JOptionPane.QUESTION_MESSAGE);

        if (enteredOTP == null) {
            // User cancelled
            return;
        }

        // Check if OTP is expired
        long currentTime = System.currentTimeMillis();
        if (currentTime - otpGenerationTime > OTP_VALIDITY_PERIOD) {
            int option = JOptionPane.showConfirmDialog(this,
                "OTP has expired. Would you like to request a new one?",
                "OTP Expired",
                JOptionPane.YES_NO_OPTION);

            if (option == JOptionPane.YES_OPTION) {
                generateOTP();
                JOptionPane.showMessageDialog(this,
                    "Your new OTP is: " + generatedOTP + "\nIt will expire in 20 minutes.",
                    "New OTP Sent",
                    JOptionPane.INFORMATION_MESSAGE);
                verifyOTP();
            }
            return;
        }

        // Check if OTP is correct
        if (enteredOTP.equals(generatedOTP)) {
            // OTP is correct, register the user
            registerUser();
        } else {
            // OTP is incorrect
            int option = JOptionPane.showConfirmDialog(this,
                "Incorrect OTP. Would you like to try again?",
                "Verification Failed",
                JOptionPane.YES_NO_OPTION);

            if (option == JOptionPane.YES_OPTION) {
                verifyOTP();
            }
        }
    }

    /**
     * Register a new user in the database
     */
    private void registerUser() {
        try {
            // Get next available ID
            long nextId = getNextAvailableId();

            // Get user input
            String firstName = firstNameField.getText();
            String surname = surnameField.getText();
            String levelOfStudy = (String) levelOfStudyComboBox.getSelectedItem();
            String institution = institutionField.getText();
            String region = (String) regionComboBox.getSelectedItem();
            String email = ((JTextField) getComponentByName(this, "Email:")).getText();
            String password = new String(passwordField.getPassword());

            // Save user to file
            saveUser(nextId, firstName, surname, email, region, levelOfStudy, institution, password);

            // Show success message
            JOptionPane.showMessageDialog(this,
                "Registration successful! You can now log in.",
                "Registration Complete",
                JOptionPane.INFORMATION_MESSAGE);

            // Go back to login screen
            goBackToLogin();
        } catch (Exception e) {
            statusLabel.setText("Error registering user: " + e.getMessage());
            statusLabel.setForeground(Color.RED);
        }
    }

    /**
     * Get the next available ID for a new user
     * @return next available ID
     */
    private long getNextAvailableId() {
        String[][] users = getAllUsers();
        long maxId = 0;

        for (String[] user : users) {
            if (user.length >= 1) {
                try {
                    long id = Long.parseLong(user[0]);
                    if (id > maxId) {
                        maxId = id;
                    }
                } catch (NumberFormatException e) {
                    // Ignore invalid IDs
                }
            }
        }

        return maxId + 1;
    }

    /**
     * Save user information to the text file
     * @param id User ID
     * @param firstName User's first name
     * @param surname User's surname
     * @param email User's email
     * @param region User's region
     * @param levelOfStudy User's level of study
     * @param institution User's institution
     * @param password User's password
     */
    private void saveUser(long id, String firstName, String surname, String email, String region, 
                         String levelOfStudy, String institution, String password) {
        ensureFileExists();
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_PATH, true))) {
            // Format: id,firstName,surname,email,region,levelOfStudy,institution,password
            writer.write(String.format("%d,%s,%s,%s,%s,%s,%s,%s",
                    id,
                    firstName,
                    surname,
                    email,
                    region,
                    levelOfStudy,
                    institution,
                    password));
            writer.newLine();
        } catch (IOException e) {
            System.err.println("Failed to save user to file: " + e.getMessage());
            throw new RuntimeException("Failed to save user to file", e);
        }
    }

    /**
     * Get all user data from the text file
     * @return Array of string arrays containing user data
     */
    private String[][] getAllUsers() {
        ensureFileExists();
        java.util.List<String[]> usersList = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_PATH))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] userData = line.split(",");
                usersList.add(userData);
            }
        } catch (IOException e) {
            System.err.println("Failed to read users from file: " + e.getMessage());
        }

        return usersList.toArray(new String[usersList.size()][]);
    }

    /**
     * Check if the users file exists, create it if it doesn't
     */
    private void ensureFileExists() {
        File file = new File(FILE_PATH);
        if (!file.exists()) {
            try {
                file.createNewFile();
            } catch (IOException e) {
                System.err.println("Failed to create users file: " + e.getMessage());
            }
        }
    }

    /**
     * Go back to the login screen
     */
    private void goBackToLogin() {
        // Hide the signup window
        setVisible(false);
        dispose();

        // Show the login window
        loginGUI.setVisible(true);
    }

    /**
     * Find a component by its label text
     * @param container Container to search in
     * @param labelText Label text to search for
     * @return The component associated with the label, or null if not found
     */
    private Component getComponentByName(Container container, String labelText) {
        for (Component component : container.getComponents()) {
            if (component instanceof JLabel && ((JLabel) component).getText().equals(labelText)) {
                // Find the next component (should be the field)
                Container parent = component.getParent();
                int index = -1;
                for (int i = 0; i < parent.getComponents().length; i++) {
                    if (parent.getComponents()[i] == component) {
                        index = i;
                        break;
                    }
                }
                if (index >= 0 && index + 1 < parent.getComponents().length) {
                    return parent.getComponents()[index + 1];
                }
            } else if (component instanceof Container) {
                Component result = getComponentByName((Container) component, labelText);
                if (result != null) {
                    return result;
                }
            }
        }
        return null;
    }
}
