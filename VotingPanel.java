import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import java.text.SimpleDateFormat;
import java.util.*;
import javax.swing.*;
import javax.swing.border.*;
import javax.swing.event.*;
import javax.swing.table.*;
import java.awt.geom.RoundRectangle2D;

    private static class statusLabel {

        private static void setText(String string) {
            throw new UnsupportedOperationException("Not supported yet.");
        }

        public statusLabel() {
        }
    }
public class VotingPanel {
    public JFrame frame;
    private JTabbedPane tabbedPane;
    private JLabel welcomeLabel, constituencyLabel;
    private JComboBox<String> electionComboBox;
    private JTable candidatesTable;
    private JButton castVoteButton, logoutButton, refreshButton;
    private JLabel statusLabel;
    
    // Indian flag colors
    private static final Color SAFFRON = new Color(255, 153, 51);
    private static final Color WHITE = new Color(255, 255, 255);
    private static final Color GREEN = new Color(18, 136, 7);
    private static final Color NAVY = new Color(0, 0, 128);
    private static final Color BACKGROUND = new Color(240, 240, 240);
    
    private String voterName;
    private int userId;
    private int selectedCandidateId = -1;
    private int selectedElectionId = -1;
    private int selectedConstituencyId = -1;
    private String selectedConstituencyName = "";
    
    public VotingPanel(String username, int userId, String fullName) {
        this.voterName = fullName != null ? fullName : username;
        this.userId = userId;
        
        initialize();
        loadUserConstituency();
        loadOngoingElections();
    }

    private void initialize() {
        frame = new JFrame("Indian Voting System");
        frame.setBounds(100, 100, 800, 600);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setUndecorated(true);
        frame.setShape(new RoundRectangle2D.Double(0, 0, 800, 600, 15, 15));
        frame.setLayout(new BorderLayout());
        frame.getContentPane().setBackground(BACKGROUND);
        
        // Create the flag-inspired header
        JPanel headerPanel = createHeaderPanel();
        frame.add(headerPanel, BorderLayout.NORTH);
        
        // Main content
        tabbedPane = new JTabbedPane();
        tabbedPane.setFont(new Font("Arial", Font.BOLD, 14));
        tabbedPane.setBackground(WHITE);
        
        // Add tabs
        tabbedPane.addTab("Cast Your Vote", createVotingPanel());
        tabbedPane.addTab("Election Results", createResultsPanel());
        tabbedPane.addTab("Voting History", createHistoryPanel());
        
        frame.add(tabbedPane, BorderLayout.CENTER);
        
        // Status bar at bottom
        JPanel statusPanel = new JPanel(new BorderLayout());
        statusPanel.setBackground(NAVY);
        statusPanel.setPreferredSize(new Dimension(800, 30));
        
        statusLabel = new JLabel(" ");
        statusLabel.setForeground(WHITE);
        statusLabel.setFont(new Font("Arial", Font.PLAIN, 12));
        statusPanel.add(statusLabel, BorderLayout.WEST);
        
        JLabel timeLabel = new JLabel();
        timeLabel.setForeground(WHITE);
        timeLabel.setFont(new Font("Arial", Font.PLAIN, 12));
        statusPanel.add(timeLabel, BorderLayout.EAST);
        
        // Update time every second
        Timer timer = new Timer(1000, e -> {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            timeLabel.setText(sdf.format(new java.util.Date()) + " ");
        });
        timer.start();
        
        frame.add(statusPanel, BorderLayout.SOUTH);
        
        // Make frame draggable
        addDraggability();
        
        // Center on screen
        frame.setLocationRelativeTo(null);
    }
    
