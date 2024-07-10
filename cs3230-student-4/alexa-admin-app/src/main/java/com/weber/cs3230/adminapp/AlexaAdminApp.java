package com.weber.cs3230.adminapp;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import javax.swing.table.DefaultTableModel;

public class AlexaAdminApp {
    private static final String USERNAME = "admin";
    private static final String PASSWORD = "password";
    private static final List<Intent> intents = new ArrayList<>();
    private static JTable table;
    private static DefaultTableModel model;

    public static void main(String[] args) {
        SwingUtilities.invokeLater(AlexaAdminApp::showLoginDialog);
    }

    private static void showLoginDialog() {
        JDialog loginDialog = new JDialog();
        loginDialog.setTitle("Login");
        loginDialog.setModal(true);
        loginDialog.setPreferredSize(new Dimension(200, 100));

        JPanel panel = new JPanel(new GridLayout(3, 2));
        JTextField usernameField = new JTextField();
        JPasswordField passwordField = new JPasswordField();
        panel.add(new JLabel("Username:"));
        panel.add(usernameField);
        panel.add(new JLabel("Password:"));
        panel.add(passwordField);

        JButton loginButton = new JButton("Login");
        loginButton.addActionListener(e -> {
            String username = usernameField.getText();
            String password = new String(passwordField.getPassword());

            if (USERNAME.equals(username) && PASSWORD.equals(password)) {
                loginDialog.dispose();
                showMainFrame();
            } else {
                JOptionPane.showMessageDialog(loginDialog, "Invalid credentials", "Error", JOptionPane.WARNING_MESSAGE);
            }
        });

        panel.add(loginButton);
        loginDialog.add(panel);
        loginDialog.pack();
        loginDialog.setVisible(true);
    }

    private static void showMainFrame() {
        JFrame mainFrame = new JFrame("Alexa Admin Utility");
        mainFrame.setPreferredSize(new Dimension(500, 500));
        mainFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        mainFrame.add(createMainPanel());
        mainFrame.pack();
        mainFrame.setVisible(true);
    }

    private static JComponent createMainPanel() {
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.add(new JLabel("Kevin's Alexa Admin Utility"), BorderLayout.NORTH);
        mainPanel.add(createTablePanel(), BorderLayout.CENTER);
        mainPanel.add(createButtonPanel(), BorderLayout.SOUTH);
        return mainPanel;
    }

    private static JComponent createTablePanel() {
        String[] columnNames = {"Intent Name", "Date Added"};
        model = new DefaultTableModel(getTableData(), columnNames);
        table = new JTable(model);
        JScrollPane scrollPane = new JScrollPane(table);
        table.setFillsViewportHeight(true);
        return scrollPane;
    }

    private static JComponent createButtonPanel() {
        JPanel buttonPanel = new JPanel();
        JButton addButton = new JButton("Add Row");
        addButton.addActionListener(e -> addRow());
        buttonPanel.add(addButton);

        JButton deleteButton = new JButton("Delete Selected Row");
        deleteButton.addActionListener(e -> deleteRow());
        buttonPanel.add(deleteButton);

        JButton editButton = new JButton("Edit Selected Row");
        editButton.addActionListener(e -> editRow());
        buttonPanel.add(editButton);

        return buttonPanel;
    }

    private static void addRow() {
        String intentName = JOptionPane.showInputDialog("Enter Intent Name");
        if (intentName != null) {
            intents.add(new Intent(intentName, "07/02/2024"));
            model.setDataVector(getTableData(), new String[]{"Intent Name", "Date Added"});
        }
    }

    private static void deleteRow() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow != -1) {
            intents.remove(selectedRow);
            model.setDataVector(getTableData(), new String[]{"Intent Name", "Date Added"});
        }
    }

    private static void editRow() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow != -1) {
            String intentName = JOptionPane.showInputDialog("Enter New Intent Name");
            if (intentName != null) {
                intents.get(selectedRow).setName(intentName);
                model.setDataVector(getTableData(), new String[]{"Intent Name", "Date Added"});
            }
        }
    }

    private static Object[][] getTableData() {
        Object[][] data = new Object[intents.size()][2];
        for (int i = 0; i < intents.size(); i++) {
            data[i][0] = intents.get(i).getName();
            data[i][1] = intents.get(i).getDateAdded();
        }
        return data;
    }

    static class Intent {
        private String name;
        private String dateAdded;

        public Intent(String name, String dateAdded) {
            this.name = name;
            this.dateAdded = dateAdded;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public String getDateAdded() {
            return dateAdded;
        }

        public void setDateAdded(String dateAdded) {
            this.dateAdded = dateAdded;
        }
    }
}
