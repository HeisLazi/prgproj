import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * Dashboard GUI that serves as the main hub for the application after login.
 * Contains three main sections: Network, Profile, and Messages.
 */
public class DashboardGUI extends JFrame {
    private JPanel mainPanel;
    private JPanel networkPanel;
    private JPanel profilePanel;
    private JPanel messagesPanel;
    private JPanel currentPanel;
    private String currentUser;

    // Constructor
    public DashboardGUI(String userEmail) {
        this.currentUser = userEmail;
        setTitle("InternLink Dashboard");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1000, 700);
        setLocationRelativeTo(null);
        
        initComponents();
        setVisible(true);
    }
    
    /**
     * Initialize all dashboard components
     */
    private void initComponents() {
        // Main container with BorderLayout
        mainPanel = new JPanel(new BorderLayout());
        
        // Create navigation panel with the three main icons
        JPanel navPanel = createNavigationPanel();
        mainPanel.add(navPanel, BorderLayout.WEST);
        
        // Initialize content panels
        networkPanel = createNetworkPanel();
        profilePanel = createProfilePanel();
        messagesPanel = createMessagesPanel();
        
        // Set network panel as default view
        currentPanel = networkPanel;
        mainPanel.add(currentPanel, BorderLayout.CENTER);
        
        // Add welcome header
        JPanel headerPanel = createHeaderPanel();
        mainPanel.add(headerPanel, BorderLayout.NORTH);
        
        // Set the main panel as content pane
        setContentPane(mainPanel);
    }
    
    /**
     * Creates the header panel with welcome message
     */
    private JPanel createHeaderPanel() {
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(new Color(51, 102, 153));
        headerPanel.setPreferredSize(new Dimension(getWidth(), 60));
        
        JLabel welcomeLabel = new JLabel("Welcome to InternLink, " + currentUser);
        welcomeLabel.setForeground(Color.WHITE);
        welcomeLabel.setFont(new Font("Arial", Font.BOLD, 18));
        welcomeLabel.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 0));
        
        headerPanel.add(welcomeLabel, BorderLayout.WEST);
        
        JButton logoutButton = new JButton("Logout");
        logoutButton.setFocusPainted(false);
        logoutButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                logout();
            }
        });
        
        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(new Color(51, 102, 153));
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 20));
        buttonPanel.add(logoutButton);
        
        headerPanel.add(buttonPanel, BorderLayout.EAST);
        
        return headerPanel;
    }
    
    /**
     * Creates the navigation panel with the three main icons
     */
    private JPanel createNavigationPanel() {
        JPanel navPanel = new JPanel(new GridLayout(3, 1, 10, 10));
        navPanel.setBackground(new Color(240, 240, 240));
        navPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        navPanel.setPreferredSize(new Dimension(200, getHeight()));
        
        // Network button
        JButton networkBtn = createNavButton("Network", "Network");
        networkBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                switchPanel(networkPanel);
            }
        });
        navPanel.add(networkBtn);
        
        // Profile button
        JButton profileBtn = createNavButton("Profile", "Profile");
        profileBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                switchPanel(profilePanel);
            }
        });
        navPanel.add(profileBtn);
        
        // Messages button
        JButton messagesBtn = createNavButton("Messages", "Messages");
        messagesBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                switchPanel(messagesPanel);
            }
        });
        navPanel.add(messagesBtn);
        
        return navPanel;
    }
    
    /**
     * Helper method to create navigation buttons with consistent styling
     */
    private JButton createNavButton(String text, String iconName) {
        JButton button = new JButton(text);
        button.setFont(new Font("Arial", Font.BOLD, 14));
        button.setHorizontalAlignment(SwingConstants.LEFT);
        button.setFocusPainted(false);
        button.setBackground(new Color(240, 240, 240));
        button.setPreferredSize(new Dimension(180, 60));
        
        // In a real application, you would add icons here
        // button.setIcon(new ImageIcon(getClass().getResource("/icons/" + iconName + ".png")));
        
        return button;
    }
    
    /**
     * Creates the Network panel with groups, chat, and job listings
     */
    private JPanel createNetworkPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        JLabel titleLabel = new JLabel("Network");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        panel.add(titleLabel, BorderLayout.NORTH);
        
        JTabbedPane tabbedPane = new JTabbedPane();
        
        // Groups tab
        JPanel groupsPanel = new JPanel(new BorderLayout());
        JLabel groupsLabel = new JLabel("<html><h3>Your Groups</h3></html>");
        groupsPanel.add(groupsLabel, BorderLayout.NORTH);
        
        DefaultListModel<String> groupsModel = new DefaultListModel<>();
        groupsModel.addElement("Mechanical Engineers");
        groupsModel.addElement("Namibia Interns");
        groupsModel.addElement("Software Developers");
        JList<String> groupsList = new JList<>(groupsModel);
        groupsList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        JScrollPane groupsScroll = new JScrollPane(groupsList);
        groupsPanel.add(groupsScroll, BorderLayout.CENTER);
        
        JButton newGroupBtn = new JButton("Create New Group");
        groupsPanel.add(newGroupBtn, BorderLayout.SOUTH);
        
        // Jobs tab
        JPanel jobsPanel = new JPanel(new BorderLayout());
        JLabel jobsLabel = new JLabel("<html><h3>Job & Internship Listings</h3></html>");
        jobsPanel.add(jobsLabel, BorderLayout.NORTH);
        
        DefaultListModel<String> jobsModel = new DefaultListModel<>();
        jobsModel.addElement("Software Developer Intern - TechCorp");
        jobsModel.addElement("Mechanical Engineering Position - EngiCo");
        jobsModel.addElement("Data Analyst - DataSolutions");
        jobsModel.addElement("Marketing Intern - BrandBuilders");
        JList<String> jobsList = new JList<>(jobsModel);
        JScrollPane jobsScroll = new JScrollPane(jobsList);
        jobsPanel.add(jobsScroll, BorderLayout.CENTER);
        
        // Add tabs
        tabbedPane.addTab("Groups", groupsPanel);
        tabbedPane.addTab("Jobs & Internships", jobsPanel);
        
        panel.add(tabbedPane, BorderLayout.CENTER);
        
        return panel;
    }
    
    /**
     * Creates the Profile panel with user information and settings
     */
    private JPanel createProfilePanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        JLabel titleLabel = new JLabel("Profile");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        panel.add(titleLabel, BorderLayout.NORTH);
        
        JTabbedPane tabbedPane = new JTabbedPane();
        
        // Personal Info tab
        JPanel personalPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.anchor = GridBagConstraints.WEST;
        gbc.insets = new Insets(5, 5, 5, 5);
        
        // Profile picture placeholder
        JPanel picPanel = new JPanel();
        picPanel.setPreferredSize(new Dimension(150, 150));
        picPanel.setBackground(Color.LIGHT_GRAY);
        picPanel.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        JLabel picLabel = new JLabel("Profile Picture");
        picPanel.add(picLabel);
        
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridheight = 3;
        personalPanel.add(picPanel, gbc);
        
        gbc.gridheight = 1;
        gbc.gridx = 1;
        gbc.gridy = 0;
        personalPanel.add(new JLabel("Name:"), gbc);
        
        gbc.gridx = 2;
        personalPanel.add(new JTextField("User Name", 20), gbc);
        
        gbc.gridx = 1;
        gbc.gridy = 1;
        personalPanel.add(new JLabel("Email:"), gbc);
        
        gbc.gridx = 2;
        personalPanel.add(new JTextField(currentUser, 20), gbc);
        
        gbc.gridx = 1;
        gbc.gridy = 2;
        personalPanel.add(new JLabel("Bio:"), gbc);
        
        gbc.gridx = 2;
        JTextArea bioArea = new JTextArea(4, 20);
        bioArea.setLineWrap(true);
        bioArea.setWrapStyleWord(true);
        JScrollPane bioScroll = new JScrollPane(bioArea);
        personalPanel.add(bioScroll, gbc);
        
        gbc.gridx = 1;
        gbc.gridy = 3;
        personalPanel.add(new JLabel("Upload CV:"), gbc);
        
        gbc.gridx = 2;
        JButton uploadBtn = new JButton("Upload CV");
        personalPanel.add(uploadBtn, gbc);
        
        // Skills tab
        JPanel skillsPanel = new JPanel(new BorderLayout());
        JLabel skillsLabel = new JLabel("<html><h3>Your Skills</h3></html>");
        skillsPanel.add(skillsLabel, BorderLayout.NORTH);
        
        DefaultListModel<String> skillsModel = new DefaultListModel<>();
        skillsModel.addElement("Java Programming");
        skillsModel.addElement("Communication");
        skillsModel.addElement("Problem Solving");
        JList<String> skillsList = new JList<>(skillsModel);
        JScrollPane skillsScroll = new JScrollPane(skillsList);
        skillsPanel.add(skillsScroll, BorderLayout.CENTER);
        
        JPanel skillBtnPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        skillBtnPanel.add(new JButton("Add Skill"));
        skillBtnPanel.add(new JButton("Remove Skill"));
        skillsPanel.add(skillBtnPanel, BorderLayout.SOUTH);
        
        // Education tab
        JPanel educationPanel = new JPanel(new BorderLayout());
        JLabel eduLabel = new JLabel("<html><h3>Education</h3></html>");
        educationPanel.add(eduLabel, BorderLayout.NORTH);
        
        DefaultListModel<String> eduModel = new DefaultListModel<>();
        eduModel.addElement("BSc Computer Science - University of Namibia (2020-2024)");
        JList<String> eduList = new JList<>(eduModel);
        JScrollPane eduScroll = new JScrollPane(eduList);
        educationPanel.add(eduScroll, BorderLayout.CENTER);
        
        JPanel eduBtnPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        eduBtnPanel.add(new JButton("Add Education"));
        eduBtnPanel.add(new JButton("Edit Education"));
        educationPanel.add(eduBtnPanel, BorderLayout.SOUTH);
        
        // Experience tab
        JPanel expPanel = new JPanel(new BorderLayout());
        JLabel expLabel = new JLabel("<html><h3>Work Experience</h3></html>");
        expPanel.add(expLabel, BorderLayout.NORTH);
        
        DefaultListModel<String> expModel = new DefaultListModel<>();
        expModel.addElement("Software Developer Intern - TechCorp (Jun 2023 - Aug 2023)");
        JList<String> expList = new JList<>(expModel);
        JScrollPane expScroll = new JScrollPane(expList);
        expPanel.add(expScroll, BorderLayout.CENTER);
        
        JPanel expBtnPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        expBtnPanel.add(new JButton("Add Experience"));
        expBtnPanel.add(new JButton("Edit Experience"));
        expPanel.add(expBtnPanel, BorderLayout.SOUTH);
        
        // Settings tab
        JPanel settingsPanel = new JPanel(new GridBagLayout());
        GridBagConstraints sgbc = new GridBagConstraints();
        sgbc.gridx = 0;
        sgbc.gridy = 0;
        sgbc.anchor = GridBagConstraints.WEST;
        sgbc.insets = new Insets(10, 10, 10, 10);
        
        settingsPanel.add(new JLabel("Change Password:"), sgbc);
        
        sgbc.gridy = 1;
        JPanel passPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        passPanel.add(new JLabel("New Password:"));
        passPanel.add(new JPasswordField(15));
        settingsPanel.add(passPanel, sgbc);
        
        sgbc.gridy = 2;
        JPanel confirmPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        confirmPanel.add(new JLabel("Confirm Password:"));
        confirmPanel.add(new JPasswordField(15));
        settingsPanel.add(confirmPanel, sgbc);
        
        sgbc.gridy = 3;
        settingsPanel.add(new JButton("Update Password"), sgbc);
        
        sgbc.gridy = 4;
        settingsPanel.add(new JLabel("Notification Settings:"), sgbc);
        
        sgbc.gridy = 5;
        JCheckBox emailNotif = new JCheckBox("Email Notifications", true);
        settingsPanel.add(emailNotif, sgbc);
        
        sgbc.gridy = 6;
        JCheckBox appNotif = new JCheckBox("In-App Notifications", true);
        settingsPanel.add(appNotif, sgbc);
        
        // Add tabs
        tabbedPane.addTab("Personal Info", personalPanel);
        tabbedPane.addTab("Skills", skillsPanel);
        tabbedPane.addTab("Education", educationPanel);
        tabbedPane.addTab("Experience", expPanel);
        tabbedPane.addTab("Settings", settingsPanel);
        
        panel.add(tabbedPane, BorderLayout.CENTER);
        
        JButton saveBtn = new JButton("Save Changes");
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        buttonPanel.add(saveBtn);
        panel.add(buttonPanel, BorderLayout.SOUTH);
        
        return panel;
    }
    
    /**
     * Creates the Messages panel for direct peer-to-peer communication
     */
    private JPanel createMessagesPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        JLabel titleLabel = new JLabel("Messages");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        panel.add(titleLabel, BorderLayout.NORTH);
        
        // Split pane for contacts and messages
        JSplitPane splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT);
        splitPane.setDividerLocation(250);
        
        // Contacts panel
        JPanel contactsPanel = new JPanel(new BorderLayout());
        JLabel contactsLabel = new JLabel("Contacts");
        contactsLabel.setBorder(BorderFactory.createEmptyBorder(0, 0, 10, 0));
        contactsPanel.add(contactsLabel, BorderLayout.NORTH);
        
        DefaultListModel<String> contactsModel = new DefaultListModel<>();
        contactsModel.addElement("John Doe");
        contactsModel.addElement("Jane Smith");
        contactsModel.addElement("Bob Johnson");
        contactsModel.addElement("Alice Williams");
        JList<String> contactsList = new JList<>(contactsModel);
        contactsList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        JScrollPane contactsScroll = new JScrollPane(contactsList);
        contactsPanel.add(contactsScroll, BorderLayout.CENTER);
        
        JTextField searchField = new JTextField("Search contacts...");
        contactsPanel.add(searchField, BorderLayout.SOUTH);
        
        // Chat panel
        JPanel chatPanel = new JPanel(new BorderLayout());
        JLabel chatLabel = new JLabel("Chat with John Doe");
        chatLabel.setBorder(BorderFactory.createEmptyBorder(0, 0, 10, 0));
        chatPanel.add(chatLabel, BorderLayout.NORTH);
        
        // Messages area
        JTextArea messagesArea = new JTextArea();
        messagesArea.setEditable(false);
        messagesArea.setText("John: Hi there!\n\nYou: Hello John, how are you?\n\nJohn: I'm good, thanks for asking!");
        JScrollPane messagesScroll = new JScrollPane(messagesArea);
        chatPanel.add(messagesScroll, BorderLayout.CENTER);
        
        // Message input
        JPanel inputPanel = new JPanel(new BorderLayout());
        JTextField messageField = new JTextField();
        JButton sendButton = new JButton("Send");
        
        inputPanel.add(messageField, BorderLayout.CENTER);
        inputPanel.add(sendButton, BorderLayout.EAST);
        chatPanel.add(inputPanel, BorderLayout.SOUTH);
        
        // Add panels to split pane
        splitPane.setLeftComponent(contactsPanel);
        splitPane.setRightComponent(chatPanel);
        
        panel.add(splitPane, BorderLayout.CENTER);
        
        return panel;
    }
    
    /**
     * Switch between panels (Network, Profile, Messages)
     */
    private void switchPanel(JPanel newPanel) {
        mainPanel.remove(currentPanel);
        currentPanel = newPanel;
        mainPanel.add(currentPanel, BorderLayout.CENTER);
        mainPanel.revalidate();
        mainPanel.repaint();
    }
    
    /**
     * Logout and return to login screen
     */
    private void logout() {
        int confirm = JOptionPane.showConfirmDialog(
            this,
            "Are you sure you want to logout?",
            "Confirm Logout",
            JOptionPane.YES_NO_OPTION
        );
        
        if (confirm == JOptionPane.YES_OPTION) {
            dispose();
            new LoginGUI();
        }
    }
    
    /**
     * Main method for testing the dashboard independently
     */
    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new DashboardGUI("test@example.com");
            }
        });
    }
}