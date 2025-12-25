package view;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * HomeScreen - Entry point of the Library Management System
 * @author uSer
 */
public class HomeScreen extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(HomeScreen.class.getName());
    
    private javax.swing.JButton btnLibraryView;
    private javax.swing.JButton btnAddItem;
    private javax.swing.JButton btnSearchSort;
    private javax.swing.JLabel lblTitle;
    private javax.swing.JLabel lblSubtitle;
    private javax.swing.JLabel lblIcon;
    private JPanel mainPanel;

    /**
     * Creates new form HomeScreen
     */
    public HomeScreen() {
        initComponents();
        setTitle("Library Management System - Dashboard");
        setLocationRelativeTo(null);
        setResizable(false); // Set before size
        setSize(700, 550);
        setMinimumSize(new Dimension(700, 550));
        setMaximumSize(new Dimension(700, 550));
        setPreferredSize(new Dimension(700, 550));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        validate(); // Validate layout
    }

    /**
     * Initialize UI components
     */
    private void initComponents() {
        // Main panel with gradient-like background
        mainPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
                Color color1 = new Color(52, 152, 219); // Blue
                Color color2 = new Color(155, 89, 182); // Purple
                int w = getWidth();
                int h = getHeight();
                GradientPaint gp = new GradientPaint(0, 0, color1, w, h, color2);
                g2d.setPaint(gp);
                g2d.fillRect(0, 0, w, h);
            }
        };
        mainPanel.setLayout(new BorderLayout());
        
        // Icon label (using Unicode book emoji or text)
        lblIcon = new javax.swing.JLabel("📚");
        lblIcon.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 80));
        lblIcon.setHorizontalAlignment(SwingConstants.CENTER);
        lblIcon.setForeground(Color.WHITE);
        
        lblTitle = new javax.swing.JLabel("Dashboard");
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 32));
        lblTitle.setForeground(Color.WHITE);
        lblTitle.setHorizontalAlignment(SwingConstants.CENTER);
        
        lblSubtitle = new javax.swing.JLabel("Welcome! Choose an option below:");
        lblSubtitle.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        lblSubtitle.setForeground(new Color(236, 240, 241)); // Light gray
        lblSubtitle.setHorizontalAlignment(SwingConstants.CENTER);
        
        // Create styled buttons
        btnLibraryView = createStyledButton("📖 Library View", new Color(52, 152, 219)); // Blue
        btnAddItem = createStyledButton("➕ Add New Item", new Color(241, 196, 15)); // Yellow
        btnSearchSort = createStyledButton("🔍 Search & Sort", new Color(231, 76, 60)); // Red
        
        // Button panel
        JPanel buttonPanel = new JPanel();
        buttonPanel.setOpaque(false);
        buttonPanel.setLayout(new GridLayout(3, 1, 15, 15));
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(30, 50, 30, 50));
        
        buttonPanel.add(btnLibraryView);
        buttonPanel.add(btnAddItem);
        buttonPanel.add(btnSearchSort);
        
        // Top panel for title
        JPanel topPanel = new JPanel();
        topPanel.setOpaque(false);
        topPanel.setLayout(new BorderLayout());
        topPanel.setBorder(BorderFactory.createEmptyBorder(40, 20, 20, 20));
        topPanel.add(lblIcon, BorderLayout.NORTH);
        topPanel.add(lblTitle, BorderLayout.CENTER);
        topPanel.add(lblSubtitle, BorderLayout.SOUTH);
        
        // Add components to main panel
        mainPanel.add(topPanel, BorderLayout.NORTH);
        mainPanel.add(buttonPanel, BorderLayout.CENTER);
        
        setContentPane(mainPanel);
        
        // Event listeners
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
    }
    
    private JButton createStyledButton(String text, Color bgColor) {
        JButton button = new JButton(text);
        button.setFont(new Font("Segoe UI", Font.BOLD, 16));
        button.setPreferredSize(new Dimension(300, 50));
        button.setBackground(bgColor);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        // Hover effect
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

        java.awt.EventQueue.invokeLater(() -> new HomeScreen().setVisible(true));
    }
}
