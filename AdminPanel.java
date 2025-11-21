import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import java.sql.Date;
import java.text.SimpleDateFormat;
import java.util.*;
import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.*;
import java.awt.geom.RoundRectangle2D;

public class AdminPanel {
    public JFrame frame;
    private JTabbedPane tabbedPane;
    private JLabel welcomeLabel;
    private JTable electionsTable, resultsTable;
    private JButton startElectionButton, endElectionButton, refreshButton, logoutButton;
    private JLabel statusLabel;
    
    // Colors
    private static final Color SAFFRON = new Color(226, 135, 67);
    private static final Color GREEN = new Color(19, 136, 8);
    private static final Color WHITE = new Color(248, 248, 248);
    private static final Color NAVY = new Color(35, 35, 97);
    private static final Color BACKGROUND = new Color(245, 245, 245);
    
    private String adminName;
    private int adminId;
    
    public AdminPanel(String username, int userId, String fullName) {
        this.adminName = fullName != null ? fullName : username;
        this.adminId = userId;
        initialize();
        loadData();
    }

    private void initialize() {
        frame = new JFrame("Indian Voting System - Admin Panel");
        frame.setBounds(100, 100, 800, 600);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());
        frame.getContentPane().setBackground(BACKGROUND);
        
        // Header panel
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(NAVY);
        headerPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        // Flag colors at top
        JPanel flagPanel = new JPanel(new GridLayout(1, 3));
        flagPanel.setPreferredSize(new Dimension(800, 10));
        
        JPanel saffronPanel = new JPanel();
        saffronPanel.setBackground(SAFFRON);
        JPanel whitePanel = new JPanel();
        whitePanel.setBackground(WHITE);
        JPanel greenPanel = new JPanel();
        greenPanel.setBackground(GREEN);
        
        flagPanel.add(saffronPanel);
        flagPanel.add(whitePanel);
        flagPanel.add(greenPanel);
        
        headerPanel.add(flagPanel, BorderLayout.NORTH);
        
        welcomeLabel = new JLabel("Welcome, " + adminName + " | Admin Dashboard");
        welcomeLabel.setFont(new Font("Arial", Font.BOLD, 16));
        welcomeLabel.setForeground(WHITE);
        headerPanel.add(welcomeLabel, BorderLayout.WEST);
        
        logoutButton = new JButton("Logout");
        logoutButton.setForeground(WHITE);
        logoutButton.setBackground(GREEN);
        logoutButton.setBorderPainted(false);
        logoutButton.addActionListener(e -> logout());
        
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        buttonPanel.setOpaque(false);
        buttonPanel.add(logoutButton);
        headerPanel.add(buttonPanel, BorderLayout.EAST);
        
        frame.add(headerPanel, BorderLayout.NORTH);
        
        // Main content with tabs
        tabbedPane = new JTabbedPane();
        tabbedPane.setFont(new Font("Arial", Font.BOLD, 12));
        
        // Add election management tab
        tabbedPane.addTab("Election Management", createElectionPanel());
        
        // Add results tab
        tabbedPane.addTab("Election Results", createResultsPanel());
        
        frame.add(tabbedPane, BorderLayout.CENTER);
        
