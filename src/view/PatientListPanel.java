package view;

import model.Patient;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List ;

public class PatientListPanel extends JPanel {
    private final DefaultTableModel tableModel = new DefaultTableModel(
            new Object[]{"ID", "Nom", "Prénom", "Téléphone", "Email", "Date de naissance", "Genre", "Adresse"}, 0
    ) {
        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };

    private final JTable table = new JTable(tableModel);
    private final JTextField searchField = new JTextField(18);
    private final JButton searchButton = new JButton("Rechercher");
    private final JButton addButton = new JButton("Ajouter");
    private final JButton editButton = new JButton("Modifier");
    private final JButton deleteButton = new JButton("Supprimer");

    public PatientListPanel() {
        setLayout(new BorderLayout(0, 10));
        setBorder(BorderFactory.createEmptyBorder(12, 16, 12, 16));

        JLabel title = new JLabel("Cabinet Medical");
        title.setFont(title.getFont().deriveFont(Font.BOLD, 18f));

        JPanel actionsBar = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        actionsBar.add(searchField);
        actionsBar.add(searchButton);
        actionsBar.add(addButton);

        JPanel topPanel = new JPanel(new BorderLayout(0, 8));
        topPanel.add(title, BorderLayout.NORTH);
        topPanel.add(actionsBar, BorderLayout.CENTER);

        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        JScrollPane scrollPane = new JScrollPane(table);

        editButton.setEnabled(false);
        deleteButton.setEnabled(false);
        table.getSelectionModel().addListSelectionListener(e -> {
            boolean hasSelection = table.getSelectedRow() != -1;
            editButton.setEnabled(hasSelection);
            deleteButton.setEnabled(hasSelection);
        });

        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        bottomPanel.add(editButton);
        bottomPanel.add(deleteButton);

        add(topPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);
    }

    public DefaultTableModel getTableModel() {
        return tableModel;
    }

    public JTable getTable() {
        return table;
    }

    public JTextField getSearchField() {
        return searchField;
    }

    public JButton getSearchButton() {
        return searchButton;
    }

    public JButton getAddButton() {
        return addButton;
    }

    public JButton getEditButton() {
        return editButton;
    }

    public JButton getDeleteButton() {
        return deleteButton;
    }

    public void setPatients(List<Patient> liste) {
            tableModel.setRowCount(0);
            if(liste == null) {
                return ;
            }
            for(Patient p : liste) {
                tableModel.addRow(new Object[]{p.getId() , p.getLastName() , p.getFirstName() , p.getPhone() , p.getEmail() , p.getBirthDate() , p.getGender() , p.getAdress() });
            }
    }


}