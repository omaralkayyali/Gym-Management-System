package gym.ui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.GridLayout;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTable;
import javax.swing.SwingConstants;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.border.MatteBorder;

/**
 * Main screen after login: side menu, quick statistics and the
 * subscriptions that will expire soon.
 */
public class DashboardFrame extends JFrame {

    private final String username;
    private final String role;

    private JButton btnDashboard;
    private JButton btnMembers;
    private JButton btnSubscriptions;
    private JButton btnTrainers;
    private JButton btnLogout;
    private JTable tblExpiring;

    public DashboardFrame(String username, String role) {
        this.username = username;
        this.role = role;
        initComponents();
    }

    private void initComponents() {
        Theme.setupScreen(this, "Dashboard");
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        add(createSideMenu(), BorderLayout.WEST);
        add(createContent(), BorderLayout.CENTER);
    }

    private JPanel createSideMenu() {
        JPanel side = new JPanel(new BorderLayout());
        side.setBackground(Theme.DARK);
        side.setPreferredSize(new Dimension(210, 0));
        side.setBorder(new EmptyBorder(22, 14, 22, 14));

        JLabel lblLogo = new JLabel("GYM SYSTEM");
        lblLogo.setFont(Theme.LOGO);
        lblLogo.setForeground(Color.WHITE);
        lblLogo.setBorder(new EmptyBorder(0, 8, 24, 0));
        side.add(lblLogo, BorderLayout.NORTH);

        btnDashboard = menuButton("Dashboard", true);
        btnMembers = menuButton("Members", false);
        btnSubscriptions = menuButton("Subscriptions", false);
        btnTrainers = menuButton("Trainers", false);
        btnLogout = menuButton("Logout", false);

        JPanel menu = new JPanel(new GridLayout(0, 1, 0, 8));
        menu.setOpaque(false);
        menu.add(btnDashboard);
        menu.add(btnMembers);
        menu.add(btnSubscriptions);
        menu.add(btnTrainers);

        JPanel menuHolder = new JPanel(new BorderLayout());
        menuHolder.setOpaque(false);
        menuHolder.add(menu, BorderLayout.NORTH);
        side.add(menuHolder, BorderLayout.CENTER);
        side.add(btnLogout, BorderLayout.SOUTH);

        btnMembers.addActionListener(e -> openScreen(new MembersFrame(this)));
        btnSubscriptions.addActionListener(e -> openScreen(new SubscriptionsFrame(this)));
        btnTrainers.addActionListener(e -> openScreen(new TrainersFrame(this)));
        btnLogout.addActionListener(e -> logout());

        // Only the admin is allowed to manage trainers.
        if (!"Admin".equals(role)) {
            btnTrainers.setEnabled(false);
            btnTrainers.setToolTipText("Only the admin can manage trainers");
        }
        return side;
    }

    private JButton menuButton(String text, boolean selected) {
        JButton button = Theme.button(text, selected ? Theme.ACCENT : Theme.DARK);
        button.setHorizontalAlignment(SwingConstants.LEFT);
        button.setBorder(new EmptyBorder(11, 14, 11, 14));
        if (!selected) {
            button.setForeground(Theme.LIGHT_TEXT);
        }
        return button;
    }

    private JPanel createContent() {
        JPanel content = new JPanel(new BorderLayout(0, 18));
        content.setBackground(Theme.BACKGROUND);
        content.setBorder(new EmptyBorder(22, 24, 22, 24));

        JLabel lblWelcome = new JLabel("Welcome back, " + username);
        lblWelcome.setFont(Theme.TITLE);
        lblWelcome.setForeground(Theme.TEXT);

        String today = new SimpleDateFormat("EEEE, dd MMMM yyyy", Locale.ENGLISH).format(new Date());
        JLabel lblInfo = new JLabel("Logged in as " + role + "   |   " + today);
        lblInfo.setFont(Theme.NORMAL);
        lblInfo.setForeground(Theme.GRAY);

        JPanel texts = new JPanel(new GridLayout(2, 1, 0, 2));
        texts.setOpaque(false);
        texts.add(lblWelcome);
        texts.add(lblInfo);

        JPanel stats = new JPanel(new GridLayout(1, 4, 16, 0));
        stats.setOpaque(false);
        stats.add(statCard("Total Members", "248", Theme.BLUE));
        stats.add(statCard("Active Subscriptions", "193", Theme.GREEN));
        stats.add(statCard("Expiring This Week", "12", Theme.ACCENT));
        stats.add(statCard("Trainers", "9", Theme.SLATE));

        JPanel top = new JPanel(new BorderLayout(0, 18));
        top.setOpaque(false);
        top.add(texts, BorderLayout.NORTH);
        top.add(stats, BorderLayout.CENTER);

        content.add(top, BorderLayout.NORTH);
        content.add(createExpiringCard(), BorderLayout.CENTER);
        return content;
    }

    private JPanel statCard(String title, String value, Color color) {
        JPanel card = new JPanel(new BorderLayout(0, 2));
        card.setBackground(Color.WHITE);
        card.setBorder(new CompoundBorder(
                new MatteBorder(0, 5, 0, 0, color),
                new CompoundBorder(new MatteBorder(1, 0, 1, 1, Theme.BORDER), new EmptyBorder(12, 16, 12, 16))));

        JLabel lblValue = new JLabel(value);
        lblValue.setFont(Theme.NUMBER);
        lblValue.setForeground(Theme.TEXT);

        JLabel lblTitle = new JLabel(title);
        lblTitle.setFont(Theme.NORMAL);
        lblTitle.setForeground(Theme.GRAY);

        card.add(lblValue, BorderLayout.CENTER);
        card.add(lblTitle, BorderLayout.SOUTH);
        return card;
    }

    private JPanel createExpiringCard() {
        JPanel card = Theme.card("Subscriptions Expiring Soon");

        String[] columns = {"Member ID", "Member Name", "Phone", "Plan", "End Date", "Days Left"};
        Object[][] rows = {
            {"M-1005", "Khaled Mansour", "0782223344", "6 Months", "09/12/2026", "3"},
            {"M-1001", "Ahmad Khalil", "0791234567", "Monthly", "10/12/2026", "4"},
            {"M-1006", "Rania Odeh", "0773334455", "Monthly", "14/12/2026", "8"},
            {"M-1003", "Yousef Nasser", "0775551234", "3 Months", "18/12/2026", "12"},
            {"M-1009", "Majd Haddad", "0790001122", "Monthly", "20/12/2026", "14"}
        };
        tblExpiring = new JTable(Theme.tableModel(columns, rows));
        card.add(Theme.scrollTable(tblExpiring, 80, 150, 110, 90, 100, 80), BorderLayout.CENTER);
        return card;
    }

    // The dashboard is only hidden: the opened screen shows it again when it is closed.
    private void openScreen(JFrame screen) {
        screen.setVisible(true);
        setVisible(false);
    }

    private void logout() {
        int answer = JOptionPane.showConfirmDialog(this, "Are you sure you want to log out?",
                "Logout", JOptionPane.YES_NO_OPTION);
        if (answer == JOptionPane.YES_OPTION) {
            new LoginFrame().setVisible(true);
            dispose();
        }
    }
}
