import javax.swing.*;
import javax.swing.table.DefaultTableModel;
//import java.awt.event.*;
import java.sql.ResultSet;

public class MainFrame extends JFrame {

    JTextField nameField, roomField, statusField, idField;
    JTable table;
    DefaultTableModel model;

    public MainFrame() {
        setTitle("Mess Management System");
        setSize(600, 500);
        setLayout(null);

        // Labels & Fields
        JLabel l1 = new JLabel("ID:");
        l1.setBounds(20, 20, 100, 25);
        add(l1);

        idField = new JTextField();
        idField.setBounds(120, 20, 150, 25);
        add(idField);

        JLabel l2 = new JLabel("Name:");
        l2.setBounds(20, 60, 100, 25);
        add(l2);

        nameField = new JTextField();
        nameField.setBounds(120, 60, 150, 25);
        add(nameField);

        JLabel l3 = new JLabel("Room:");
        l3.setBounds(20, 100, 100, 25);
        add(l3);

        roomField = new JTextField();
        roomField.setBounds(120, 100, 150, 25);
        add(roomField);

        JLabel l4 = new JLabel("Status:");
        l4.setBounds(20, 140, 100, 25);
        add(l4);

        statusField = new JTextField();
        statusField.setBounds(120, 140, 150, 25);
        add(statusField);

        // Buttons
        JButton addBtn = new JButton("Add");
        addBtn.setBounds(300, 20, 100, 30);
        add(addBtn);

        JButton updateBtn = new JButton("Update");
        updateBtn.setBounds(300, 60, 100, 30);
        add(updateBtn);

        JButton deleteBtn = new JButton("Delete");
        deleteBtn.setBounds(300, 100, 100, 30);
        add(deleteBtn);

        JButton refreshBtn = new JButton("Refresh");
        refreshBtn.setBounds(300, 140, 100, 30);
        add(refreshBtn);

        JButton clearBtn = new JButton("Clear");
        clearBtn.setBounds(300, 180, 100, 30);
        add(clearBtn);

        // Table
        model = new DefaultTableModel();
        model.setColumnIdentifiers(new String[] { "ID", "Name", "Room", "Status" });
        table = new JTable(model);

        JScrollPane sp = new JScrollPane(table);
        sp.setBounds(20, 230, 550, 200);
        add(sp);

        // Load Data
        loadTable();

        // Button Actions
        addBtn.addActionListener(e -> {
            StudentDAO.addStudent(
                    nameField.getText(),
                    Integer.parseInt(roomField.getText()),
                    statusField.getText());
            loadTable();
        });

        updateBtn.addActionListener(e -> {
            StudentDAO.updateStudent(
                    Integer.parseInt(idField.getText()),
                    nameField.getText(),
                    Integer.parseInt(roomField.getText()),
                    statusField.getText());
            loadTable();
        });

        deleteBtn.addActionListener(e -> {
            StudentDAO.deleteStudent(Integer.parseInt(idField.getText()));
            loadTable();
        });

        refreshBtn.addActionListener(e -> loadTable());

        clearBtn.addActionListener(e -> {
            idField.setText("");
            nameField.setText("");
            roomField.setText("");
            statusField.setText("");
        });

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    void loadTable() {
        try {
            model.setRowCount(0);
            ResultSet rs = StudentDAO.getAllStudents();

            while (rs.next()) {
                model.addRow(new Object[] {
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getInt("room_no"),
                        rs.getString("mess_status")
                });
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        new MainFrame();
    }
}