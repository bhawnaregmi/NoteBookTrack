package view;

import controller.BookController;
import model.Book;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * DashboardFrame - Main UI for Library Management System
 * @author uSer
 */
public class DashboardFrame extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(DashboardFrame.class.getName());
    
    // UI Components
    private javax.swing.JButton btnAdd;
    private javax.swing.JButton btnUpdate;
    private javax.swing.JButton btnDelete;
    private javax.swing.JButton btnRefresh;
    private javax.swing.JTextField txtTitle;
    private javax.swing.JTextField txtAuthor;
    private javax.swing.JTextField txtYear;
    private javax.swing.JTable tableBooks;
    private javax.swing.JLabel lblTitle;
    private javax.swing.JLabel lblAuthor;
    private javax.swing.JLabel lblYear;
    private javax.swing.JLabel lblDashboardTitle;
    private javax.swing.JScrollPane scrollPane;
    private JPanel headerPanel;
    private JPanel inputPanel;
    private JPanel buttonPanel;
    private JPanel navPanel;
    
    // Controller
    private BookController bookController;
    private DefaultTableModel tableModel;
    private int selectedBookId = -1;

    private javax.swing.JButton btnHome;
    private javax.swing.JButton btnLibraryView;
    private javax.swing.JButton btnAddItem;
    private javax.swing.JButton btnSearchSort;

    /**
     * Creates new form DashboardFrame
     */
    public DashboardFrame() {
        bookController = BookController.getInstance();
        initComponents();
        setupTable();
        setTitle("Library Management System - Dashboard");
        setLocationRelativeTo(null);
        setSize(1000, 700);
        setMinimumSize(new Dimension(800, 600)); // Allow resizing but set minimum
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        // Dashboard is resizable by default (can go full screen)
    }

    /**
     * Initialize UI components
     */
    private void initComponents() {
        getContentPane().setBackground(new Color(245, 247, 250));
        
        // Header Panel
        headerPanel = new JPanel();
        headerPanel.setBackground(new Color(52, 152, 219));
        headerPanel.setLayout(new BorderLayout());
        headerPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        lblDashboardTitle = new javax.swing.JLabel("📊 Dashboard - Quick Overview");
        lblDashboardTitle.setFont(new Font("Segoe UI", Font.BOLD, 24));
        lblDashboardTitle.setForeground(Color.WHITE);
        lblDashboardTitle.setHorizontalAlignment(SwingConstants.CENTER);
        
        JLabel lblDescription = new JLabel("<html><center>Library Management System - Manage your book collection efficiently<br/>Add, update, delete, and search books with ease</center></html>");
        lblDescription.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        lblDescription.setForeground(new Color(236, 240, 241));
        lblDescription.setHorizontalAlignment(SwingConstants.CENTER);
        
        headerPanel.add(lblDashboardTitle, BorderLayout.CENTER);
        headerPanel.add(lblDescription, BorderLayout.SOUTH);
        
        // Input Panel
        inputPanel = new JPanel();
        inputPanel.setBackground(Color.WHITE);
        inputPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createTitledBorder(BorderFactory.createLineBorder(new Color(200, 200, 200), 1), 
                "Book Information", 0, 0, new Font("Segoe UI", Font.BOLD, 14), new Color(52, 152, 219)),
            BorderFactory.createEmptyBorder(15, 15, 15, 15)));
        inputPanel.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.anchor = GridBagConstraints.WEST;
        
        // Labels with icons
        lblTitle = new javax.swing.JLabel("📝 Title:");
        lblTitle.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        lblAuthor = new javax.swing.JLabel("✍️ Author:");
        lblAuthor.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        lblYear = new javax.swing.JLabel("📅 Year:");
        lblYear.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        
        // Text fields with styling
        txtTitle = createStyledTextField(25);
        txtAuthor = createStyledTextField(25);
        txtYear = createStyledTextField(10);
        
        // Add components to input panel
        gbc.gridx = 0; gbc.gridy = 0;
        inputPanel.add(lblTitle, gbc);
        gbc.gridx = 1;
        inputPanel.add(txtTitle, gbc);
        
        gbc.gridx = 0; gbc.gridy = 1;
        inputPanel.add(lblAuthor, gbc);
        gbc.gridx = 1;
        inputPanel.add(txtAuthor, gbc);
        
        gbc.gridx = 0; gbc.gridy = 2;
        inputPanel.add(lblYear, gbc);
        gbc.gridx = 1;
        inputPanel.add(txtYear, gbc);
        
        // Button Panel
        buttonPanel = new JPanel();
        buttonPanel.setBackground(Color.WHITE);
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        buttonPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 10, 10));
        
        btnAdd = createStyledButton("➕ Add", new Color(46, 204, 113));
        btnUpdate = createStyledButton("✏️ Update", new Color(52, 152, 219));
        btnDelete = createStyledButton("🗑️ Delete", new Color(231, 76, 60));
        btnRefresh = createStyledButton("🔄 Refresh", new Color(155, 89, 182));
        
        buttonPanel.add(btnAdd);
        buttonPanel.add(btnUpdate);
        buttonPanel.add(btnDelete);
        buttonPanel.add(btnRefresh);
        
        // Table with styling
        tableBooks = new javax.swing.JTable();
        tableBooks.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        tableBooks.setRowHeight(25);
        tableBooks.setSelectionBackground(new Color(52, 152, 219));
        tableBooks.setSelectionForeground(Color.WHITE);
        tableBooks.setGridColor(new Color(200, 200, 200));
        scrollPane = new javax.swing.JScrollPane(tableBooks);
        scrollPane.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200), 1), 
            "Book Collection", 0, 0, new Font("Segoe UI", Font.BOLD, 14), new Color(52, 152, 219)));
        scrollPane.setBackground(Color.WHITE);
        
        // Navigation Panel
        navPanel = new JPanel();
        navPanel.setBackground(new Color(236, 240, 241));
        navPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        navPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 10, 5));
        
        btnHome = createNavButton("🏠 Home", new Color(52, 152, 219));
        btnLibraryView = createNavButton("📖 Library View", new Color(52, 152, 219));
        btnAddItem = createNavButton("➕ Add Item", new Color(46, 204, 113));
        btnSearchSort = createNavButton("🔍 Search & Sort", new Color(155, 89, 182));
        
        navPanel.add(btnHome);
        navPanel.add(btnLibraryView);
        navPanel.add(btnAddItem);
        navPanel.add(btnSearchSort);
        
        // Main Layout
        setLayout(new BorderLayout(10, 10));
        add(headerPanel, BorderLayout.NORTH);
        
        JPanel centerPanel = new JPanel(new BorderLayout(10, 10));
        centerPanel.setBackground(new Color(245, 247, 250));
        centerPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        centerPanel.add(inputPanel, BorderLayout.NORTH);
        centerPanel.add(buttonPanel, BorderLayout.CENTER);
        centerPanel.add(scrollPane, BorderLayout.SOUTH);
        
        add(centerPanel, BorderLayout.CENTER);
        add(navPanel, BorderLayout.SOUTH);
        
        // Event listeners
        btnAdd.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                addBook();
            }
        });
        
        btnUpdate.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                updateBook();
            }
        });
        
        btnDelete.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                deleteBook();
            }
        });
        
        btnRefresh.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                refreshTable();
            }
        });
        
        btnHome.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                goHome();
            }
        });
        
        btnLibraryView.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                openLibraryView();
            }
        });
        
        btnAddItem.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                openAddItemForm();
            }
        });
        
        btnSearchSort.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                openSearchSort();
            }
        });
        
        // Table selection listener
        tableBooks.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                int selectedRow = tableBooks.getSelectedRow();
                if (selectedRow >= 0) {
                    selectedBookId = (Integer) tableModel.getValueAt(selectedRow, 0);
                    txtTitle.setText((String) tableModel.getValueAt(selectedRow, 1));
                    txtAuthor.setText((String) tableModel.getValueAt(selectedRow, 2));
                    txtYear.setText(String.valueOf(tableModel.getValueAt(selectedRow, 3)));
                }
            }
        });
    }
    
    private JTextField createStyledTextField(int columns) {
        JTextField field = new JTextField(columns);
        field.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        field.setForeground(new Color(0, 0, 0)); // Explicit black
        field.setBackground(new Color(255, 255, 255)); // Explicit white
        field.setCaretColor(new Color(0, 0, 0)); // Black caret
        field.setOpaque(true); // Ensure opaque
        field.setEditable(true); // Ensure editable
        field.setEnabled(true); // Ensure enabled
        field.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200), 1),
            BorderFactory.createEmptyBorder(5, 10, 5, 10)));
        return field;
    }
    
    private JButton createStyledButton(String text, Color bgColor) {
        JButton button = new JButton(text);
        button.setFont(new Font("Segoe UI", Font.BOLD, 13));
        button.setPreferredSize(new Dimension(120, 35));
        button.setBackground(bgColor);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        button.addMouseListener(new java.awt.event.MouseAdapter() {
            Color originalColor = bgColor;
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                button.setBackground(originalColor.darker());
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                button.setBackground(originalColor);
            }
        });
        
        return button;
    }
    
    private JButton createNavButton(String text, Color bgColor) {
        JButton button = new JButton(text);
        button.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        button.setPreferredSize(new Dimension(140, 30));
        button.setBackground(bgColor);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        button.addMouseListener(new java.awt.event.MouseAdapter() {
            Color originalColor = bgColor;
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                button.setBackground(originalColor.darker());
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                button.setBackground(originalColor);
            }
        });
        
        return button;
    }
    
    /**
     * Setup table with columns
     */
    private void setupTable() {
        String[] columnNames = {"ID", "Title", "Author", "Year"};
        tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tableBooks.setModel(tableModel);
        refreshTable();
    }
    
    /**
     * Add a new book
     */
    private void addBook() {
        try {
            // Validation
            String title = txtTitle.getText().trim();
            String author = txtAuthor.getText().trim();
            String yearStr = txtYear.getText().trim();
            
            // Validate title not empty
            if (title.isEmpty()) {
                showError("Title cannot be empty!", "Validation Error");
                return;
            }
            
            // Validate year
            int year;
            try {
                year = Integer.parseInt(yearStr);
            } catch (NumberFormatException e) {
                showError("Year must be a valid number!", "Validation Error");
                return;
            }
            
            // Validate year range
            if (year < 1000 || year > 2025) {
                showError("Year must be between 1000 and 2025!", "Validation Error");
                return;
            }
            
            // Create book
            Book book = new Book(0, title, author, year);
            
            // Add to controller
            if (bookController.addBook(book)) {
                showSuccess("Book added successfully!", "Success");
                clearFields();
                refreshTable();
            } else {
                showError("A book with this title already exists!", "Duplicate Error");
            }
            
        } catch (Exception e) {
            logger.log(java.util.logging.Level.SEVERE, "Error adding book", e);
            showError("Error adding book: " + e.getMessage(), "Error");
        }
    }
    
    /**
     * Update selected book
     */
    private void updateBook() {
        try {
            if (selectedBookId == -1) {
                showWarning("Please select a book to update!", "No Selection");
                return;
            }
            
            // Validation
            String title = txtTitle.getText().trim();
            String author = txtAuthor.getText().trim();
            String yearStr = txtYear.getText().trim();
            
            // Validate title not empty
            if (title.isEmpty()) {
                showError("Title cannot be empty!", "Validation Error");
                return;
            }
            
            // Validate year
            int year;
            try {
                year = Integer.parseInt(yearStr);
            } catch (NumberFormatException e) {
                showError("Year must be a valid number!", "Validation Error");
                return;
            }
            
            // Validate year range
            if (year < 1000 || year > 2025) {
                showError("Year must be between 1000 and 2025!", "Validation Error");
                return;
            }
            
            // Create updated book
            Book book = new Book(selectedBookId, title, author, year);
            
            // Update in controller
            if (bookController.updateBook(book)) {
                showSuccess("Book updated successfully!", "Success");
                clearFields();
                refreshTable();
            } else {
                showError("Update failed! Book not found or duplicate title exists.", "Update Error");
            }
            
        } catch (Exception e) {
            logger.log(java.util.logging.Level.SEVERE, "Error updating book", e);
            showError("Error updating book: " + e.getMessage(), "Error");
        }
    }
    
    /**
     * Delete selected book
     */
    private void deleteBook() {
        try {
            if (selectedBookId == -1) {
                showWarning("Please select a book to delete!", "No Selection");
                return;
            }
            
            int confirm = JOptionPane.showConfirmDialog(this, 
                "Are you sure you want to delete this book?", 
                "Confirm Delete", 
                JOptionPane.YES_NO_OPTION);
            
            if (confirm == JOptionPane.YES_OPTION) {
                if (bookController.deleteBook(selectedBookId)) {
                    showSuccess("Book deleted successfully!", "Success");
                    clearFields();
                    refreshTable();
                } else {
                    showError("Delete failed! Book not found.", "Delete Error");
                }
            }
            
        } catch (Exception e) {
            logger.log(java.util.logging.Level.SEVERE, "Error deleting book", e);
            showError("Error deleting book: " + e.getMessage(), "Error");
        }
    }
    
    /**
     * Refresh table with all books
     */
    private void refreshTable() {
        tableModel.setRowCount(0);
        for (Book book : bookController.getAllBooks()) {
            Object[] row = {
                book.getId(),
                book.getTitle(),
                book.getAuthor(),
                book.getYear()
            };
            tableModel.addRow(row);
        }
        selectedBookId = -1;
    }
    
    /**
     * Clear input fields
     */
    private void clearFields() {
        txtTitle.setText("");
        txtAuthor.setText("");
        txtYear.setText("");
        selectedBookId = -1;
        tableBooks.clearSelection();
    }
    
    private void showError(String message, String title) {
        JOptionPane.showMessageDialog(this, message, title, JOptionPane.ERROR_MESSAGE);
    }
    
    private void showSuccess(String message, String title) {
        JOptionPane.showMessageDialog(this, message, title, JOptionPane.INFORMATION_MESSAGE);
    }
    
    private void showWarning(String message, String title) {
        JOptionPane.showMessageDialog(this, message, title, JOptionPane.WARNING_MESSAGE);
    }
    
    private void goHome() {
        HomeScreen home = new HomeScreen();
        home.setVisible(true);
        this.dispose();
    }
    
    private void openLibraryView() {
        LibraryView libraryView = new LibraryView();
        libraryView.setVisible(true);
        this.dispose();
    }
    
    private void openAddItemForm() {
        AddItemForm addForm = new AddItemForm();
        addForm.setVisible(true);
        this.dispose();
    }
    
    private void openSearchSort() {
        SearchSortInterface searchSort = new SearchSortInterface();
        searchSort.setVisible(true);
        this.dispose();
    }

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }

        java.awt.EventQueue.invokeLater(() -> new DashboardFrame().setVisible(true));
    }
}
