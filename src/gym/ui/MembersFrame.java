package gym.ui;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSpinner;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.JTextField;

/**
 * Members screen: a form to add / edit a member and a table with all members.
 */
public class MembersFrame extends ScreenFrame {

    private JTextField txtMemberId;
    private JTextField txtFullName;
    private JTextField txtPhone;
    private JTextField txtEmail;
    private JComboBox<String> cmbGender;
    private JSpinner spnBirthDate;
    private JTextArea txtAddress;

    private JButton btnAdd;
    private JButton btnUpdate;
    private JButton btnDelete;
    private JButton btnClear;

    private JTextField txtSearch;
    private JButton btnSearch;
    private JTable tblMembers;

    public MembersFrame(JFrame dashboard) {
        super(dashboard, "Members", "Register new members and update their information");
        initComponents();
    }

    private void initComponents() {
        setContent(createFormCard(), createTableCard());
    }

    private JPanel createFormCard() {
        txtMemberId = new JTextField("M-1009", 12);
        txtMemberId.setEditable(false);
        txtFullName = new JTextField(12);
        txtPhone = new JTextField(12);
        txtEmail = new JTextField(12);
        cmbGender = new JComboBox<>(new String[]{"Male", "Female"});
        spnBirthDate = Theme.dateSpinner();
        txtAddress = new JTextArea(3, 12);
        txtAddress.setLineWrap(true);
        txtAddress.setWrapStyleWord(true);

        JPanel form = Theme.form();
        Theme.addRow(form, 0, "Member ID", txtMemberId);
        Theme.addRow(form, 1, "Full Name", txtFullName);
        Theme.addRow(form, 2, "Phone", txtPhone);
        Theme.addRow(form, 3, "Email", txtEmail);
        Theme.addRow(form, 4, "Gender", cmbGender);
        Theme.addRow(form, 5, "Date of Birth", spnBirthDate);
        Theme.addRow(form, 6, "Address", new JScrollPane(txtAddress));
        Theme.endForm(form, 7);

        btnAdd = Theme.button("Add", Theme.GREEN);
        btnUpdate = Theme.button("Update", Theme.BLUE);
        btnDelete = Theme.button("Delete", Theme.RED);
        btnClear = Theme.button("Clear", Theme.GRAY);

        return formCard("Member Details", form, Theme.buttonGrid(btnAdd, btnUpdate, btnDelete, btnClear));
    }

    private JPanel createTableCard() {
        txtSearch = new JTextField();
        btnSearch = Theme.button("Search", Theme.BLUE);

        String[] columns = {"ID", "Full Name", "Phone", "Gender", "Email", "Join Date"};
        Object[][] rows = {
            {"M-1001", "Ahmad Khalil", "0791234567", "Male", "ahmad.khalil@example.com", "12/01/2026"},
            {"M-1002", "Sara Haddad", "0789876543", "Female", "sara.haddad@example.com", "03/02/2026"},
            {"M-1003", "Yousef Nasser", "0775551234", "Male", "yousef.nasser@example.com", "18/03/2026"},
            {"M-1004", "Lina Saleh", "0796667788", "Female", "lina.saleh@example.com", "25/04/2026"},
            {"M-1005", "Khaled Mansour", "0782223344", "Male", "k.mansour@example.com", "09/06/2026"},
            {"M-1006", "Rania Odeh", "0773334455", "Female", "rania.odeh@example.com", "14/07/2026"},
            {"M-1007", "Hamza Zoubi", "0798889900", "Male", "hamza.zoubi@example.com", "02/09/2026"},
            {"M-1008", "Dana Qasem", "0781112233", "Female", "dana.qasem@example.com", "21/10/2026"}
        };
        tblMembers = new JTable(Theme.tableModel(columns, rows));

        return tableCard("All Members", searchBar(txtSearch, btnSearch),
                Theme.scrollTable(tblMembers, 60, 120, 95, 60, 190, 85));
    }
}
