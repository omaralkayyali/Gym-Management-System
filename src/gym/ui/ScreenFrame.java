package gym.ui;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;

/**
 * Parent class of the Members, Subscriptions and Trainers screens.
 * It builds what they share: the header with the "Back to Dashboard"
 * button, and a details form on the left with a table on the right.
 */
public abstract class ScreenFrame extends JFrame {

    private final JFrame dashboard;

    protected ScreenFrame(JFrame dashboard, String title, String subtitle) {
        this.dashboard = dashboard;
        Theme.setupScreen(this, title);

        // Closing the window returns to the dashboard instead of closing the program.
        setDefaultCloseOperation(DO_NOTHING_ON_CLOSE);
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                goBack();
            }
        });

        JButton btnBack = Theme.button("Back to Dashboard", Theme.SLATE);
        btnBack.addActionListener(e -> goBack());
        add(Theme.header(title, subtitle, btnBack), BorderLayout.NORTH);
    }

    protected void setContent(JPanel formCard, JPanel tableCard) {
        JPanel content = new JPanel(new BorderLayout(16, 0));
        content.setBackground(Theme.BACKGROUND);
        content.setBorder(new EmptyBorder(16, 16, 16, 16));
        content.add(formCard, BorderLayout.WEST);
        content.add(tableCard, BorderLayout.CENTER);
        add(content, BorderLayout.CENTER);
    }

    protected JPanel formCard(String title, JPanel form, JPanel buttons) {
        JPanel card = Theme.card(title);
        card.setPreferredSize(new Dimension(350, 0));
        card.add(form, BorderLayout.CENTER);
        card.add(buttons, BorderLayout.SOUTH);
        return card;
    }

    protected JPanel tableCard(String title, JPanel searchBar, JScrollPane table) {
        JPanel body = new JPanel(new BorderLayout(0, 12));
        body.setOpaque(false);
        body.add(searchBar, BorderLayout.NORTH);
        body.add(table, BorderLayout.CENTER);

        JPanel card = Theme.card(title);
        card.add(body, BorderLayout.CENTER);
        return card;
    }

    protected JPanel searchBar(JTextField txtSearch, JButton btnSearch) {
        JPanel bar = new JPanel(new BorderLayout(8, 0));
        bar.setOpaque(false);
        bar.add(Theme.label("Search"), BorderLayout.WEST);
        bar.add(txtSearch, BorderLayout.CENTER);
        bar.add(btnSearch, BorderLayout.EAST);
        return bar;
    }

    private void goBack() {
        dashboard.setVisible(true);
        dispose();
    }
}
