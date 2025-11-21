import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import javax.swing.*;
import javax.swing.border.*;
import java.awt.geom.RoundRectangle2D;

public class SignUpForm {
    JFrame frame;
    private JTextField usernameField;
    private JPasswordField passwordField;
    private JPasswordField confirmPasswordField;
    private JComboBox<String> roleComboBox;
    private JTextField fullNameField;
    private JTextField voterIdField;
    private JTextField aadharField;
    private JTextField mobileField;
    private JTextField emailField;
    private JTextArea addressArea;
    
    // Indian flag colors - more muted and aesthetic
    private static final Color SAFFRON = new Color(226, 135, 67);
    private static final Color GREEN = new Color(19, 136, 8);
    private static final Color WHITE = new Color(248, 248, 248);
    private static final Color NAVY = new Color(35, 35, 97);
    private static final Color BACKGROUND = new Color(245, 245, 245);

    public SignUpForm() {
        initialize();
    }

    private void initialize() {
        frame = new JFrame("Indian Voting System");
        frame.setBounds(100, 100, 600, 700);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setUndecorated(true); // Remove window decorations for a cleaner look
        frame.setShape(new RoundRectangle2D.Double(0, 0, 600, 700, 15, 15)); // Rounded corners
        frame.setLayout(null);
        frame.getContentPane().setBackground(BACKGROUND);
        
        // Flag-inspired design panel at the top
        JPanel flagPanel = new JPanel();
        flagPanel.setBounds(0, 0, 600, 90);
        flagPanel.setLayout(null);
        
        // Saffron band
        JPanel saffronBand = new JPanel();
        saffronBand.setBounds(0, 0, 600, 30);
        saffronBand.setBackground(SAFFRON);
        
        // White band with Ashoka Chakra (represented by a label)
        JPanel whiteBand = new JPanel();
        whiteBand.setBounds(0, 30, 600, 30);
        whiteBand.setBackground(WHITE);
        whiteBand.setLayout(new GridBagLayout());
        
        JLabel chakraLabel = new JLabel("☸"); // Unicode Dharma Wheel symbol
        chakraLabel.setFont(new Font("Arial", Font.PLAIN, 24));
        chakraLabel.setForeground(NAVY);
        whiteBand.add(chakraLabel);
        
        // Green band
        JPanel greenBand = new JPanel();
        greenBand.setBounds(0, 60, 600, 30);
        greenBand.setBackground(GREEN);
        
        flagPanel.add(saffronBand);
        flagPanel.add(whiteBand);
        flagPanel.add(greenBand);
        
        // Main content panel
        JPanel contentPanel = new JPanel();
        contentPanel.setBounds(20, 110, 560, 540);
        contentPanel.setBackground(WHITE);
        contentPanel.setBorder(new LineBorder(NAVY, 1, true));
        contentPanel.setLayout(null);
        
        // Title label
        JLabel titleLabel = new JLabel("Create Account");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setForeground(NAVY);
        titleLabel.setBounds(200, 10, 300, 30);
        contentPanel.add(titleLabel);
        
        // Subtitle
        JLabel subtitleLabel = new JLabel("Join the Indian Voting System");
        subtitleLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        subtitleLabel.setForeground(NAVY);
        subtitleLabel.setBounds(180, 40, 200, 20);
        contentPanel.add(subtitleLabel);
        
        // Create a scroll pane for the form fields
        JPanel formPanel = new JPanel();
        formPanel.setLayout(null);
        formPanel.setBackground(WHITE);
        formPanel.setPreferredSize(new Dimension(540, 800));
        
        JScrollPane scrollPane = new JScrollPane(formPanel);
        scrollPane.setBounds(10, 70, 540, 400);
        scrollPane.setBorder(null);
        contentPanel.add(scrollPane);
        
        // Full Name field
        JLabel fullNameLabel = new JLabel("Full Name");
        fullNameLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        fullNameLabel.setForeground(NAVY);
        fullNameLabel.setBounds(30, 10, 150, 20);
        formPanel.add(fullNameLabel);
        
        fullNameField = new JTextField();
        fullNameField.setBounds(30, 35, 480, 35);
        fullNameField.setFont(new Font("Arial", Font.PLAIN, 14));
        fullNameField.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(new Color(200, 200, 200), 1, true),
            BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));
        formPanel.add(fullNameField);
        
        // Username field
        JLabel usernameLabel = new JLabel("Username");
        usernameLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        usernameLabel.setForeground(NAVY);
        usernameLabel.setBounds(30, 80, 150, 20);
        formPanel.add(usernameLabel);
        
        usernameField = new JTextField();
        usernameField.setBounds(30, 105, 480, 35);
        usernameField.setFont(new Font("Arial", Font.PLAIN, 14));
        usernameField.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(new Color(200, 200, 200), 1, true),
            BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));
        formPanel.add(usernameField);
        
        // Password field
        JLabel passwordLabel = new JLabel("Password");
        passwordLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        passwordLabel.setForeground(NAVY);
        passwordLabel.setBounds(30, 150, 150, 20);
        formPanel.add(passwordLabel);
        
        passwordField = new JPasswordField();
        passwordField.setBounds(30, 175, 480, 35);
        passwordField.setFont(new Font("Arial", Font.PLAIN, 14));
        passwordField.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(new Color(200, 200, 200), 1, true),
            BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));
        formPanel.add(passwordField);
        
        // Confirm Password field
        JLabel confirmPasswordLabel = new JLabel("Confirm Password");
        confirmPasswordLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        confirmPasswordLabel.setForeground(NAVY);
        confirmPasswordLabel.setBounds(30, 220, 150, 20);
        formPanel.add(confirmPasswordLabel);
        
        confirmPasswordField = new JPasswordField();
        confirmPasswordField.setBounds(30, 245, 480, 35);
        confirmPasswordField.setFont(new Font("Arial", Font.PLAIN, 14));
        confirmPasswordField.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(new Color(200, 200, 200), 1, true),
            BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));
        formPanel.add(confirmPasswordField);
        
        // Voter ID field
        JLabel voterIdLabel = new JLabel("Voter ID");
        voterIdLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        voterIdLabel.setForeground(NAVY);
        voterIdLabel.setBounds(30, 290, 150, 20);
        formPanel.add(voterIdLabel);
        
        voterIdField = new JTextField();
        voterIdField.setBounds(30, 315, 225, 35);
        voterIdField.setFont(new Font("Arial", Font.PLAIN, 14));
        voterIdField.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(new Color(200, 200, 200), 1, true),
            BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));
        formPanel.add(voterIdField);
        
        // Aadhar Number field
        JLabel aadharLabel = new JLabel("Aadhar Number");
        aadharLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        aadharLabel.setForeground(NAVY);
        aadharLabel.setBounds(285, 290, 150, 20);
        formPanel.add(aadharLabel);
        
        aadharField = new JTextField();
        aadharField.setBounds(285, 315, 225, 35);
        aadharField.setFont(new Font("Arial", Font.PLAIN, 14));
        aadharField.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(new Color(200, 200, 200), 1, true),
            BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));
        formPanel.add(aadharField);
        
        // Mobile Number field
        JLabel mobileLabel = new JLabel("Mobile Number");
        mobileLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        mobileLabel.setForeground(NAVY);
        mobileLabel.setBounds(30, 360, 150, 20);
        formPanel.add(mobileLabel);
        
        mobileField = new JTextField();
        mobileField.setBounds(30, 385, 225, 35);
        mobileField.setFont(new Font("Arial", Font.PLAIN, 14));
        mobileField.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(new Color(200, 200, 200), 1, true),
            BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));
        formPanel.add(mobileField);
        
        // Email field
        JLabel emailLabel = new JLabel("Email");
        emailLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        emailLabel.setForeground(NAVY);
        emailLabel.setBounds(285, 360, 150, 20);
        formPanel.add(emailLabel);
        
        emailField = new JTextField();
        emailField.setBounds(285, 385, 225, 35);
        emailField.setFont(new Font("Arial", Font.PLAIN, 14));
        emailField.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(new Color(200, 200, 200), 1, true),
            BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));
        formPanel.add(emailField);
        
        // Address field
        JLabel addressLabel = new JLabel("Address");
        addressLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        addressLabel.setForeground(NAVY);
        addressLabel.setBounds(30, 430, 150, 20);
        formPanel.add(addressLabel);
        
        addressArea = new JTextArea();
        addressArea.setLineWrap(true);
        addressArea.setWrapStyleWord(true);
        addressArea.setFont(new Font("Arial", Font.PLAIN, 14));
        addressArea.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(new Color(200, 200, 200), 1, true),
            BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));
        
        JScrollPane addressScrollPane = new JScrollPane(addressArea);
        addressScrollPane.setBounds(30, 455, 480, 70);
        formPanel.add(addressScrollPane);
        
        // Role field (dropdown)
        JLabel roleLabel = new JLabel("Role");
        roleLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        roleLabel.setForeground(NAVY);
        roleLabel.setBounds(30, 535, 100, 20);
        formPanel.add(roleLabel);
        
        String[] roles = {"voter", "admin"};
        roleComboBox = new JComboBox<>(roles);
        roleComboBox.setBounds(30, 560, 480, 35);
        roleComboBox.setFont(new Font("Arial", Font.PLAIN, 14));
        roleComboBox.setBackground(WHITE);
        formPanel.add(roleComboBox);
        
        // Register button
        JButton registerButton = new JButton("Register");
        registerButton.setBounds(180, 480, 200, 40);
        registerButton.setFont(new Font("Arial", Font.BOLD, 16));
        registerButton.setForeground(WHITE);
        registerButton.setBackground(GREEN);
        registerButton.setBorderPainted(false);
        registerButton.setFocusPainted(false);
        registerButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        registerButton.addActionListener(this::signupButtonClicked);
        contentPanel.add(registerButton);
        
        // Close button (X in the corner)
        JButton closeButton = new JButton("×");
        closeButton.setBounds(560, 10, 30, 30);
        closeButton.setFont(new Font("Arial", Font.BOLD, 18));
        closeButton.setForeground(NAVY);
        closeButton.setBackground(null);
        closeButton.setBorderPainted(false);
        closeButton.setContentAreaFilled(false);
        closeButton.setFocusPainted(false);
        closeButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        closeButton.addActionListener(e -> System.exit(0));
        
        // Back to login link
        JButton backButton = new JButton("Already have an account? Login");
        backButton.setBounds(175, 660, 250, 30);
        backButton.setFont(new Font("Arial", Font.PLAIN, 12));
        backButton.setForeground(NAVY);
        backButton.setBackground(null);
        backButton.setBorderPainted(false);
        backButton.setContentAreaFilled(false);
        backButton.setFocusPainted(false);
        backButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        backButton.addActionListener(e -> {
            LoginForm loginForm = new LoginForm();
            loginForm.frame.setVisible(true);
            frame.dispose();
        });
        
        // Add all components to the frame
        frame.add(flagPanel);
        frame.add(contentPanel);
        frame.add(closeButton);
        frame.add(backButton);
        
        // Make the frame draggable
        addDraggability();
        
        // Center the frame on the screen
        frame.setLocationRelativeTo(null);
    }
    
    private void addDraggability() {
        final Point[] dragPoint = {new Point(0, 0)};
        frame.addMouseListener(new MouseAdapter() {
            public void mousePressed(MouseEvent e) {
                dragPoint[0] = e.getPoint();
            }
        });
        frame.addMouseMotionListener(new MouseMotionAdapter() {
            public void mouseDragged(MouseEvent e) {
                Point currentLocation = frame.getLocation();
                frame.setLocation(
                    currentLocation.x + e.getX() - dragPoint[0].x,
                    currentLocation.y + e.getY() - dragPoint[0].y
                );
            }
        });
    }

    private void signupButtonClicked(ActionEvent e) {
        String username = usernameField.getText();
        String password = new String(passwordField.getPassword());
        String confirmPassword = new String(confirmPasswordField.getPassword());
        String role = (String) roleComboBox.getSelectedItem();
        String fullName = fullNameField.getText();
        String voterId = voterIdField.getText();
        String aadhar = aadharField.getText();
        String mobile = mobileField.getText();
        String email = emailField.getText();
        String address = addressArea.getText();
        
        // Validate inputs
        if (username.trim().isEmpty() || password.trim().isEmpty() || fullName.trim().isEmpty()) {
            showMessage("Username, password and full name are required", "Validation Error");
            return;
        }
        
        if (!password.equals(confirmPassword)) {
            showMessage("Passwords do not match", "Validation Error");
            return;
        }
        
        // Check if the username already exists
        if (checkIfUserExists(username)) {
            showMessage("Username already exists. Please choose another username.", "Registration Error");
            return;
        }
        
        // Check if Voter ID already exists (if provided)
        if (!voterId.trim().isEmpty() && checkIfVoterIdExists(voterId)) {
            showMessage("Voter ID already registered. Please check your details.", "Registration Error");
            return;
        }
        
        // Check if Aadhar already exists (if provided)
        if (!aadhar.trim().isEmpty() && checkIfAadharExists(aadhar)) {
            showMessage("Aadhar number already registered. Please check your details.", "Registration Error");
            return;
        }
        
        // All validations passed, register the user
        if (registerUser(username, password, role, fullName, voterId, aadhar, mobile, email, address)) {
            showSuccessDialog();
            // Open login form
            LoginForm loginForm = new LoginForm();
            loginForm.frame.setVisible(true);
            frame.dispose();
        } else {
            showMessage("Registration failed. Please try again later.", "Registration Error");
        }
    }
    
    private boolean checkIfUserExists(String username) {
        try (Connection conn = DBConnection.getConnection()) {
            String sql = "SELECT COUNT(*) FROM users WHERE username = ?";
            try (PreparedStatement pst = conn.prepareStatement(sql)) {
                pst.setString(1, username);
                ResultSet rs = pst.executeQuery();
                if (rs.next() && rs.getInt(1) > 0) {
                    return true;
                }
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
            showMessage("Database error: " + ex.getMessage(), "Error");
        }
        return false;
    }
    
    private boolean checkIfVoterIdExists(String voterId) {
        try (Connection conn = DBConnection.getConnection()) {
            String sql = "SELECT COUNT(*) FROM users WHERE voter_id = ? AND voter_id IS NOT NULL";
            try (PreparedStatement pst = conn.prepareStatement(sql)) {
                pst.setString(1, voterId);
                ResultSet rs = pst.executeQuery();
                if (rs.next() && rs.getInt(1) > 0) {
                    return true;
                }
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
            showMessage("Database error: " + ex.getMessage(), "Error");
        }
        return false;
    }
    
    private boolean checkIfAadharExists(String aadhar) {
        try (Connection conn = DBConnection.getConnection()) {
            String sql = "SELECT COUNT(*) FROM users WHERE aadhar_number = ? AND aadhar_number IS NOT NULL";
            try (PreparedStatement pst = conn.prepareStatement(sql)) {
                pst.setString(1, aadhar);
                ResultSet rs = pst.executeQuery();
                if (rs.next() && rs.getInt(1) > 0) {
                    return true;
                }
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
            showMessage("Database error: " + ex.getMessage(), "Error");
        }
        return false;
    }
    
    private boolean registerUser(String username, String password, String role, String fullName, 
            String voterId, String aadhar, String mobile, String email, String address) {
        
        try (Connection conn = DBConnection.getConnection()) {
            String sql = "INSERT INTO users (username, password, role, full_name, voter_id, " +
                         "aadhar_number, mobile_number, email, address, registered_date) " +
                         "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, NOW())";
                         
            try (PreparedStatement pst = conn.prepareStatement(sql)) {
                pst.setString(1, username);
                pst.setString(2, password);
                pst.setString(3, role);
                pst.setString(4, fullName);
                
                // Handle optional fields
                if (voterId.trim().isEmpty()) {
                    pst.setNull(5, Types.VARCHAR);
                } else {
                    pst.setString(5, voterId);
                }
                
                if (aadhar.trim().isEmpty()) {
                    pst.setNull(6, Types.VARCHAR);
                } else {
                    pst.setString(6, aadhar);
                }
                
                if (mobile.trim().isEmpty()) {
                    pst.setNull(7, Types.VARCHAR);
                } else {
                    pst.setString(7, mobile);
                }
                
                if (email.trim().isEmpty()) {
                    pst.setNull(8, Types.VARCHAR);
                } else {
                    pst.setString(8, email);
                }
                
                if (address.trim().isEmpty()) {
                    pst.setNull(9, Types.VARCHAR);
                } else {
                    pst.setString(9, address);
                }
                
                int rowsAffected = pst.executeUpdate();
                return rowsAffected > 0;
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
            showMessage("Database error: " + ex.getMessage(), "Error");
        }
        return false;
    }
    
    private void showSuccessDialog() {
        JDialog successDialog = new JDialog(frame, "Registration Success", true);
        successDialog.setSize(400, 250);
        successDialog.setLayout(new BorderLayout());
        successDialog.setLocationRelativeTo(frame);
        successDialog.setUndecorated(true);
        successDialog.setShape(new RoundRectangle2D.Double(0, 0, 400, 250, 15, 15));
        
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(WHITE);
        panel.setBorder(new LineBorder(NAVY, 1));
        
        // Flag bands at top
        JPanel flagBands = new JPanel(new GridLayout(1, 3));
        JPanel saffronPanel = new JPanel();
        saffronPanel.setBackground(SAFFRON);
        JPanel whitePanel = new JPanel();
        whitePanel.setBackground(WHITE);
        JPanel greenPanel = new JPanel();
        greenPanel.setBackground(GREEN);
        
        flagBands.add(saffronPanel);
        flagBands.add(whitePanel);
        flagBands.add(greenPanel);
        flagBands.setPreferredSize(new Dimension(400, 15));
        panel.add(flagBands, BorderLayout.NORTH);
        
        // Content
        JPanel contentPanel = new JPanel();
        contentPanel.setLayout(new BoxLayout(contentPanel, BoxLayout.Y_AXIS));
        contentPanel.setBackground(WHITE);
        contentPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        JLabel checkmarkLabel = new JLabel("✓");
        checkmarkLabel.setFont(new Font("Arial", Font.BOLD, 48));
        checkmarkLabel.setForeground(GREEN);
        checkmarkLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        JLabel successLabel = new JLabel("Registration Successful!");
        successLabel.setFont(new Font("Arial", Font.BOLD, 20));
        successLabel.setForeground(NAVY);
        successLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        JLabel thanksLabel = new JLabel("You can now log in with your credentials.");
        thanksLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        thanksLabel.setForeground(NAVY);
        thanksLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        contentPanel.add(Box.createVerticalGlue());
        contentPanel.add(checkmarkLabel);
        contentPanel.add(Box.createRigidArea(new Dimension(0, 15)));
        contentPanel.add(successLabel);
        contentPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        contentPanel.add(thanksLabel);
        contentPanel.add(Box.createVerticalGlue());
        
        panel.add(contentPanel, BorderLayout.CENTER);
        
        // Button
        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(WHITE);
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(0, 0, 20, 0));
        
        JButton closeButton = new JButton("Login Now");
        closeButton.setFont(new Font("Arial", Font.BOLD, 14));
        closeButton.setForeground(WHITE);
        closeButton.setBackground(GREEN);
        closeButton.setBorderPainted(false);
        closeButton.setFocusPainted(false);
        closeButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        closeButton.addActionListener(e -> successDialog.dispose());
        
        buttonPanel.add(closeButton);
        panel.add(buttonPanel, BorderLayout.SOUTH);
        
        successDialog.add(panel);
        successDialog.setVisible(true);
    }
    
    private void showMessage(String message, String title) {
        JDialog dialog = new JDialog(frame, title, true);
        dialog.setLayout(new BorderLayout());
        dialog.setSize(300, 150);
        dialog.setLocationRelativeTo(frame);
        
        JLabel messageLabel = new JLabel(message);
        messageLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        messageLabel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        messageLabel.setHorizontalAlignment(SwingConstants.CENTER);
        
        JButton okButton = new JButton("OK");
        okButton.setPreferredSize(new Dimension(80, 30));
        okButton.addActionListener(e -> dialog.dispose());
        
        JPanel buttonPanel = new JPanel();
        buttonPanel.add(okButton);
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
        
        dialog.add(messageLabel, BorderLayout.CENTER);
        dialog.add(buttonPanel, BorderLayout.SOUTH);
        dialog.setUndecorated(true);
        dialog.setShape(new RoundRectangle2D.Double(0, 0, 300, 150, 15, 15));
        dialog.setVisible(true);
    }
}