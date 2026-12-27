package admin;

import com.formdev.flatlaf.ui.FlatLineBorder;
import shared.StorageException;
import shared.StorageFactory;
import shared.Theme;
import shared.VehicleIcon;

import javax.swing.*;
import java.awt.*;
import java.awt.geom.RoundRectangle2D;

public class LoginGUI extends JFrame {
    private static final long serialVersionUID = 1L;
    private final transient RentalManager manager;
    private final JTextField usernameField = new JTextField();
    private final JPasswordField passwordField = new JPasswordField();
    private final JLabel errorLabel = Theme.label(" ", 12f, false, Theme.RED);

    public LoginGUI() {
        this(null);
    }

    public LoginGUI(RentalManager manager) {
        this.manager = manager;
        setTitle("GD Vehicle Rentals - Admin Sign In");
        setSize(760, 460);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel root = new JPanel(new GridLayout(1, 2));
        root.add(buildBrandPanel());
        root.add(buildFormPanel());
        setContentPane(root);

        SwingUtilities.invokeLater(() -> usernameField.requestFocusInWindow());
    }

    private JPanel buildBrandPanel() {
        JPanel brandPanel = new JPanel(new BorderLayout()) {
            private static final long serialVersionUID = 1L;

            @Override
            protected void paintComponent(Graphics graphics) {
                super.paintComponent(graphics);
                Graphics2D g = (Graphics2D) graphics.create();
                g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                GradientPaint gradient = new GradientPaint(
                        0, 0, Theme.NAVY,
                        getWidth(), getHeight(), new Color(21, 29, 43));
                g.setPaint(gradient);
                g.fillRect(0, 0, getWidth(), getHeight());

                g.setColor(new Color(255, 255, 255, 16));
                g.fillOval(-50, -40, 210, 210);
                g.fillOval(getWidth() - 120, getHeight() - 130, 220, 220);
                g.dispose();
            }
        };
        brandPanel.setBorder(BorderFactory.createEmptyBorder(36, 32, 30, 32));

        JLabel badge = Theme.label("ADMIN PORTAL", 11f, true, new Color(165, 198, 238));
        JLabel title = Theme.label("GD Vehicle Rentals", 24f, true, Color.WHITE);
        JLabel subtitle = new JLabel(
                "<html><div style='width:240px;'>Manage vehicles, customer requests, active rentals, and billing in one place.</div></html>");
        subtitle.setFont(subtitle.getFont().deriveFont(13f));
        subtitle.setForeground(new Color(190, 200, 214));

        JPanel header = new JPanel();
        header.setOpaque(false);
        header.setLayout(new BoxLayout(header, BoxLayout.Y_AXIS));
        badge.setAlignmentX(Component.LEFT_ALIGNMENT);
        title.setAlignmentX(Component.LEFT_ALIGNMENT);
        subtitle.setAlignmentX(Component.LEFT_ALIGNMENT);
        header.add(badge);
        header.add(Box.createVerticalStrut(8));
        header.add(title);
        header.add(Box.createVerticalStrut(10));
        header.add(subtitle);

        JPanel iconCard = new JPanel(new GridBagLayout()) {
            private static final long serialVersionUID = 1L;

            @Override
            protected void paintComponent(Graphics graphics) {
                Graphics2D g = (Graphics2D) graphics.create();
                g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g.setColor(new Color(255, 255, 255, 240));
                g.fill(new RoundRectangle2D.Double(0, 0, getWidth(), getHeight(), 16, 16));
                g.dispose();
            }
        };
        iconCard.setOpaque(false);
        iconCard.setPreferredSize(new Dimension(250, 125));
        iconCard.add(new JLabel(new VehicleIcon("Car", 176)));

        JPanel centerWrap = new JPanel(new GridBagLayout());
        centerWrap.setOpaque(false);
        centerWrap.add(iconCard);

        JLabel footer = Theme.label("Fleet & Rental Management System", 11.5f, false, new Color(148, 161, 180));

        brandPanel.add(header, BorderLayout.NORTH);
        brandPanel.add(centerWrap, BorderLayout.CENTER);
        brandPanel.add(footer, BorderLayout.SOUTH);
        return brandPanel;
    }