        // Status bar
        statusLabel = new JLabel(" ");
        statusLabel.setForeground(WHITE);
        statusLabel.setFont(new Font("Arial", Font.PLAIN, 12));
        statusLabel.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));
        
        JPanel statusPanel = new JPanel(new BorderLayout());
        statusPanel.setBackground(NAVY);
        statusPanel.add(statusLabel, BorderLayout.WEST);
        
        JLabel dateTimeLabel = new JLabel(getCurrentDateTime());
        dateTimeLabel.setForeground(WHITE);
        dateTimeLabel.setFont(new Font("Arial", Font.PLAIN, 12));
        dateTimeLabel.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));
        statusPanel.add(dateTimeLabel, BorderLayout.EAST);
        
        frame.add(statusPanel, BorderLayout.SOUTH);
        
        // Center on screen
        frame.setLocationRelativeTo(null);
    }
    
    private String getCurrentDateTime() {
        return new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(System.currentTimeMillis());
    }
    
    private JPanel createElectionPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBackground(WHITE);
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        // Control panel
        JPanel controlPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        controlPanel.setBackground(WHITE);
        controlPanel.setBorder(new TitledBorder("Election Controls"));
        
        startElectionButton = new JButton("Start Selected Election");
        startElectionButton.setBackground(GREEN);
        startElectionButton.setForeground(WHITE);
        startElectionButton.addActionListener(e -> startElection());
        
        endElectionButton = new JButton("End Selected Election");
        endElectionButton.setBackground(SAFFRON);
        endElectionButton.setForeground(WHITE);
        endElectionButton.addActionListener(e -> endElection());
        
        refreshButton = new JButton("Refresh Data");
        refreshButton.addActionListener(e -> loadData());
        
        controlPanel.add(startElectionButton);
        controlPanel.add(endElectionButton);
        controlPanel.add(refreshButton);
        
        panel.add(controlPanel, BorderLayout.NORTH);
        
        // Elections table
        String[] columns = {"ID", "Name", "Type", "Start Date", "End Date", "Status"};
        electionsTable = new JTable(new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        });
        
        electionsTable.getTableHeader().setBackground(NAVY);
        electionsTable.getTableHeader().setForeground(WHITE);
        electionsTable.setRowHeight(25);
        
        JScrollPane scrollPane = new JScrollPane(electionsTable);
        panel.add(scrollPane, BorderLayout.CENTER);
        
        return panel;
    }
    
    private JPanel createResultsPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBackground(WHITE);
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        // Filter panel
        JPanel filterPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        filterPanel.setBackground(WHITE);
        filterPanel.setBorder(new TitledBorder("Filter Results"));
        
        JComboBox<String> electionBox = new JComboBox<>();
        electionBox.addItem("All Elections");
        loadElectionNames(electionBox);
        
        JButton applyFilterButton = new JButton("Apply Filter");
        applyFilterButton.addActionListener(e -> 
            filterResults((String)electionBox.getSelectedItem()));
        
        filterPanel.add(new JLabel("Election: "));
        filterPanel.add(electionBox);
        filterPanel.add(applyFilterButton);
        
        panel.add(filterPanel, BorderLayout.NORTH);
        
        // Results table
        String[] columns = {"Election", "Constituency", "Candidate", "Party", "Votes", "Percentage", "Status"};
        resultsTable = new JTable(new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        });
        
        resultsTable.getTableHeader().setBackground(NAVY);
        resultsTable.getTableHeader().setForeground(WHITE);
        resultsTable.setRowHeight(25);
        
        // Custom renderer to highlight winners
        resultsTable.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value, 
                                                       boolean isSelected, boolean hasFocus, 
                                                       int row, int column) {
                Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                
                if (!isSelected) {
                    String status = (String) table.getModel().getValueAt(row, 6);
                    if ("winner".equalsIgnoreCase(status)) {
                        c.setBackground(new Color(220, 255, 220));
                    } else {
                        c.setBackground(WHITE);
                    }
                }
                return c;
            }
        });
        
        JScrollPane scrollPane = new JScrollPane(resultsTable);
        panel.add(scrollPane, BorderLayout.CENTER);
        
        return panel;
    }
    
    private void loadData() {
        loadElections();
        loadResults();
    }
    
    private void loadElections() {
        DefaultTableModel model = (DefaultTableModel) electionsTable.getModel();
        model.setRowCount(0);
        
        try (Connection conn = DBConnection.getConnection()) {
            String sql = "SELECT * FROM elections ORDER BY start_date DESC";
            try (Statement stmt = conn.createStatement()) {
                ResultSet rs = stmt.executeQuery(sql);
                
                while (rs.next()) {
                    int id = rs.getInt("election_id");
                    String name = rs.getString("election_name");
                    String type = rs.getString("election_type");
                    String startDate = rs.getTimestamp("start_date").toString();
                    String endDate = rs.getTimestamp("end_date").toString();
                    String status = rs.getString("status");
                    
                    model.addRow(new Object[]{id, name, type, startDate, endDate, status});
                }
            }
        } catch (SQLException ex) {
            showError("Error loading elections: " + ex.getMessage());
        }
    }
    
    private void loadResults() {
        DefaultTableModel model = (DefaultTableModel) resultsTable.getModel();
        model.setRowCount(0);
        
        try (Connection conn = DBConnection.getConnection()) {
            String sql = "SELECT e.election_name, con.constituency_name, ca.candidate_name, " +
                        "p.party_name, er.votes_received, er.vote_percentage, er.winning_status " +
                        "FROM election_results er " +
                        "JOIN elections e ON er.election_id = e.election_id " +
                        "JOIN constituencies con ON er.constituency_id = con.constituency_id " +
                        "JOIN candidates ca ON er.candidate_id = ca.candidate_id " +
                        "JOIN parties p ON er.party_id = p.party_id " +
                        "ORDER BY e.election_name, con.constituency_name, er.votes_received DESC";
            try (Statement stmt = conn.createStatement()) {
                ResultSet rs = stmt.executeQuery(sql);
                
                while (rs.next()) {
                    String election = rs.getString("election_name");
                    String constituency = rs.getString("constituency_name");
                    String candidate = rs.getString("candidate_name");
                    String party = rs.getString("party_name");
                    int votes = rs.getInt("votes_received");
                    float percentage = rs.getFloat("vote_percentage");
                    String status = rs.getString("winning_status");
                    
                    model.addRow(new Object[]{
                        election, constituency, candidate, 
                        party, votes, String.format("%.2f%%", percentage), status
                    });
                }
            }
        } catch (SQLException ex) {
            showError("Error loading results: " + ex.getMessage());
        }
    }
    
    private void loadElectionNames(JComboBox<String> comboBox) {
        try (Connection conn = DBConnection.getConnection()) {
            String sql = "SELECT election_name FROM elections ORDER BY start_date DESC";
            try (Statement stmt = conn.createStatement()) {
                ResultSet rs = stmt.executeQuery(sql);
                
                while (rs.next()) {
                    comboBox.addItem(rs.getString("election_name"));
                }
            }
        } catch (SQLException ex) {
            showError("Error loading election names: " + ex.getMessage());
        }
    }
    
    private void startElection() {
        int row = electionsTable.getSelectedRow();
        if (row == -1) {
            showMessage("Please select an election to start");
            return;
        }
        
        int electionId = (int) electionsTable.getValueAt(row, 0);
        String status = (String) electionsTable.getValueAt(row, 5);
        
        if (!"upcoming".equals(status)) {
            showMessage("Only upcoming elections can be started");
            return;
        }
        
        try (Connection conn = DBConnection.getConnection()) {
            String sql = "CALL start_election(?, ?)";
            try (CallableStatement cs = conn.prepareCall(sql)) {
                cs.setInt(1, electionId);
                cs.registerOutParameter(2, Types.BOOLEAN);
                cs.execute();
                
                boolean success = cs.getBoolean(2);
                if (success) {
                    showMessage("Election started successfully");
                    loadElections();
                } else {
                    showError("Failed to start election");
                }
            }
        } catch (SQLException ex) {
            showError("Database error: " + ex.getMessage());
        }
    }
    
    private void endElection() {
        int row = electionsTable.getSelectedRow();
        if (row == -1) {
            showMessage("Please select an election to end");
            return;
        }
        
        int electionId = (int) electionsTable.getValueAt(row, 0);
        String status = (String) electionsTable.getValueAt(row, 5);
        
        if (!"ongoing".equals(status)) {
            showMessage("Only ongoing elections can be ended");
            return;
        }
        
        try (Connection conn = DBConnection.getConnection()) {
            String sql = "CALL end_election(?, ?)";
            try (CallableStatement cs = conn.prepareCall(sql)) {
                cs.setInt(1, electionId);
                cs.registerOutParameter(2, Types.BOOLEAN);
                cs.execute();
                
                boolean success = cs.getBoolean(2);
                if (success) {
                    showMessage("Election ended successfully. Results finalized.");
                    loadElections();
                    loadResults();
                } else {
                    showError("Failed to end election");
                }
            }
        } catch (SQLException ex) {
            showError("Database error: " + ex.getMessage());
        }
    }
    
    private void filterResults(String electionName) {
        if ("All Elections".equals(electionName)) {
            loadResults();
            return;
        }
        
        DefaultTableModel model = (DefaultTableModel) resultsTable.getModel();
        model.setRowCount(0);
        
        try (Connection conn = DBConnection.getConnection()) {
            String sql = "SELECT e.election_name, con.constituency_name, ca.candidate_name, " +
                        "p.party_name, er.votes_received, er.vote_percentage, er.winning_status " +
                        "FROM election_results er " +
                        "JOIN elections e ON er.election_id = e.election_id " +
                        "JOIN constituencies con ON er.constituency_id = con.constituency_id " +
                        "JOIN candidates ca ON er.candidate_id = ca.candidate_id " +
                        "JOIN parties p ON er.party_id = p.party_id " +
                        "WHERE e.election_name = ? " +
                        "ORDER BY con.constituency_name, er.votes_received DESC";
            try (PreparedStatement pst = conn.prepareStatement(sql)) {
                pst.setString(1, electionName);
                ResultSet rs = pst.executeQuery();
                
                while (rs.next()) {
                    String election = rs.getString("election_name");
                    String constituency = rs.getString("constituency_name");
                    String candidate = rs.getString("candidate_name");
                    String party = rs.getString("party_name");
                    int votes = rs.getInt("votes_received");
                    float percentage = rs.getFloat("vote_percentage");
                    String status = rs.getString("winning_status");
                    
                    model.addRow(new Object[]{
                        election, constituency, candidate, 
                        party, votes, String.format("%.2f%%", percentage), status
                    });
                }
            }
        } catch (SQLException ex) {
            showError("Error filtering results: " + ex.getMessage());
        }
    }
    
    private void logout() {
        frame.dispose();
        LoginForm loginForm = new LoginForm();
        loginForm.frame.setVisible(true);
    }
    
    private void showMessage(String message) {
        JOptionPane.showMessageDialog(frame, message);
        statusLabel.setText(message);
    }
    
    private void showError(String message) {
        JOptionPane.showMessageDialog(frame, message, "Error", JOptionPane.ERROR_MESSAGE);
        statusLabel.setText("Error: " + message);
    }
}