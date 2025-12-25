package view;

import controller.BookController;
import model.Book;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.DefaultTableCellRenderer;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * LibraryView - List/Table view of all books in the library
 * @author uSer
 */
public class LibraryView extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(LibraryView.class.getName());
    
    private javax.swing.JTable tableBooks;
    private javax.swing.JScrollPane scrollPane;
    private javax.swing.JButton btnHome;
    private javax.swing.JButton btnAdd;
    private javax.swing.JButton btnEdit;
    private javax.swing.JButton btnDelete;
    private javax.swing.JButton btnRefresh;
    private javax.swing.JLabel lblTitle;
    private JPanel headerPanel;
    private JPanel buttonPanel;
    private JPanel navPanel;
    
    private BookController bookController;
    private DefaultTableModel tableModel;
    private int selectedBookId = -1;

    /**
     * Creates new form LibraryView
     */
    public LibraryView() {
        bookController = BookController.getInstance();
        initComponents();
        setupTable();
        setTitle("Library Management System - Library View");
        setLocationRelativeTo(null);
        setSize(1000, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    /**
     * Initialize UI components
     */
    private void initComponents() {
        getContentPane().setBackground(new Color(245, 247, 250));
        
        // Header Panel
        headerPanel = new JPanel();
        headerPanel.setBackground(new Color(52, 152, 219));
        headerPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        lblTitle = new javax.swing.JLabel("📖 Library Collection");
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 28));
        lblTitle.setForeground(Color.WHITE);
        lblTitle.setHorizontalAlignment(SwingConstants.CENTER);
        headerPanel.add(lblTitle);
        
        // Table with styling
        tableBooks = new javax.swing.JTable();
        tableBooks.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        tableBooks.setRowHeight(30);
        tableBooks.setSelectionBackground(new Color(52, 152, 219));
        tableBooks.setSelectionForeground(Color.WHITE);
        tableBooks.setGridColor(new Color(200, 200, 200));
        tableBooks.setShowGrid(true);
        scrollPane = new javax.swing.JScrollPane(tableBooks);
        scrollPane.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200), 1), 
            "All Books", 0, 0, new Font("Segoe UI", Font.BOLD, 16), new Color(52, 152, 219)));
        scrollPane.setBackground(Color.WHITE);
        
        // Button Panel
        buttonPanel = new JPanel();
        buttonPanel.setBackground(Color.WHITE);
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        buttonPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 15, 10));
        
        btnAdd = createStyledButton("➕ Add New", new Color(46, 204, 113));
        btnEdit = createStyledButton("✏️ Edit Selected", new Color(52, 152, 219));
        btnDelete = createStyledButton("🗑️ Delete Selected", new Color(231, 76, 60));
        btnRefresh = createStyledButton("🔄 Refresh", new Color(155, 89, 182));
        
        buttonPanel.add(btnAdd);
        buttonPanel.add(btnEdit);
        buttonPanel.add(btnDelete);
        buttonPanel.add(btnRefresh);
        
        // Navigation Panel
        navPanel = new JPanel();
        navPanel.setBackground(new Color(236, 240, 241));
        navPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        navPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 10, 5));
        
        btnHome = createNavButton("🏠 Home", new Color(52, 152, 219));
        navPanel.add(btnHome);
        
        // Main Layout
        setLayout(new BorderLayout(10, 10));
        add(headerPanel, BorderLayout.NORTH);
        
        JPanel centerPanel = new JPanel(new BorderLayout(10, 10));
        centerPanel.setBackground(new Color(245, 247, 250));
        centerPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        centerPanel.add(scrollPane, BorderLayout.CENTER);
        centerPanel.add(buttonPanel, BorderLayout.SOUTH);
        
        add(centerPanel, BorderLayout.CENTER);
        add(navPanel, BorderLayout.SOUTH);
        
        // Event listeners
        btnHome.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                goHome();
            }
        });
        
        btnAdd.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                openAddForm();
            }
        });
        
        btnEdit.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                editSelected();
            }
        });
        
        btnDelete.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                deleteSelected();
            }
        });
        
        btnRefresh.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                refreshTable();
            }
        });
        
        // Table selection listener
        tableBooks.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                int selectedRow = tableBooks.getSelectedRow();
                if (selectedRow >= 0) {
                    selectedBookId = (Integer) tableModel.getValueAt(selectedRow, 0);
                } else {
                    selectedBookId = -1;
                }
            }
        });
    }
    
    private JButton createStyledButton(String text, Color bgColor) {
        JButton button = new JButton(text);
        button.setFont(new Font("Segoe UI", Font.BOLD, 14));
        button.setPreferredSize(new Dimension(160, 40));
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
    
    private void setupTable() {
        String[] columnNames = {"ID", "Title", "Author", "Year"};
        tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tableBooks.setModel(tableModel);
        tableBooks.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        
        // Center align ID and Year columns
        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(JLabel.CENTER);
        tableBooks.getColumnModel().getColumn(0).setCellRenderer(centerRenderer);
        tableBooks.getColumnModel().getColumn(3).setCellRenderer(centerRenderer);
        
        refreshTable();
    }
    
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
    
    private void goHome() {
        HomeScreen home = new HomeScreen();
        home.setVisible(true);
        this.dispose();
    }
    
    private void openAddForm() {
        AddItemForm addForm = new AddItemForm();
        addForm.setVisible(true);
        this.dispose();
    }
    
    private void editSelected() {
        if (selectedBookId == -1) {
            JOptionPane.showMessageDialog(this, "Please select a book to edit!", "No Selection", JOptionPane.WARNING_MESSAGE);
            return;
        }
        Book book = bookController.getBookById(selectedBookId);
        if (book != null) {
            EditItemForm editForm = new EditItemForm(book);
            editForm.setVisible(true);
            this.dispose();
        }
    }
    
    private void deleteSelected() {
        if (selectedBookId == -1) {
            JOptionPane.showMessageDialog(this, "Please select a book to delete!", "No Selection", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        int confirm = JOptionPane.showConfirmDialog(this, 
            "Are you sure you want to delete this book?", 
            "Confirm Delete", 
            JOptionPane.YES_NO_OPTION);
        
        if (confirm == JOptionPane.YES_OPTION) {
            if (bookController.deleteBook(selectedBookId)) {
                JOptionPane.showMessageDialog(this, "Book deleted successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                refreshTable();
            } else {
                JOptionPane.showMessageDialog(this, "Delete failed! Book not found.", "Delete Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}