    private JPanel buildFormPanel() {
        JPanel container = new JPanel(new BorderLayout());
        container.setBackground(Color.WHITE);
        container.setBorder(BorderFactory.createEmptyBorder(38, 40, 28, 40));

        JLabel heading = Theme.label("Sign in", 24f, true, Theme.TEXT);
        JLabel prompt = Theme.label("Enter your admin credentials to continue.", 13f, false, Theme.MUTED);

        JPanel headingBox = new JPanel();
        headingBox.setOpaque(false);
        headingBox.setLayout(new BoxLayout(headingBox, BoxLayout.Y_AXIS));
        heading.setAlignmentX(Component.LEFT_ALIGNMENT);
        prompt.setAlignmentX(Component.LEFT_ALIGNMENT);
        headingBox.add(heading);
        headingBox.add(Box.createVerticalStrut(4));
        headingBox.add(prompt);

        styleField(usernameField, "Enter username");
        styleField(passwordField, "Enter password");
        passwordField.putClientProperty("FlatLaf.style", "showRevealButton: true");

        JPanel fields = new JPanel();
        fields.setOpaque(false);
        fields.setLayout(new BoxLayout(fields, BoxLayout.Y_AXIS));
        fields.add(fieldGroup("Username", usernameField));
        fields.add(Box.createVerticalStrut(14));
        fields.add(fieldGroup("Password", passwordField));
        fields.add(Box.createVerticalStrut(8));

        errorLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        fields.add(errorLabel);

        JButton loginBtn = Theme.primaryButton("Sign In");
        loginBtn.setFont(loginBtn.getFont().deriveFont(Font.BOLD, 14f));
        loginBtn.setPreferredSize(new Dimension(0, 40));
        loginBtn.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
        getRootPane().setDefaultButton(loginBtn);

        JButton clearBtn = new JButton("Clear");
        clearBtn.setPreferredSize(new Dimension(88, 40));
        clearBtn.setForeground(Theme.MUTED);
        clearBtn.putClientProperty("FlatLaf.style", "background: #f4f6f9; hoverBackground: #e6ebf2; borderWidth: 0");

        JPanel actions = new JPanel(new BorderLayout(10, 0));
        actions.setOpaque(false);
        actions.add(loginBtn, BorderLayout.CENTER);
        actions.add(clearBtn, BorderLayout.EAST);
        actions.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
        actions.setAlignmentX(Component.LEFT_ALIGNMENT);

        fields.add(Box.createVerticalStrut(12));
        fields.add(actions);

        JPanel centerStack = new JPanel(new BorderLayout(0, 22));
        centerStack.setOpaque(false);
        centerStack.add(headingBox, BorderLayout.NORTH);
        centerStack.add(fields, BorderLayout.CENTER);

        JPanel hintPill = new JPanel(new BorderLayout());
        hintPill.setBackground(Theme.BACKGROUND);
        hintPill.setBorder(new FlatLineBorder(new Insets(8, 12, 8, 12), Theme.LINE, 1, 8));
        JLabel hint = Theme.label("Default credentials:  admin  /  1234", 12f, false, Theme.MUTED);
        hint.setHorizontalAlignment(SwingConstants.CENTER);
        hintPill.add(hint, BorderLayout.CENTER);

        loginBtn.addActionListener(e -> loginAction());
        clearBtn.addActionListener(e -> clearForm());

        container.add(centerStack, BorderLayout.CENTER);
        container.add(hintPill, BorderLayout.SOUTH);
        return container;
    }

    private static void styleField(JTextField field, String placeholder) {
        field.putClientProperty("JTextField.placeholderText", placeholder);
        field.setPreferredSize(new Dimension(0, 38));
        field.setMaximumSize(new Dimension(Integer.MAX_VALUE, 38));
        field.setFont(field.getFont().deriveFont(13.5f));
    }

    private static JPanel fieldGroup(String caption, JComponent field) {
        JPanel group = new JPanel();
        group.setOpaque(false);
        group.setLayout(new BoxLayout(group, BoxLayout.Y_AXIS));
        group.setAlignmentX(Component.LEFT_ALIGNMENT);
        JLabel label = Theme.label(caption, 12.5f, true, Theme.TEXT);
        label.setAlignmentX(Component.LEFT_ALIGNMENT);
        field.setAlignmentX(Component.LEFT_ALIGNMENT);
        group.add(label);
        group.add(Box.createVerticalStrut(6));
        group.add(field);
        return group;
    }

    private void clearForm() {
        usernameField.setText("");
        passwordField.setText("");
        errorLabel.setText(" ");
        usernameField.requestFocusInWindow();
    }

    private void loginAction() {
        String user = usernameField.getText().trim();
        String pass = new String(passwordField.getPassword());

        if (user.isEmpty() || pass.isEmpty()) {
            errorLabel.setText("Please enter both username and password.");
            if (user.isEmpty()) {
                usernameField.requestFocusInWindow();
            } else {
                passwordField.requestFocusInWindow();
            }
            return;
        }

        if (user.equals("admin") && pass.equals("1234")) {
            errorLabel.setText(" ");
            try {
                RentalManager activeManager = manager == null
                        ? new RentalManager(StorageFactory.open("db-admin.properties")) : manager;
                RentalGUI dashboard = new RentalGUI(activeManager);
                dispose();
                dashboard.setVisible(true);
            } catch (StorageException ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Cannot open", JOptionPane.ERROR_MESSAGE);
            }
        } else {
            errorLabel.setText("Invalid username or password. Please try again.");
            passwordField.setText("");
            passwordField.requestFocusInWindow();
        }
    }
}
