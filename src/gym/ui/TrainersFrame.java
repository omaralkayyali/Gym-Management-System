package gym.ui;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JSpinner;
import javax.swing.JTable;
import javax.swing.JTextField;

/**
 * Trainers screen (admin only): add, edit and delete trainers.
 */
public class TrainersFrame extends ScreenFrame {

    private JTextField txtTrainerId;
    private JTextField txtFullName;
    private JTextField txtPhone;
    private JTextField txtEmail;
    private JComboBox<String> cmbSpecialty;
    private JComboBox<String> cmbShift;
    private JTextField txtSalary;
    private JSpinner spnHireDate;

    private JButton btnAdd;
    private JButton btnUpdate;
    private JButton btnDelete;
    private JButton btnClear;

    private JTextField txtSearch;
    private JButton btnSearch;
    private JTable tblTrainers;

    public TrainersFrame(JFrame dashboard) {
        super(dashboard, "Trainers", "Manage the gym trainers and their working shifts");
        initComponents();
    }

    private void initComponents() {
        setContent(createFormCard(), createTableCard());
    }

    private JPanel createFormCard() {
        txtTrainerId = new JTextField("T-106", 12);
        txtTrainerId.setEditable(false);
        txtFullName = new JTextField(12);
        txtPhone = new JTextField(12);
        txtEmail = new JTextField(12);
        cmbSpecialty = new JComboBox<>(new String[]{"Fitness", "Bodybuilding", "Cardio", "CrossFit", "Yoga"});
        cmbShift = new JComboBox<>(new String[]{"Morning (6 AM - 2 PM)", "Evening (2 PM - 10 PM)"});
        txtSalary = new JTextField(12);
        spnHireDate = Theme.dateSpinner();

        JPanel form = Theme.form();
        Theme.addRow(form, 0, "Trainer ID", txtTrainerId);
        Theme.addRow(form, 1, "Full Name", txtFullName);
        Theme.addRow(form, 2, "Phone", txtPhone);
        Theme.addRow(form, 3, "Email", txtEmail);
        Theme.addRow(form, 4, "Specialty", cmbSpecialty);
        Theme.addRow(form, 5, "Shift", cmbShift);
        Theme.addRow(form, 6, "Salary (JD)", txtSalary);
        Theme.addRow(form, 7, "Hire Date", spnHireDate);
        Theme.endForm(form, 8);

        btnAdd = Theme.button("Add", Theme.GREEN);
        btnUpdate = Theme.button("Update", Theme.BLUE);
        btnDelete = Theme.button("Delete", Theme.RED);
        btnClear = Theme.button("Clear", Theme.GRAY);

        return formCard("Trainer Details", form, Theme.buttonGrid(btnAdd, btnUpdate, btnDelete, btnClear));
    }

    private JPanel createTableCard() {
        txtSearch = new JTextField();
        btnSearch = Theme.button("Search", Theme.BLUE);

        String[] columns = {"ID", "Full Name", "Phone", "Specialty", "Shift", "Salary (JD)"};
        Object[][] rows = {
            {"T-101", "Mohammad Awad", "0795550101", "Bodybuilding", "Morning", "650"},
            {"T-102", "Noor Hijazi", "0785550102", "Yoga", "Evening", "550"},
            {"T-103", "Fadi Shami", "0775550103", "CrossFit", "Evening", "600"},
            {"T-104", "Hala Masri", "0795550104", "Cardio", "Morning", "500"},
            {"T-105", "Tareq Jaber", "0785550105", "Fitness", "Morning", "580"}
        };
        tblTrainers = new JTable(Theme.tableModel(columns, rows));

        return tableCard("All Trainers", searchBar(txtSearch, btnSearch),
                Theme.scrollTable(tblTrainers, 60, 140, 105, 110, 90, 85));
    }
}
