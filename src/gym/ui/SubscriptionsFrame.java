package gym.ui;

import java.awt.BorderLayout;
import java.awt.Component;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JSpinner;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableCellRenderer;

/**
 * Subscriptions screen: create or renew a member's plan and see all subscriptions.
 */
public class SubscriptionsFrame extends ScreenFrame {

    private JTextField txtSubscriptionId;
    private JComboBox<String> cmbMember;
    private JComboBox<String> cmbPlan;
    private JSpinner spnStartDate;
    private JSpinner spnEndDate;
    private JTextField txtPrice;
    private JComboBox<String> cmbPaymentMethod;
    private JComboBox<String> cmbStatus;

    private JButton btnAdd;
    private JButton btnRenew;
    private JButton btnCancel;
    private JButton btnClear;

    private JComboBox<String> cmbFilter;
    private JTextField txtSearch;
    private JButton btnSearch;
    private JTable tblSubscriptions;

    public SubscriptionsFrame(JFrame dashboard) {
        super(dashboard, "Subscriptions", "Create, renew and follow up members' subscriptions");
        initComponents();
    }

    private void initComponents() {
        setContent(createFormCard(), createTableCard());
    }

    private JPanel createFormCard() {
        txtSubscriptionId = new JTextField("S-2029", 12);
        txtSubscriptionId.setEditable(false);
        cmbMember = new JComboBox<>(new String[]{
            "M-1001 Ahmad Khalil", "M-1002 Sara Haddad", "M-1003 Yousef Nasser",
            "M-1004 Lina Saleh", "M-1005 Khaled Mansour", "M-1006 Rania Odeh"});
        cmbPlan = new JComboBox<>(new String[]{"Monthly", "3 Months", "6 Months", "Yearly"});
        spnStartDate = Theme.dateSpinner();
        spnEndDate = Theme.dateSpinner();
        txtPrice = new JTextField("25", 12);
        cmbPaymentMethod = new JComboBox<>(new String[]{"Cash", "Credit Card", "CliQ"});
        cmbStatus = new JComboBox<>(new String[]{"Active", "Frozen", "Expired"});

        JPanel form = Theme.form();
        Theme.addRow(form, 0, "Subscription ID", txtSubscriptionId);
        Theme.addRow(form, 1, "Member", cmbMember);
        Theme.addRow(form, 2, "Plan", cmbPlan);
        Theme.addRow(form, 3, "Start Date", spnStartDate);
        Theme.addRow(form, 4, "End Date", spnEndDate);
        Theme.addRow(form, 5, "Price (JD)", txtPrice);
        Theme.addRow(form, 6, "Payment Method", cmbPaymentMethod);
        Theme.addRow(form, 7, "Status", cmbStatus);
        Theme.endForm(form, 8);

        btnAdd = Theme.button("Add", Theme.GREEN);
        btnRenew = Theme.button("Renew", Theme.BLUE);
        btnCancel = Theme.button("Cancel", Theme.RED);
        btnClear = Theme.button("Clear", Theme.GRAY);

        return formCard("Subscription Details", form, Theme.buttonGrid(btnAdd, btnRenew, btnCancel, btnClear));
    }

    private JPanel createTableCard() {
        cmbFilter = new JComboBox<>(new String[]{"All", "Active", "Expiring Soon", "Frozen", "Expired"});
        txtSearch = new JTextField();
        btnSearch = Theme.button("Search", Theme.BLUE);

        JPanel filter = new JPanel(new BorderLayout(8, 0));
        filter.setOpaque(false);
        filter.add(Theme.label("Show"), BorderLayout.WEST);
        filter.add(cmbFilter, BorderLayout.CENTER);

        JPanel top = new JPanel(new BorderLayout(16, 0));
        top.setOpaque(false);
        top.add(filter, BorderLayout.WEST);
        top.add(searchBar(txtSearch, btnSearch), BorderLayout.CENTER);

        String[] columns = {"ID", "Member", "Plan", "Start", "End", "Price", "Payment", "Status"};
        Object[][] rows = {
            {"S-2021", "Ahmad Khalil", "Monthly", "10/11/2026", "10/12/2026", "25", "Cash", "Active"},
            {"S-2022", "Sara Haddad", "Yearly", "03/02/2026", "03/02/2027", "220", "Credit Card", "Active"},
            {"S-2023", "Yousef Nasser", "3 Months", "18/09/2026", "18/12/2026", "65", "CliQ", "Active"},
            {"S-2024", "Lina Saleh", "Monthly", "01/10/2026", "01/11/2026", "25", "Cash", "Expired"},
            {"S-2025", "Khaled Mansour", "6 Months", "09/06/2026", "09/12/2026", "120", "Credit Card", "Active"},
            {"S-2026", "Rania Odeh", "Monthly", "14/11/2026", "14/12/2026", "25", "CliQ", "Active"},
            {"S-2027", "Hamza Zoubi", "3 Months", "02/06/2026", "02/09/2026", "65", "Cash", "Expired"},
            {"S-2028", "Dana Qasem", "6 Months", "21/10/2026", "21/04/2027", "120", "Credit Card", "Frozen"}
        };
        tblSubscriptions = new JTable(Theme.tableModel(columns, rows));
        tblSubscriptions.getColumnModel().getColumn(7).setCellRenderer(new StatusRenderer());

        return tableCard("All Subscriptions", top,
                Theme.scrollTable(tblSubscriptions, 55, 115, 70, 80, 80, 45, 85, 60));
    }

    // Status colors: Active = green, Expired = red, Frozen = orange.
    private static class StatusRenderer extends DefaultTableCellRenderer {

        @Override
        public Component getTableCellRendererComponent(JTable table, Object value,
                boolean isSelected, boolean hasFocus, int row, int column) {
            Component cell = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
            cell.setFont(Theme.BOLD);
            if (!isSelected) {
                if ("Active".equals(value)) {
                    cell.setForeground(Theme.GREEN);
                } else if ("Expired".equals(value)) {
                    cell.setForeground(Theme.RED);
                } else {
                    cell.setForeground(Theme.ACCENT);
                }
            }
            return cell;
        }
    }
}
