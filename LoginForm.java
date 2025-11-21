import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import javax.swing.*;
import javax.swing.border.*;
import java.awt.geom.RoundRectangle2D;

public class LoginForm {
    JFrame frame;
    private JTextField usernameField;
    private JPasswordField passwordField;
    
    // Indian flag colors - more muted and aesthetic
    private static final Color SAFFRON = new Color(226, 135, 67);
    private static final Color GREEN = new Color(19, 136, 8);
    private static final Color WHITE = new Color(248, 248, 248);
    private static final Color NAVY = new Color(35, 35, 97);
    private static final Color BACKGROUND = new Color(245, 245, 245);

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        EventQueue.invokeLater(() -> {
            try {
                LoginForm window = new LoginForm();
                window.frame.setVisible(true);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }

    public LoginForm() {
        initialize();
    }

    private void initialize() {
        frame = new JFrame("Indian Voting System");
        frame.setBounds(100, 100, 450, 550);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setUndecorated(true); // Remove window decorations for a cleaner look
        frame.setShape(new RoundRectangle2D.Double(0, 0, 450, 550, 15, 15)); // Rounded corners
        frame.setLayout(null);
        frame.getContentPane().setBackground(BACKGROUND);
        
        // Flag-inspired design panel at the top
        JPanel flagPanel = new JPanel();
        flagPanel.setBounds(0, 0, 450, 90);
        flagPanel.setLayout(null);
        
        // Saffron band
        JPanel saffronBand = new JPanel();
        saffronBand.setBounds(0, 0, 450, 30);
        saffronBand.setBackground(SAFFRON);
        
        // White band with Ashoka Chakra (represented by a label)
        JPanel whiteBand = new JPanel();
        whiteBand.setBounds(0, 30, 450, 30);
        whiteBand.setBackground(WHITE);
        whiteBand.setLayout(new GridBagLayout());
        
        JLabel chakraLabel = new JLabel("☸"); // Unicode Dharma Wheel symbol
        chakraLabel.setFont(new Font("Arial", Font.PLAIN, 24));
        chakraLabel.setForeground(NAVY);
        whiteBand.add(chakraLabel);
        
        // Green band
        JPanel greenBand = new JPanel();
        greenBand.setBounds(0, 60, 450, 30);
        greenBand.setBackground(GREEN);
        
        flagPanel.add(saffronBand);
        flagPanel.add(whiteBand);
        flagPanel.add(greenBand);
        
        // Main content panel
        JPanel contentPanel = new JPanel();
        contentPanel.setBounds(20, 110, 410, 390);
        contentPanel.setBackground(WHITE);
        contentPanel.setBorder(new LineBorder(NAVY, 1, true));
        contentPanel.setLayout(null);
        
        // Title label
        JLabel titleLabel = new JLabel("Indian Voting System");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setForeground(NAVY);
        titleLabel.setBounds(75, 20, 300, 30);
        contentPanel.add(titleLabel);
        
        // Subtitle
        JLabel subtitleLabel = new JLabel("Login to your account");
        subtitleLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        subtitleLabel.setForeground(NAVY);
        subtitleLabel.setBounds(135, 50, 200, 20);
        contentPanel.add(subtitleLabel);
        
        // Username field
        JLabel usernameLabel = new JLabel("Username");
        usernameLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        usernameLabel.setForeground(NAVY);
        usernameLabel.setBounds(60, 100, 100, 20);
        contentPanel.add(usernameLabel);
        
        usernameField = new JTextField();
        usernameField.setBounds(60, 125, 290, 35);
        usernameField.setFont(new Font("Arial", Font.PLAIN, 14));
        usernameField.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(new Color(200, 200, 200), 1, true),
            BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));
        contentPanel.add(usernameField);
        
        // Password field
        JLabel passwordLabel = new JLabel("Password");
        passwordLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        passwordLabel.setForeground(NAVY);
        passwordLabel.setBounds(60, 175, 100, 20);
        contentPanel.add(passwordLabel);
        
        passwordField = new JPasswordField();
        passwordField.setBounds(60, 200, 290, 35);
        passwordField.setFont(new Font("Arial", Font.PLAIN, 14));
        passwordField.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(new Color(200, 200, 200), 1, true),
            BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));
        // Add key listener to handle Enter key press
        passwordField.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    loginButtonClicked(new ActionEvent(this, ActionEvent.ACTION_PERFORMED, ""));
                }
            }
        });
        contentPanel.add(passwordField);
        
        // Login button
        JButton loginButton = new JButton("Login");
        loginButton.setBounds(60, 260, 290, 40);
        loginButton.setFont(new Font("Arial", Font.BOLD, 14));
        loginButton.setForeground(WHITE);
        loginButton.setBackground(SAFFRON);
        loginButton.setBorderPainted(false);
        loginButton.setFocusPainted(false);
        loginButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        loginButton.addActionListener(this::loginButtonClicked);
        contentPanel.add(loginButton);
        
        // Sign up button/link
        JButton signupButton = new JButton("Don't have an account? Sign up");
        signupButton.setBounds(60, 310, 290, 30);
        signupButton.setFont(new Font("Arial", Font.PLAIN, 12));
        signupButton.setForeground(GREEN);
        signupButton.setBackground(null);
        signupButton.setBorderPainted(false);
        signupButton.setContentAreaFilled(false);
        signupButton.setFocusPainted(false);
        signupButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        signupButton.addActionListener(e -> {
            SignUpForm signUpForm = new SignUpForm();
            signUpForm.frame.setVisible(true);
            frame.dispose();
        });
        contentPanel.add(signupButton);
        
        // Close button (X in the corner)
        JButton closeButton = new JButton("×");
        closeButton.setBounds(410, 10, 30, 30);
        closeButton.setFont(new Font("Arial", Font.BOLD, 18));
        closeButton.setForeground(NAVY);
        closeButton.setBackground(null);
        closeButton.setBorderPainted(false);
        closeButton.setContentAreaFilled(false);
        closeButton.setFocusPainted(false);
        closeButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        closeButton.addActionListener(e -> System.exit(0));
        
        // Footer
        JLabel footerLabel = new JLabel("© 2025 Election Commission of India");
        footerLabel.setFont(new Font("Arial", Font.PLAIN, 12));
        footerLabel.setForeground(NAVY);
        footerLabel.setBounds(125, 510, 300, 20);
        
        // Set default button (responds to Enter key)
        frame.getRootPane().setDefaultButton(loginButton);
        
        // Add all components to the frame
        frame.add(flagPanel);
        frame.add(contentPanel);
        frame.add(closeButton);
        frame.add(footerLabel);
        
        // Make the frame draggable
        addDraggability();
        
        // Center the frame on screen
        frame.setLocationRelativeTo(null);
        
        // Focus on username field initially
        usernameField.requestFocusInWindow();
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

    private void loginButtonClicked(ActionEvent e) {
        String username = usernameField.getText();
        String password = new String(passwordField.getPassword());
        
        if (username.isEmpty() || password.isEmpty()) {
            showMessage("Please enter both username and password", "Validation Error");
            return;
        }
        
        // Show loading cursor
        frame.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
        
        // Use SwingWorker to perform authentication in background
        SwingWorker<Object[], Void> worker = new SwingWorker<>() {
            @Override
            protected Object[] doInBackground() {
                boolean authenticated = false;
                String role = null;
                String fullName = null;
                int userId = -1;
                
                try (Connection conn = DBConnection.getConnection()) {
                    // Query the database to find the user with the given username and password
                    String sql = "SELECT user_id, role, full_name FROM users WHERE username = ? AND password = ? AND status = 'active'";
                    try (PreparedStatement pst = conn.prepareStatement(sql)) {
                        pst.setString(1, username);
                        pst.setString(2, password);
                        ResultSet rs = pst.executeQuery();
                        
                        if (rs.next()) {
                            authenticated = true;
                            role = rs.getString("role");
                            fullName = rs.getString("full_name");
                            userId = rs.getInt("user_id");
                            
                            // Update the last login timestamp
                            String updateSql = "UPDATE users SET last_login = NOW() WHERE user_id = ?";
                            try (PreparedStatement updatePst = conn.prepareStatement(updateSql)) {
                                updatePst.setInt(1, userId);
                                updatePst.executeUpdate();
                            }
                        }
                    }
                } catch (SQLException ex) {
                    ex.printStackTrace();
                }
                
                return new Object[]{authenticated, role, fullName, userId};
            }
            
            @Override
            protected void done() {
                // Reset cursor
                frame.setCursor(Cursor.getDefaultCursor());
                
                try {
                    Object[] result = get();
                    boolean authenticated = (boolean) result[0];
                    String role = (String) result[1];
                    String fullName = (String) result[2];
                    int userId = (int) result[3];
                    
                    if (authenticated) {
                        if ("admin".equals(role)) {
                            AdminPanel adminPanel = new AdminPanel(username, userId, fullName);
                            adminPanel.frame.setVisible(true);
                            frame.dispose();
                        } else {
                            VotingPanel votingPanel = new VotingPanel(username, userId, fullName);
                            votingPanel.frame.setVisible(true);
                            frame.dispose();
                        }
                    
                    } else {
                        showMessage("Invalid username or password", "Login Failed");
                        passwordField.setText("");
                        passwordField.requestFocusInWindow();
                    }
                } catch (Exception ex) {
                    ex.printStackTrace();
                    showMessage("An error occurred during login", "System Error");
                }
            }
        };
        
        worker.execute();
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