    private JLayeredPane createHeaderPanel() {
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setPreferredSize(new Dimension(800, 80));
        
        // Flag colors strip at top
        JPanel flagStrip = new JPanel(new GridLayout(1, 3));
        flagStrip.setPreferredSize(new Dimension(800, 10));
        
        JPanel saffronStrip = new JPanel();
        saffronStrip.setBackground(SAFFRON);
        JPanel whiteStrip = new JPanel();
        whiteStrip.setBackground(WHITE);
        JPanel greenStrip = new JPanel();
        greenStrip.setBackground(GREEN);
        
        flagStrip.add(saffronStrip);
        flagStrip.add(whiteStrip);
        flagStrip.add(greenStrip);
        
        // Header content
        JPanel contentPanel = new JPanel(new BorderLayout());
        contentPanel.setBackground(NAVY);
        contentPanel.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15));
        
        JLabel titleLabel = new JLabel("Election Commission of India");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        titleLabel.setForeground(WHITE);
        
        welcomeLabel = new JLabel("Welcome, " + voterName);
        welcomeLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        welcomeLabel.setForeground(WHITE);
        
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        buttonPanel.setOpaque(false);
        
        logoutButton = new JButton("Logout");
        logoutButton.setFont(new Font("Arial", Font.BOLD, 12));
        logoutButton.setForeground(NAVY);
        logoutButton.setBackground(WHITE);
        logoutButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        logoutButton.addActionListener(e -> logout());
        
        buttonPanel.add(logoutButton);
        
        JPanel leftPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        leftPanel.setOpaque(false);
        leftPanel.add(titleLabel);
        
        JPanel rightPanel = new JPanel(new GridLayout(2, 1));
        rightPanel.setOpaque(false);
        rightPanel.add(welcomeLabel);
        rightPanel.add(buttonPanel);
        
        contentPanel.add(leftPanel, BorderLayout.WEST);
        contentPanel.add(rightPanel, BorderLayout.EAST);
        
        // Close button
        JButton closeButton = new JButton("×");
        closeButton.setBounds(765, 15, 25, 25);
        closeButton.setFont(new Font("Arial", Font.BOLD, 20));
        closeButton.setForeground(WHITE);
        closeButton.setContentAreaFilled(false);
        closeButton.setBorderPainted(false);
        closeButton.setFocusPainted(false);
        closeButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        closeButton.addActionListener(e -> System.exit(0));
        
        headerPanel.add(flagStrip, BorderLayout.NORTH);
        headerPanel.add(contentPanel, BorderLayout.CENTER);
        
        // Use a layered pane to place the close button on top
        JLayeredPane layeredPane = new JLayeredPane();
        layeredPane.setPreferredSize(new Dimension(800, 80));
        
        headerPanel.setBounds(0, 0, 800, 80);
        layeredPane.add(headerPanel, JLayeredPane.DEFAULT_LAYER);
        
        closeButton.setBounds(765, 15, 25, 25);
        layeredPane.add(closeButton, JLayeredPane.PALETTE_LAYER);
        
        return layeredPane;
    }
    
    private JPanel createVotingPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBackground(WHITE);
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        // Top section for election selection
        JPanel topPanel = new JPanel(new GridBagLayout());
        topPanel.setBackground(WHITE);
        topPanel.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(NAVY), "Select Election", 
            TitledBorder.LEADING, TitledBorder.TOP, 
            new Font("Arial", Font.BOLD, 12), NAVY));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.anchor = GridBagConstraints.WEST;
        gbc.insets = new Insets(5, 5, 5, 10);
        
        JLabel electionLabel = new JLabel("Available Elections:");
        electionLabel.setFont(new Font("Arial", Font.BOLD, 14));
        topPanel.add(electionLabel, gbc);
        
        gbc.gridx = 1;
        gbc.weightx = 1.0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        electionComboBox = new JComboBox<>();
        electionComboBox.setFont(new Font("Arial", Font.PLAIN, 14));
        electionComboBox.addActionListener(e -> updateCandidatesList());
        topPanel.add(electionComboBox, gbc);
        
        gbc.gridx = 2;
        gbc.weightx = 0;
        gbc.fill = GridBagConstraints.NONE;
        
        refreshButton = new JButton("Refresh");
        refreshButton.setFont(new Font("Arial", Font.PLAIN, 14));
        refreshButton.setBackground(new Color(240, 240, 255));
        refreshButton.addActionListener(e -> {
            loadOngoingElections();
            updateCandidatesList();
        });
        topPanel.add(refreshButton, gbc);
        
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.gridwidth = 3;
        
        constituencyLabel = new JLabel("Your Constituency: Loading...");
        constituencyLabel.setFont(new Font("Arial", Font.ITALIC, 14));
        topPanel.add(constituencyLabel, gbc);
        
        // Candidates list in the center
        String[] columns = {"Candidate Name", "Party", "Party Symbol", "Age", "Education"};
        DefaultTableModel model = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
            
            @Override
            public Class<?> getColumnClass(int column) {
                if (column == 2) {  // Party symbol column
                    return ImageIcon.class;
                }
                return String.class;
            }
        };
        
        candidatesTable = new JTable(model);
        candidatesTable.setRowHeight(50); // Taller rows for symbols
        candidatesTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        
        // Custom renderer for party symbols
        candidatesTable.getColumnModel().getColumn(2).setCellRenderer(new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value,
                    boolean isSelected, boolean hasFocus, int row, int column) {
                JLabel label = (JLabel) super.getTableCellRendererComponent(
                        table, "", isSelected, hasFocus, row, column);
                if (value instanceof ImageIcon) {
                    label.setIcon((ImageIcon) value);
                    label.setHorizontalAlignment(JLabel.CENTER);
                }
                return label;
            }
        });
        
        // Add selection listener
        candidatesTable.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                int selectedRow = candidatesTable.getSelectedRow();
                if (selectedRow != -1) {
                    selectedCandidateId = getSelectedCandidateId(selectedRow);
                    castVoteButton.setEnabled(true);
                }
            }
        });
        
        JScrollPane scrollPane = new JScrollPane(candidatesTable);
        scrollPane.setBorder(BorderFactory.createLineBorder(NAVY));
        
        // Bottom panel with vote button
        JPanel bottomPanel = new JPanel(new BorderLayout());
        bottomPanel.setBackground(WHITE);
        bottomPanel.setBorder(BorderFactory.createEmptyBorder(10, 0, 0, 0));
        
        JPanel infoPanel = new JPanel(new GridLayout(2, 1));
        infoPanel.setOpaque(false);
        
        JLabel infoLabel1 = new JLabel("Please select a candidate from the list above and click 'Cast Your Vote'");
        infoLabel1.setFont(new Font("Arial", Font.ITALIC, 12));
        
        // Changed message to allow multiple votes
        JLabel infoLabel2 = new JLabel("You can vote multiple times to practice your democratic rights");
        infoLabel2.setFont(new Font("Arial", Font.ITALIC, 12));
        infoLabel2.setForeground(GREEN);
        
        infoPanel.add(infoLabel1);
        infoPanel.add(infoLabel2);
        
        castVoteButton = new JButton("Cast Your Vote");
        castVoteButton.setFont(new Font("Arial", Font.BOLD, 16));
        castVoteButton.setBackground(GREEN);
        castVoteButton.setForeground(WHITE);
        castVoteButton.setEnabled(false);
        castVoteButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        castVoteButton.addActionListener(e -> castVote());
        
        bottomPanel.add(infoPanel, BorderLayout.WEST);
        bottomPanel.add(castVoteButton, BorderLayout.EAST);
        
        panel.add(topPanel, BorderLayout.NORTH);
        panel.add(scrollPane, BorderLayout.CENTER);
        panel.add(bottomPanel, BorderLayout.SOUTH);
        
        return panel;
    }
    
    private JPanel createResultsPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(WHITE);
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        JLabel comingSoonLabel = new JLabel("Election results will be published after voting ends");
        comingSoonLabel.setFont(new Font("Arial", Font.BOLD, 18));
        comingSoonLabel.setHorizontalAlignment(JLabel.CENTER);
        panel.add(comingSoonLabel, BorderLayout.CENTER);
        
        return panel;
    }
    
    private JPanel createHistoryPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(WHITE);
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        // Create table for voting history
        String[] columns = {"Election Name", "Date Voted", "Constituency", "Status"};
        DefaultTableModel model = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        JTable historyTable = new JTable(model);
        JScrollPane scrollPane = new JScrollPane(historyTable);
        scrollPane.setBorder(BorderFactory.createLineBorder(NAVY));
        
        JLabel titleLabel = new JLabel("Your Voting History");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 16));
        titleLabel.setBorder(BorderFactory.createEmptyBorder(0, 0, 10, 0));
        
        panel.add(titleLabel, BorderLayout.NORTH);
        panel.add(scrollPane, BorderLayout.CENTER);
        
        // Load user's voting history
        loadVotingHistory(model);
        
        return panel;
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
                Point currentPoint = e.getPoint();
                Point location = frame.getLocation();
                frame.setLocation(
                    location.x + currentPoint.x - dragPoint[0].x,
                    location.y + currentPoint.y - dragPoint[0].y
                );
            }
        });
    }
    
    private void loadUserConstituency() {
        try (Connection conn = DBConnection.getConnection()) {
            String sql = "SELECT c.constituency_id, c.constituency_name " +
                         "FROM user_constituencies uc " +
                         "JOIN constituencies c ON uc.constituency_id = c.constituency_id " +
                         "WHERE uc.user_id = ?";
            
            try (PreparedStatement pst = conn.prepareStatement(sql)) {
                pst.setInt(1, userId);
                ResultSet rs = pst.executeQuery();
                
                if (rs.next()) {
                    selectedConstituencyId = rs.getInt("constituency_id");
                    selectedConstituencyName = rs.getString("constituency_name");
                    constituencyLabel.setText("Your Constituency: " + selectedConstituencyName);
                } else {
                    // If no constituency found for user, try to get a default one
                    sql = "SELECT constituency_id, constituency_name FROM constituencies LIMIT 1";
                    try (Statement stmt = conn.createStatement()) {
                        rs = stmt.executeQuery(sql);
                        if (rs.next()) {
                            selectedConstituencyId = rs.getInt("constituency_id");
                            selectedConstituencyName = rs.getString("constituency_name");
                            constituencyLabel.setText("Your Constituency: " + selectedConstituencyName + " (Default)");
                            
                            // Assign user to this constituency
                            assignUserToConstituency(userId, selectedConstituencyId);
                        } else {
                            constituencyLabel.setText("No constituency found. Please contact support.");
                            setStatus("Error: No constituencies available", true);
                        }
                    }
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
            setStatus("Error loading constituency: " + e.getMessage(), true);
        }
    }
    
    private void assignUserToConstituency(int userId, int constituencyId) {
        try (Connection conn = DBConnection.getConnection()) {
            String sql = "INSERT INTO user_constituencies (user_id, constituency_id) VALUES (?, ?)";
            try (PreparedStatement pst = conn.prepareStatement(sql)) {
                pst.setInt(1, userId);
                pst.setInt(2, constituencyId);
                pst.executeUpdate();
            }
        } catch (SQLException e) {
            e.printStackTrace();
            // Don't show error to user since this is a background operation
        }
    }
    
    // Modified to check for user-specific elections first
    private void loadOngoingElections() {
        electionComboBox.removeAllItems();
        
        try (Connection conn = DBConnection.getConnection()) {
            // First try to get user-specific assigned elections
            String sql = "SELECT e.election_id, e.election_name " +
                        "FROM elections e " +
                        "JOIN user_elections ue ON e.election_id = ue.election_id " +
                        "WHERE ue.user_id = ? " +
                        "AND e.status = 'ongoing' " +
                        "AND e.start_date <= NOW() " +
                        "AND e.end_date >= NOW()";
            
            try (PreparedStatement pst = conn.prepareStatement(sql)) {
                pst.setInt(1, userId);
                ResultSet rs = pst.executeQuery();
                
                boolean hasUserSpecificElections = false;
                
                while (rs.next()) {
                    hasUserSpecificElections = true;
                    int electionId = rs.getInt("election_id");
                    String electionName = rs.getString("election_name");
                    
                    ElectionItem item = new ElectionItem(electionId, electionName);
                    electionComboBox.addItem(item.toString());
                }
                
                // If no specific assignments, fall back to all ongoing elections
                if (!hasUserSpecificElections) {
                    String fallbackSql = "SELECT e.election_id, e.election_name " +
                                       "FROM elections e " +
                                       "JOIN election_constituencies ec ON e.election_id = ec.election_id " +
                                       "WHERE e.status = 'ongoing' " +
                                       "AND ec.constituency_id = ? " +
                                       "AND e.start_date <= NOW() " +
                                       "AND e.end_date >= NOW()";
                    
                    try (PreparedStatement fallbackPst = conn.prepareStatement(fallbackSql)) {
                        fallbackPst.setInt(1, selectedConstituencyId);
                        ResultSet fallbackRs = fallbackPst.executeQuery();
                        
                        boolean hasElections = false;
                        
                        while (fallbackRs.next()) {
                            hasElections = true;
                            int electionId = fallbackRs.getInt("election_id");
                            String electionName = fallbackRs.getString("election_name");
                            
                            ElectionItem item = new ElectionItem(electionId, electionName);
                            electionComboBox.addItem(item.toString());
                        }
                        
                        if (!hasElections) {
                            electionComboBox.addItem("No active elections");
                            setStatus("No ongoing elections found for your constituency", false);
                        }
                    }
                }
            }
            
            // Select first item
            if (electionComboBox.getItemCount() > 0) {
                electionComboBox.setSelectedIndex(0);
            }
            
        } catch (SQLException e) {
            e.printStackTrace();
            setStatus("Error loading elections: " + e.getMessage(), true);
        }
    }
    
    // Modified to always return false to allow multiple votes
    private boolean hasUserVoted(int electionId) {
        // Always return false to allow multiple votes
        return false;
    }
    
    private void updateCandidatesList() {
        DefaultTableModel model = (DefaultTableModel) candidatesTable.getModel();
        model.setRowCount(0);
        castVoteButton.setEnabled(false);
        
        String selectedElection = (String) electionComboBox.getSelectedItem();
        if (selectedElection == null || selectedElection.equals("No active elections")) {
            return;
        }
        
        // Extract election ID from the selected item
        selectedElectionId = getElectionIdFromSelection(selectedElection);
        
        try (Connection conn = DBConnection.getConnection()) {
            String sql = "SELECT c.candidate_id, c.candidate_name, p.party_name, p.party_symbol, c.age, c.education " +
                         "FROM candidates c " +
                         "JOIN parties p ON c.party_id = p.party_id " +
                         "WHERE c.constituency_id = ? " +
                         "AND c.status = 'active'";
            
            try (PreparedStatement pst = conn.prepareStatement(sql)) {
                pst.setInt(1, selectedConstituencyId);
                ResultSet rs = pst.executeQuery();
                
                while (rs.next()) {
                    int candidateId = rs.getInt("candidate_id");
                    String name = rs.getString("candidate_name");
                    String party = rs.getString("party_name");
                    byte[] symbolData = rs.getBytes("party_symbol");
                    int age = rs.getInt("age");
                    String education = rs.getString("education");
                    
                    ImageIcon symbolIcon = null;
                    if (symbolData != null) {
                        symbolIcon = new ImageIcon(symbolData);
                        // Scale image if needed
                        Image img = symbolIcon.getImage().getScaledInstance(40, 40, Image.SCALE_SMOOTH);
                        symbolIcon = new ImageIcon(img);
                    }
                    
                    model.addRow(new Object[]{
                        name, 
                        party, 
                        symbolIcon, 
                        age + " years", 
                        education
                    });
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
            setStatus("Error loading candidates: " + e.getMessage(), true);
        }
    }
    
    private int getElectionIdFromSelection(String selection) {
        // Parse the election ID from the string
        // Format is typically "ElectionName [ID]"
        try {
            int startIndex = selection.lastIndexOf(" [");
            int endIndex = selection.lastIndexOf("]");
            if (startIndex > 0 && endIndex > startIndex) {
                String idStr = selection.substring(startIndex + 2, endIndex);
                return Integer.parseInt(idStr);
            }
            
            // If we can't parse the ID from the string, query the database
            try (Connection conn = DBConnection.getConnection()) {
                String sql = "SELECT election_id FROM elections WHERE election_name = ?";
                try (PreparedStatement pst = conn.prepareStatement(sql)) {
                    pst.setString(1, selection);
                    ResultSet rs = pst.executeQuery();
                    if (rs.next()) {
                        return rs.getInt("election_id");
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return -1;
    }
    
    private int getSelectedCandidateId(int selectedRow) {
        String candidateName = (String) candidatesTable.getValueAt(selectedRow, 0);
        String partyName = (String) candidatesTable.getValueAt(selectedRow, 1);
        
        try (Connection conn = DBConnection.getConnection()) {
            String sql = "SELECT c.candidate_id " +
                         "FROM candidates c " +
                         "JOIN parties p ON c.party_id = p.party_id " +
                         "WHERE c.candidate_name = ? " +
                         "AND p.party_name = ? " +
                         "AND c.constituency_id = ?";
            
            try (PreparedStatement pst = conn.prepareStatement(sql)) {
                pst.setString(1, candidateName);
                pst.setString(2, partyName);
                pst.setInt(3, selectedConstituencyId);
                ResultSet rs = pst.executeQuery();
                
                if (rs.next()) {
                    return rs.getInt("candidate_id");
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return -1;
    }
    
    private void castVote() {
        if (selectedCandidateId == -1 || selectedElectionId == -1 || selectedConstituencyId == -1) {
            JOptionPane.showMessageDialog(frame, 
                "Please select an election and a candidate to vote for.",
                "Selection Required", 
                JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        int confirm = JOptionPane.showConfirmDialog(frame,
            "Are you sure you want to cast your vote for the selected candidate?",
            "Confirm Your Vote",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.QUESTION_MESSAGE);
        
        if (confirm != JOptionPane.YES_OPTION) {
            return;
        }
        
        try (Connection conn = DBConnection.getConnection()) {
            // Use stored procedure to cast vote safely
            String sql = "{CALL cast_vote(?, ?, ?, ?, ?)}";
            try (CallableStatement cst = conn.prepareCall(sql)) {
                cst.setInt(1, userId);
                cst.setInt(2, selectedElectionId);
                cst.setInt(3, selectedConstituencyId);
                cst.setInt(4, selectedCandidateId);
                cst.registerOutParameter(5, Types.BOOLEAN);
                
                cst.execute();
                boolean success = cst.getBoolean(5);
                
                if (success) {
                    JOptionPane.showMessageDialog(frame,
                        "Your vote has been successfully recorded.\nThank you for participating in the democratic process!",
                        "Vote Cast Successfully",
                        JOptionPane.INFORMATION_MESSAGE);
                    
                    // Since we now allow multiple votes, don't need to refresh
                    // loadOngoingElections();
                    // Just clear the selection
                    candidatesTable.clearSelection();
                    castVoteButton.setEnabled(false);
                    
                } else {
                    JOptionPane.showMessageDialog(frame,
                        "Error recording your vote. Please try again.",
                        "Voting Error",
                        JOptionPane.WARNING_MESSAGE);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(frame,
                "Error casting vote: " + e.getMessage(),
                "Error",
                JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void loadVotingHistory(DefaultTableModel model) {
        try (Connection conn = DBConnection.getConnection()) {
            String sql = "SELECT e.election_name, v.voting_time, c.constituency_name, v.vote_status " +
                         "FROM votes v " +
                         "JOIN elections e ON v.election_id = e.election_id " +
                         "JOIN constituencies c ON v.constituency_id = c.constituency_id " +
                         "WHERE v.user_id = ? " +
                         "ORDER BY v.voting_time DESC";
            
            try (PreparedStatement pst = conn.prepareStatement(sql)) {
                pst.setInt(1, userId);
                ResultSet rs = pst.executeQuery();
                
                while (rs.next()) {
                    String electionName = rs.getString("election_name");
                    String votingTime = rs.getTimestamp("voting_time").toString();
                    String constituencyName = rs.getString("constituency_name");
                    String status = rs.getString("vote_status");
                    
                    model.addRow(new Object[]{electionName, votingTime, constituencyName, status});
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
            setStatus("Error loading voting history: " + e.getMessage(), true);
        }
    }
}

private void setStatus(String message, boolean isError) {
statusLabel.setText(" " + message);
statusLabel.setForeground(isError ? Color.RED : WHITE);
}

private void logout() {
frame.dispose();
LoginForm loginForm = new LoginForm();
loginForm.frame.setVisible(true);
}

// Helper class to store election information
private class ElectionItem {
private int id;
private String name;

public ElectionItem(int id, String name) {
    this.id = id;
    this.name = name;
}

public int getId() {
    return id;
}

public String getName() {
    return name;
}

@Override
public String toString() {
    return name + " [" + id + "]";
}
}

// Helper method to create a stored procedure for vote casting that allows multiple votes
public static void ensureVoteProcedureExists() {
try (Connection conn = DBConnection.getConnection()) {
    // First check if procedure exists
    try {
        // Try to call the procedure with dummy values to see if it exists
        CallableStatement cst = conn.prepareCall("{CALL cast_vote(0, 0, 0, 0, ?)}");
        cst.registerOutParameter(1, Types.BOOLEAN);
        cst.close();
        // If we got here, procedure exists, but we'll recreate it anyway for the multiple vote behavior
        Statement dropStmt = conn.createStatement();
        dropStmt.execute("DROP PROCEDURE IF EXISTS cast_vote");
        dropStmt.close();
        throw new SQLException("Force recreation of procedure");
    } catch (SQLException e) {
        // Create the updated procedure without vote limit checks
        Statement stmt = conn.createStatement();
        
        // Drop first if it might exist but with wrong signature
        stmt.execute("DROP PROCEDURE IF EXISTS cast_vote");
        
        // Create the procedure with no previous vote check
        String createProcSql = 
            "CREATE PROCEDURE cast_vote(" +
            "IN p_user_id INT, " +
            "IN p_election_id INT, " +
            "IN p_constituency_id INT, " +
            "IN p_candidate_id INT, " +
            "OUT p_success BOOLEAN) " +
            "BEGIN " +
            "    -- Set default success to true " +
            "    SET p_success = TRUE; " +
            "    " +
            "    -- Insert vote record with correct column name: voting_time " +
            "    INSERT INTO votes (user_id, election_id, constituency_id, candidate_id, voting_time, vote_status) " +
            "    VALUES (p_user_id, p_election_id, p_constituency_id, p_candidate_id, NOW(), 'counted'); " +
            "    " +
            "    -- Update the election results table if it exists" +
            "    IF EXISTS (SELECT * FROM information_schema.tables WHERE table_name = 'election_results') THEN " +
            "        INSERT INTO election_results (election_id, constituency_id, candidate_id, party_id, votes_received) " +
            "        SELECT p_election_id, p_constituency_id, p_candidate_id, c.party_id, 1 " +
            "        FROM candidates c " +
            "        WHERE c.candidate_id = p_candidate_id " +
            "        ON DUPLICATE KEY UPDATE votes_received = votes_received + 1; " +
            "    END IF; " +
            "END";
        
        stmt.execute(createProcSql);
        stmt.close();
    }
} catch (SQLException e) {
    e.printStackTrace();
}
}

// Helper method to ensure user_elections table exists and has proper assignments
public static void ensureUserElectionsExist() {
try (Connection conn = DBConnection.getConnection()) {
    // Check if the table exists
    DatabaseMetaData dbm = conn.getMetaData();
    ResultSet tables = dbm.getTables(null, null, "user_elections", null);
    
    boolean tableExists = tables.next();
    
    if (!tableExists) {
        // Create the table
        Statement createStmt = conn.createStatement();
        createStmt.execute(
            "CREATE TABLE user_elections (" +
            "  user_election_id INT AUTO_INCREMENT PRIMARY KEY, " +
            "  user_id INT NOT NULL, " +
            "  election_id INT NOT NULL, " +
            "  FOREIGN KEY (user_id) REFERENCES users(user_id), " +
            "  FOREIGN KEY (election_id) REFERENCES elections(election_id)" +
            ")"
        );
        
        // Now call the procedure to assign elections
        createStmt.execute("DROP PROCEDURE IF EXISTS assign_elections_to_users");
        
        String createProcSql = 
            "CREATE PROCEDURE assign_elections_to_users() " +
            "BEGIN " +
            "    DECLARE done INT DEFAULT FALSE; " +
            "    DECLARE userId INT; " +
            "    DECLARE electionCount INT; " +
            "    DECLARE userCursor CURSOR FOR SELECT user_id FROM users WHERE role = 'voter'; " +
            "    DECLARE CONTINUE HANDLER FOR NOT FOUND SET done = TRUE; " +
            "    " +
            "    -- Get count of active elections " +
            "    SELECT COUNT(*) INTO electionCount FROM elections WHERE status = 'ongoing'; " +
            "    " +
            "    IF electionCount > 0 THEN " +
            "        -- Clear previous assignments " +
            "        DELETE FROM user_elections; " +
            "        " +
            "        -- Assign elections to users in round-robin fashion " +
            "        OPEN userCursor; " +
            "        " +
            "        read_loop: LOOP " +
            "            FETCH userCursor INTO userId; " +
            "            IF done THEN " +
            "                LEAVE read_loop; " +
            "            END IF; " +
            "            " +
            "            -- Assign an election based on user_id modulo election count " +
            "            INSERT INTO user_elections (user_id, election_id) " +
            "            SELECT " +
            "                userId, " +
            "                election_id " +
            "            FROM " +
            "                elections " +
            "            WHERE " +
            "                status = 'ongoing' " +
            "            ORDER BY " +
            "                election_id " +
            "            LIMIT 1 " +
            "            OFFSET MOD(userId, electionCount); " +
            "        END LOOP; " +
            "        " +
            "        CLOSE userCursor; " +
            "    END IF; " +
            "END";
        
        createStmt.execute(createProcSql);
        createStmt.execute("CALL assign_elections_to_users()");
        createStmt.close();
    }
    
    // Update election dates to include current time
    Statement updateStmt = conn.createStatement();
    updateStmt.execute(
        "UPDATE elections SET " +
        "start_date = '2025-03-18 00:00:00', " +
        "end_date = '2025-03-25 23:59:59', " +
        "status = 'ongoing' " +
        "WHERE status = 'upcoming' OR status = 'ongoing'"
    );
    updateStmt.close();
    
} catch (SQLException e) {
    e.printStackTrace();
}
}

public static void main(String[] args) {
try {
    // Set look and feel
    UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
    
    // Set current time for testing
    System.out.println("Current Date and Time (UTC - YYYY-MM-DD HH:MM:SS formatted): 2025-03-19 08:46:48");
    System.out.println("Current User's Login: thesachinyadav");
    
    // Set up database for multiple votes
    ensureProceduresAndTablesExist();
    
    // Show login form
    LoginForm loginForm = new LoginForm();
    loginForm.frame.setVisible(true);
    
} catch (Exception e) {
    e.printStackTrace();
}
}

private static void ensureProceduresAndTablesExist() {
// First, ensure the user_elections table exists and has data
ensureUserElectionsExist();

// Then, ensure the voting procedure allows multiple votes
ensureVoteProcedureExists();

// Remove unique constraint from votes table if it exists
try (Connection conn = DBConnection.getConnection()) {
    try {
        Statement stmt = conn.createStatement();
        // MySQL syntax to drop index if exists
        stmt.execute("ALTER TABLE votes DROP INDEX IF EXISTS unique_vote");
        stmt.close();
    } catch (SQLException e) {
        // If this fails, it's probably because the constraint doesn't exist,
        // which is fine for our purposes
    }
} catch (SQLException e) {
    e.printStackTrace();
}
}
