package gym.ui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.Insets;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;

/**
 * Login screen: the user enters a username and a password and chooses a role.
 */
public class LoginFrame extends JFrame {

    private JTextField txtUsername;
    private JPasswordField txtPassword;
    private JCheckBox chkShowPassword;
    private JComboBox<String> cmbRole;
    private JButton btnLogin;
    private JButton btnExit;

    private char defaultEchoChar;

    public LoginFrame() {
        initComponents();
    }

    private void initComponents() {
        setTitle(Theme.APP_NAME + " - Login");
        setSize(440, 560);
        setResizable(false);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        add(createBanner(), BorderLayout.NORTH);
        add(createForm(), BorderLayout.CENTER);
        getRootPane().setDefaultButton(btnLogin);
    }

    private JPanel createBanner() {
        JLabel lblTitle = new JLabel(Theme.APP_NAME, SwingConstants.CENTER);
        lblTitle.setFont(Theme.TITLE);
        lblTitle.setForeground(Color.WHITE);

        JLabel lblSubtitle = new JLabel("Sign in to continue", SwingConstants.CENTER);
        lblSubtitle.setFont(Theme.NORMAL);
        lblSubtitle.setForeground(Theme.LIGHT_TEXT);

        JPanel banner = new JPanel(new GridLayout(2, 1, 0, 4));
        banner.setBackground(Theme.DARK);
        banner.setBorder(new EmptyBorder(28, 30, 28, 30));
        banner.add(lblTitle);
        banner.add(lblSubtitle);
        return banner;
    }

    private JPanel createForm() {
        txtUsername = new JTextField(20);
        txtPassword = new JPasswordField(20);
        defaultEchoChar = txtPassword.getEchoChar();
        chkShowPassword = new JCheckBox("Show password");
        chkShowPassword.setOpaque(false);
        chkShowPassword.setFont(Theme.NORMAL);
        cmbRole = new JComboBox<>(new String[]{"Admin", "Receptionist"});
        btnLogin = Theme.button("Login", Theme.ACCENT);
        btnExit = Theme.button("Exit", Theme.GRAY);

        JPanel form = new JPanel(new GridBagLayout());
        form.setBackground(Color.WHITE);
        form.setBorder(new EmptyBorder(22, 40, 22, 40));
        addToForm(form, Theme.label("Username"), 4);
        addToForm(form, txtUsername, 4);
        addToForm(form, Theme.label("Password"), 10);
        addToForm(form, txtPassword, 4);
        addToForm(form, chkShowPassword, 4);
        addToForm(form, Theme.label("Login as"), 10);
        addToForm(form, cmbRole, 4);
        addToForm(form, btnLogin, 22);
        addToForm(form, btnExit, 6);

        chkShowPassword.addActionListener(e -> togglePassword());
        btnLogin.addActionListener(e -> login());
        btnExit.addActionListener(e -> System.exit(0));
        return form;
    }

    /** Adds the component on a new row under the previous one, with a gap above it. */
    private void addToForm(JPanel form, JComponent component, int topGap) {
        GridBagConstraints c = new GridBagConstraints();
        c.gridwidth = GridBagConstraints.REMAINDER;
        c.weightx = 1;
        c.fill = GridBagConstraints.HORIZONTAL;
        c.insets = new Insets(topGap, 0, 4, 0);
        form.add(component, c);
    }

    private void togglePassword() {
        txtPassword.setEchoChar(chkShowPassword.isSelected() ? (char) 0 : defaultEchoChar);
    }

    // Prototype: the password is not checked yet. The check against the database is added in Phase 4.
    private void login() {
        String username = txtUsername.getText().trim();
        if (username.isEmpty()) {
            username = "admin";
        }
        String role = (String) cmbRole.getSelectedItem();
        new DashboardFrame(username, role).setVisible(true);
        dispose();
    }
}
