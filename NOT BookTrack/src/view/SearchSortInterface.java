package view;

import controller.BookController;
import model.Book;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.DefaultTableCellRenderer;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/**
 * SearchSortInterface - Interface for searching and sorting books
 * @author uSer
 */
public class SearchSortInterface extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(SearchSortInterface.class.getName());
    
    private javax.swing.JLabel lblTitle;
    private javax.swing.JLabel lblSearch;
    private javax.swing.JLabel lblSortBy;
    private javax.swing.JTextField txtSearch;
    private javax.swing.JComboBox<String> comboSortBy;
    private javax.swing.JButton btnSearch;
    private javax.swing.JButton btnClear;
    private javax.swing.JButton btnHome;
    private javax.swing.JTable tableResults;
    private javax.swing.JScrollPane scrollPane;
    private JPanel headerPanel;
    private JPanel searchPanel;
    private JPanel navPanel;
    
    private BookController bookController;
    private DefaultTableModel tableModel;

    /**
     * Creates new form SearchSortInterface
     */
    public SearchSortInterface() {
        bookController = BookController.getInstance();
        initComponents();
        setTitle("Library Management System - Search & Sort");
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
        headerPanel.setBackground(new Color(155, 89, 182));
        headerPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        lblTitle = new javax.swing.JLabel("🔍 Search & Sort Books");
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 28));
        lblTitle.setForeground(Color.WHITE);
        lblTitle.setHorizontalAlignment(SwingConstants.CENTER);
        headerPanel.add(lblTitle);
        
        // Search Panel
        searchPanel = new JPanel();
        searchPanel.setBackground(Color.WHITE);
        searchPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createTitledBorder(BorderFactory.createLineBorder(new Color(200, 200, 200), 1), 
                "Search & Filter Options", 0, 0, new Font("Segoe UI", Font.BOLD, 16), new Color(155, 89, 182)),
            BorderFactory.createEmptyBorder(20, 20, 20, 20)));
        searchPanel.setLayout(new FlowLayout(FlowLayout.LEFT, 15, 15));
        
        lblSearch = new javax.swing.JLabel("🔎 Search:");
        lblSearch.setFont(new Font("Segoe UI", Font.BOLD, 14));
        
        txtSearch = createStyledTextField(25);
        txtSearch.setToolTipText("Search by title, author, or year");
        
        lblSortBy = new javax.swing.JLabel("📊 Sort By:");
        lblSortBy.setFont(new Font("Segoe UI", Font.BOLD, 14));
        
        String[] sortOptions = {"None", "Title (A-Z)", "Title (Z-A)", "Author (A-Z)", "Author (Z-A)", "Year (Ascending)", "Year (Descending)"};
        comboSortBy = new javax.swing.JComboBox<>(sortOptions);
        comboSortBy.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        comboSortBy.setPreferredSize(new Dimension(180, 35));
        comboSortBy.setSelectedIndex(0);
        
        btnSearch = createStyledButton("🔍 Search", new Color(52, 152, 219));
        btnClear = createStyledButton("🔄 Clear", new Color(149, 165, 166));
        
        searchPanel.add(lblSearch);
        searchPanel.add(txtSearch);
        searchPanel.add(lblSortBy);
        searchPanel.add(comboSortBy);
        searchPanel.add(btnSearch);
        searchPanel.add(btnClear);
        
        // Table with styling
        tableResults = new javax.swing.JTable();
        tableResults.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        tableResults.setRowHeight(30);
        tableResults.setSelectionBackground(new Color(155, 89, 182));
        tableResults.setSelectionForeground(Color.WHITE);
        tableResults.setGridColor(new Color(200, 200, 200));
        scrollPane = new javax.swing.JScrollPane(tableResults);
        scrollPane.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200), 1), 
            "Search Results", 0, 0, new Font("Segoe UI", Font.BOLD, 16), new Color(155, 89, 182)));
        scrollPane.setBackground(Color.WHITE);
        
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
        centerPanel.add(searchPanel, BorderLayout.NORTH);
        centerPanel.add(scrollPane, BorderLayout.CENTER);
        
        add(centerPanel, BorderLayout.CENTER);
        add(navPanel, BorderLayout.SOUTH);
        
        // Event listeners
        btnSearch.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                performSearch();
            }
        });
        
        btnClear.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                clearSearch();
            }
        });
        
        btnHome.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                goHome();
            }
        });
        
        comboSortBy.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                performSort();
            }
        });
        
        // Setup table first, then load books
        setupTable();
        loadAllBooks();
    }
    
    private JTextField createStyledTextField(int columns) {
        JTextField field = new JTextField(columns);
        field.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        field.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200), 1),
            BorderFactory.createEmptyBorder(8, 12, 8, 12)));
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
    
    private void setupTable() {
        String[] columnNames = {"ID", "Title", "Author", "Year"};
        tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tableResults.setModel(tableModel);
        
        // Center align ID and Year columns
        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(JLabel.CENTER);
        tableResults.getColumnModel().getColumn(0).setCellRenderer(centerRenderer);
        tableResults.getColumnModel().getColumn(3).setCellRenderer(centerRenderer);
    }
    
    private void loadAllBooks() {
        displayBooks(bookController.getAllBooks());
    }
    
    private void performSearch() {
        String searchTerm = txtSearch.getText().trim().toLowerCase();
        List<Book> allBooks = bookController.getAllBooks();
        List<Book> filteredBooks = new ArrayList<>();
        
        if (searchTerm.isEmpty()) {
            filteredBooks = allBooks;
        } else {
            for (Book book : allBooks) {
                if (book.getTitle().toLowerCase().contains(searchTerm) ||
                    book.getAuthor().toLowerCase().contains(searchTerm) ||
                    String.valueOf(book.getYear()).contains(searchTerm)) {
                    filteredBooks.add(book);
                }
            }
        }
        
        displayBooks(filteredBooks);
        performSort(); // Apply sort after search
    }
    
    private void performSort() {
        List<Book> books = getBooksFromTable();
        int sortIndex = comboSortBy.getSelectedIndex();
        
        switch (sortIndex) {
            case 1: // Title A-Z
                Collections.sort(books, Comparator.comparing(Book::getTitle, String.CASE_INSENSITIVE_ORDER));
                break;
            case 2: // Title Z-A
                Collections.sort(books, Comparator.comparing(Book::getTitle, String.CASE_INSENSITIVE_ORDER).reversed());
                break;
            case 3: // Author A-Z
                Collections.sort(books, Comparator.comparing(Book::getAuthor, String.CASE_INSENSITIVE_ORDER));
                break;
            case 4: // Author Z-A
                Collections.sort(books, Comparator.comparing(Book::getAuthor, String.CASE_INSENSITIVE_ORDER).reversed());
                break;
            case 5: // Year Ascending
                Collections.sort(books, Comparator.comparingInt(Book::getYear));
                break;
            case 6: // Year Descending
                Collections.sort(books, Comparator.comparingInt(Book::getYear).reversed());
                break;
            default: // None
                break;
        }
        
        displayBooks(books);
    }
    
    private List<Book> getBooksFromTable() {
        List<Book> books = new ArrayList<>();
        for (int i = 0; i < tableModel.getRowCount(); i++) {
            int id = (Integer) tableModel.getValueAt(i, 0);
            String title = (String) tableModel.getValueAt(i, 1);
            String author = (String) tableModel.getValueAt(i, 2);
            int year = (Integer) tableModel.getValueAt(i, 3);
            books.add(new Book(id, title, author, year));
        }
        return books;
    }
    
    private void displayBooks(List<Book> books) {
        tableModel.setRowCount(0);
        for (Book book : books) {
            Object[] row = {
                book.getId(),
                book.getTitle(),
                book.getAuthor(),
                book.getYear()
            };
            tableModel.addRow(row);
        }
    }
    
    private void clearSearch() {
        txtSearch.setText("");
        comboSortBy.setSelectedIndex(0);
        loadAllBooks();
    }
    
    private void goHome() {
        HomeScreen home = new HomeScreen();
        home.setVisible(true);
        this.dispose();
    }
}
