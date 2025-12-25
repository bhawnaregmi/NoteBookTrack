package view;

import controller.BookController;
import model.Book;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * AddItemForm - Form for adding new books to the library
 * @author uSer
 */
public class AddItemForm extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(AddItemForm.class.getName());
    
    private javax.swing.JLabel lblTitle;
    private javax.swing.JLabel lblFormTitle;
    private javax.swing.JLabel lblBookTitle;
    private javax.swing.JLabel lblAuthor;
    private javax.swing.JLabel lblYear;
    private javax.swing.JTextField txtBookTitle;
    private javax.swing.JTextField txtAuthor;
    private javax.swing.JTextField txtYear;
    private javax.swing.JButton btnSave;
    private javax.swing.JButton btnCancel;
    private javax.swing.JButton btnHome;
    private JPanel headerPanel;
    private JPanel formPanel;
    private JPanel buttonPanel;
    
    private BookController bookController;

    /**
     * Creates new form AddItemForm
     */
    public AddItemForm() {
        bookController = BookController.getInstance();
        initComponents();
        setTitle("Library Management System - Add New Item");
        setLocationRelativeTo(null);
        setResizable(false); // Set before size to prevent auto-resize
        setSize(600, 500);
        setMinimumSize(new Dimension(600, 500));
        setMaximumSize(new Dimension(600, 500));
        setPreferredSize(new Dimension(600, 500));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        validate(); // Validate layout
    }

    /**
     * Initialize UI components
     */
    private void initComponents() {
        getContentPane().setBackground(new Color(245, 247, 250));
        
        // Header Panel
        headerPanel = new JPanel();
        headerPanel.setBackground(new Color(46, 204, 113));
        headerPanel.setBorder(BorderFactory.createEmptyBorder(25, 25, 25, 25));
        lblTitle = new javax.swing.JLabel("➕ Add New Book");
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 28));
        lblTitle.setForeground(Color.WHITE);
        lblTitle.setHorizontalAlignment(SwingConstants.CENTER);
        headerPanel.add(lblTitle);
        
        // Form Panel - Simplified like Dashboard
        formPanel = new JPanel();
        formPanel.setBackground(Color.WHITE);
        formPanel.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));
        formPanel.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(15, 15, 15, 15);
        gbc.anchor = GridBagConstraints.WEST;
        
        lblFormTitle = new javax.swing.JLabel("Fill in the book details below:");
        lblFormTitle.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        lblFormTitle.setForeground(new Color(100, 100, 100));
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        formPanel.add(lblFormTitle, gbc);
        gbc.gridwidth = 1;
        
        lblBookTitle = new javax.swing.JLabel("📝 Title:*");
        lblBookTitle.setFont(new Font("Segoe UI", Font.BOLD, 14));
        lblAuthor = new javax.swing.JLabel("✍️ Author:");
        lblAuthor.setFont(new Font("Segoe UI", Font.BOLD, 14));
        lblYear = new javax.swing.JLabel("📅 Year:*");
        lblYear.setFont(new Font("Segoe UI", Font.BOLD, 14));
        
        txtBookTitle = createStyledTextField(25);
        txtAuthor = createStyledTextField(25);
        txtYear = createStyledTextField(10);
        
        // Force text visibility - set colors again after creation
        txtBookTitle.setForeground(Color.BLACK);
        txtBookTitle.setBackground(Color.WHITE);
        txtAuthor.setForeground(Color.BLACK);
        txtAuthor.setBackground(Color.WHITE);
        txtYear.setForeground(Color.BLACK);
        txtYear.setBackground(Color.WHITE);
        
        gbc.gridx = 0; gbc.gridy = 1;
        formPanel.add(lblBookTitle, gbc);
        gbc.gridx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        formPanel.add(txtBookTitle, gbc);
        gbc.fill = GridBagConstraints.NONE;
        gbc.weightx = 0.0;
        
        gbc.gridx = 0; gbc.gridy = 2;
        formPanel.add(lblAuthor, gbc);
        gbc.gridx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        formPanel.add(txtAuthor, gbc);
        gbc.fill = GridBagConstraints.NONE;
        gbc.weightx = 0.0;
        
        gbc.gridx = 0; gbc.gridy = 3;
        formPanel.add(lblYear, gbc);
        gbc.gridx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        formPanel.add(txtYear, gbc);
        gbc.fill = GridBagConstraints.NONE;
        gbc.weightx = 0.0;
        
        // Button Panel
        buttonPanel = new JPanel();
        buttonPanel.setBackground(Color.WHITE);
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        buttonPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 15, 10));
        
        btnSave = createStyledButton("💾 Save", new Color(46, 204, 113));
        btnCancel = createStyledButton("❌ Cancel", new Color(149, 165, 166));
        btnHome = createNavButton("🏠 Home", new Color(52, 152, 219));
        
        buttonPanel.add(btnHome);
        buttonPanel.add(btnCancel);
        buttonPanel.add(btnSave);
        
        // Main Layout
        setLayout(new BorderLayout(0, 0));
        add(headerPanel, BorderLayout.NORTH);
        
        JPanel centerPanel = new JPanel(new BorderLayout(0, 0));
        centerPanel.setBackground(new Color(245, 247, 250));
        centerPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        centerPanel.add(formPanel, BorderLayout.CENTER);
        centerPanel.add(buttonPanel, BorderLayout.SOUTH);
        
        add(centerPanel, BorderLayout.CENTER);
        
        // Event listeners
        btnSave.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                saveBook();
            }
        });
        
        btnCancel.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                goHome();
            }
        });
        
        btnHome.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                goHome();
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
            BorderFactory.createEmptyBorder(8, 12, 8, 12)));
        return field;
    }
    
    private JButton createStyledButton(String text, Color bgColor) {
        JButton button = new JButton(text);
        button.setFont(new Font("Segoe UI", Font.BOLD, 14));
        button.setPreferredSize(new Dimension(130, 40));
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
    
    private void saveBook() {
        try {
            // Validation
            String title = txtBookTitle.getText().trim();
            String author = txtAuthor.getText().trim();
            String yearStr = txtYear.getText().trim();
            
            // Validate title not empty
            if (title.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Title cannot be empty!", "Validation Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            // Validate year
            int year;
            try {
                year = Integer.parseInt(yearStr);
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this, "Year must be a valid number!", "Validation Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            // Validate year range (allow up to current year + 10 for future books)
            int currentYear = java.util.Calendar.getInstance().get(java.util.Calendar.YEAR);
            if (year < 1000 || year > currentYear + 10) {
                JOptionPane.showMessageDialog(this, "Year must be between 1000 and " + (currentYear + 10) + "!", "Validation Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            // Create book
            Book book = new Book(0, title, author, year);
            
            // Add to controller
            if (bookController.addBook(book)) {
                JOptionPane.showMessageDialog(this, "Book added successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                // Clear fields for next entry
                txtBookTitle.setText("");
                txtAuthor.setText("");
                txtYear.setText("");
                // Optionally go to Library View to see the new book
                int option = JOptionPane.showConfirmDialog(this, 
                    "Book added! Would you like to view it in Library View?", 
                    "Success", 
                    JOptionPane.YES_NO_OPTION);
                if (option == JOptionPane.YES_OPTION) {
                    LibraryView libraryView = new LibraryView();
                    libraryView.setVisible(true);
                    this.dispose();
                }
            } else {
                JOptionPane.showMessageDialog(this, "A book with this title already exists!", "Duplicate Error", JOptionPane.ERROR_MESSAGE);
            }
            
        } catch (Exception e) {
            logger.log(java.util.logging.Level.SEVERE, "Error adding book", e);
            JOptionPane.showMessageDialog(this, "Error adding book: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void goHome() {
        HomeScreen home = new HomeScreen();
        home.setVisible(true);
        this.dispose();
    }
}
