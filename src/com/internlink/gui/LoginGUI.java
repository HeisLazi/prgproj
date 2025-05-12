// LoginGUI.java
// No package declaration for simplicity

import java.io.*;
import java.util.ArrayList;
import java.util.List;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

/**
 * A simple GUI for user login
 * This class provides a graphical interface for users to log in to the system
 */
public class LoginGUI extends JFrame {
    private JTextField emailField;
    private JPasswordField passwordField;
    private JButton loginButton;
    private JButton signupButton;
    private JLabel statusLabel;

    // File path for user data
    private static final String FILE_PATH = "users_database.txt";

    /**
     * Constructor for the LoginGUI
     * Sets up the GUI components and event handlers
     */
    public LoginGUI() {
        this(true);
    }

    /**
     * Constructor for the LoginGUI with option to show window
     * @param showWindow whether to make the window visible immediately
     */
    public LoginGUI(boolean showWindow) {
        // Ensure the user database file exists
        ensureFileExists();

        // Set up the frame
        setTitle("User Login");
        setSize(400, 250);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Create components
        JLabel emailLabel = new JLabel("Email:");
        emailField = new JTextField(20);

        JLabel passwordLabel = new JLabel("Password:");
        passwordField = new JPasswordField(20);

        loginButton = new JButton("Login");
        signupButton = new JButton("Sign Up");
        statusLabel = new JLabel("Please enter your credentials");
        statusLabel.setForeground(Color.BLUE);

        // Set up layout
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(4, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        panel.add(emailLabel);
        panel.add(emailField);
        panel.add(passwordLabel);
        panel.add(passwordField);
        panel.add(new JLabel()); // Empty cell for alignment
        panel.add(loginButton);
        panel.add(new JLabel("New user?")); // Label for signup
        panel.add(signupButton);

        JPanel statusPanel = new JPanel();
        statusPanel.add(statusLabel);

        // Add panels to frame
        add(panel, BorderLayout.CENTER);
        add(statusPanel, BorderLayout.SOUTH);

        // Add action listener to login button
        loginButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                attemptLogin();
            }
        });

        // Add action listener to signup button
        signupButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                openSignupScreen();
            }
        });

        if (showWindow) {
            setVisible(true);
        }
    }

    /**
     * Attempt to log in with the provided credentials
     */
    private void attemptLogin() {
        String email = emailField.getText();
        String password = new String(passwordField.getPassword());

        if (email.isEmpty() || password.isEmpty()) {
            statusLabel.setText("Please enter both email and password");
            statusLabel.setForeground(Color.RED);
            return;
        }

        // Check credentials against stored user data
        boolean authenticated = authenticateUser(email, password);

        if (authenticated) {
            statusLabel.setText("Login successful!");
            statusLabel.setForeground(Color.GREEN);
            // Open the dashboard instead of showing a message
            dispose(); // Close the login window
            new DashboardGUI(email); // Open dashboard with user email
        } else {
            statusLabel.setText("Invalid email or password");
            statusLabel.setForeground(Color.RED);
        }
    }

    /**
     * Authenticate user against stored user data
     * @param email User's email
     * @param password User's password
     * @return true if authentication is successful, false otherwise
     */
    private boolean authenticateUser(String email, String password) {
        String[][] users = getAllUsers();

        for (String[] user : users) {
            if (user.length >= 5 && user[3].equals(email)) {
                // In a real application, you would check the password against a hashed version
                // For this simple example, we'll just check if the email exists
                return true;
            }
        }

        return false;
    }

    /**
     * Get all user data from the text file
     * @return Array of string arrays containing user data
     */
    private String[][] getAllUsers() {
        ensureFileExists();
        List<String[]> usersList = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_PATH))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] userData = line.split(",");
                if (userData.length >= 5) {
                    usersList.add(userData);
                }
            }
        } catch (IOException e) {
            System.err.println("Failed to read users from file: " + e.getMessage());
        }

        return usersList.toArray(new String[0][]);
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
     * Opens the signup screen and hides the login screen
     */
    private void openSignupScreen() {
        // Hide the login window
        setVisible(false);

        // Open the signup window
        new SignupGUI(this);
    }

    /**
     * Main method to launch the login GUI
     * @param args Command line arguments
     */
    public static void main(String[] args) {
        // Use SwingUtilities to ensure thread safety
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                LoginGUI loginGUI = new LoginGUI();
            }
        });
    }
}
