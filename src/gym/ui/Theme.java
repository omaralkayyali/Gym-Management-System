package gym.ui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.Insets;
import javax.swing.Box;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSpinner;
import javax.swing.JTable;
import javax.swing.ListSelectionModel;
import javax.swing.SpinnerDateModel;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import javax.swing.plaf.basic.BasicButtonUI;
import javax.swing.table.DefaultTableModel;

/**
 * Colors, fonts and helper methods shared by all the screens,
 * so every screen has the same style.
 */
public final class Theme {

    public static final String APP_NAME = "Gym Management System";

    public static final Color DARK = new Color(30, 41, 59);
    public static final Color SLATE = new Color(71, 85, 105);
    public static final Color ACCENT = new Color(234, 88, 12);
    public static final Color BLUE = new Color(37, 99, 235);
    public static final Color GREEN = new Color(22, 163, 74);
    public static final Color RED = new Color(220, 38, 38);
    public static final Color GRAY = new Color(100, 116, 139);
    public static final Color BACKGROUND = new Color(241, 245, 249);
    public static final Color BORDER = new Color(226, 232, 240);
    public static final Color TEXT = new Color(15, 23, 42);
    public static final Color LIGHT_TEXT = new Color(203, 213, 225);

    private static final String FONT_NAME = "Segoe UI";
    public static final Font NORMAL = new Font(FONT_NAME, Font.PLAIN, 13);
    public static final Font BOLD = new Font(FONT_NAME, Font.BOLD, 13);
    public static final Font SECTION = new Font(FONT_NAME, Font.BOLD, 15);
    public static final Font LOGO = new Font(FONT_NAME, Font.BOLD, 20);
    public static final Font TITLE = new Font(FONT_NAME, Font.BOLD, 22);
    public static final Font NUMBER = new Font(FONT_NAME, Font.BOLD, 28);

    private Theme() {
    }

    /** Title, size and position used by the dashboard and the other main screens. */
    public static void setupScreen(JFrame frame, String title) {
        frame.setTitle(APP_NAME + " - " + title);
        frame.setSize(1060, 660);
        frame.setMinimumSize(new Dimension(900, 560));
        frame.setLocationRelativeTo(null);
    }

    public static JButton button(String text, Color color) {
        JButton button = new JButton(text);
        button.setUI(new BasicButtonUI());
        button.setBackground(color);
        button.setForeground(Color.WHITE);
        button.setFont(BOLD);
        button.setFocusPainted(false);
        button.setBorder(new EmptyBorder(8, 14, 8, 14));
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return button;
    }

    /** Dark bar at the top of a screen, with an optional component on the right. */
    public static JPanel header(String title, String subtitle, JComponent right) {
        JLabel lblTitle = new JLabel(title);
        lblTitle.setFont(TITLE);
        lblTitle.setForeground(Color.WHITE);

        JLabel lblSubtitle = new JLabel(subtitle);
        lblSubtitle.setFont(NORMAL);
        lblSubtitle.setForeground(LIGHT_TEXT);

        JPanel texts = new JPanel(new GridLayout(2, 1));
        texts.setOpaque(false);
        texts.add(lblTitle);
        texts.add(lblSubtitle);

        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(DARK);
        header.setBorder(new EmptyBorder(14, 24, 14, 24));
        header.add(texts, BorderLayout.WEST);

        if (right != null) {
            // GridBagLayout keeps the component vertically centered.
            JPanel holder = new JPanel(new GridBagLayout());
            holder.setOpaque(false);
            holder.add(right);
            header.add(holder, BorderLayout.EAST);
        }
        return header;
    }

    /** White panel with a light border and a bold title on top. */
    public static JPanel card(String title) {
        JPanel card = new JPanel(new BorderLayout(0, 12));
        card.setBackground(Color.WHITE);
        card.setBorder(new CompoundBorder(new LineBorder(BORDER), new EmptyBorder(14, 16, 16, 16)));
        if (title != null) {
            JLabel lblTitle = new JLabel(title);
            lblTitle.setFont(SECTION);
            lblTitle.setForeground(TEXT);
            card.add(lblTitle, BorderLayout.NORTH);
        }
        return card;
    }

    /** Empty panel for "label : field" forms, filled with {@link #addRow}. */
    public static JPanel form() {
        JPanel form = new JPanel(new GridBagLayout());
        form.setOpaque(false);
        return form;
    }

    public static void addRow(JPanel form, int row, String text, JComponent field) {
        GridBagConstraints c = new GridBagConstraints();
        c.gridy = row;
        c.gridx = 0;
        c.anchor = GridBagConstraints.WEST;
        c.insets = new Insets(5, 0, 5, 12);
        form.add(label(text), c);

        c.gridx = 1;
        c.weightx = 1;
        c.fill = GridBagConstraints.HORIZONTAL;
        c.insets = new Insets(5, 0, 5, 0);
        form.add(field, c);
    }

    /** Adds an empty row that takes the extra height, so the fields stay at the top of the form. */
    public static void endForm(JPanel form, int row) {
        GridBagConstraints c = new GridBagConstraints();
        c.gridy = row;
        c.gridwidth = 2;
        c.weighty = 1;
        form.add(Box.createGlue(), c);
    }

    public static JLabel label(String text) {
        JLabel label = new JLabel(text);
        label.setFont(NORMAL);
        label.setForeground(TEXT);
        return label;
    }

    public static JSpinner dateSpinner() {
        JSpinner spinner = new JSpinner(new SpinnerDateModel());
        spinner.setEditor(new JSpinner.DateEditor(spinner, "dd/MM/yyyy"));
        return spinner;
    }

    public static DefaultTableModel tableModel(String[] columns, Object[][] rows) {
        return new DefaultTableModel(rows, columns) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
    }

    /** Styles the table, sets the column widths and returns it inside a scroll pane. */
    public static JScrollPane scrollTable(JTable table, int... columnWidths) {
        table.setRowHeight(28);
        table.setFont(NORMAL);
        table.getTableHeader().setFont(BOLD);
        table.getTableHeader().setReorderingAllowed(false);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.setShowGrid(false);
        table.setIntercellSpacing(new Dimension(0, 0));
        table.setFillsViewportHeight(true);
        for (int i = 0; i < columnWidths.length && i < table.getColumnCount(); i++) {
            table.getColumnModel().getColumn(i).setPreferredWidth(columnWidths[i]);
        }

        JScrollPane scroll = new JScrollPane(table);
        scroll.setBorder(new LineBorder(BORDER));
        scroll.getViewport().setBackground(Color.WHITE);
        return scroll;
    }

    /** Places the form buttons in a grid of two columns. */
    public static JPanel buttonGrid(JButton... buttons) {
        JPanel panel = new JPanel(new GridLayout(0, 2, 8, 8));
        panel.setOpaque(false);
        for (JButton button : buttons) {
            panel.add(button);
        }
        return panel;
    }
}
