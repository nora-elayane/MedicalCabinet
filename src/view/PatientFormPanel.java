package view;

import javax.swing.*;
import java.awt.*;

public class PatientFormPanel extends JPanel {
    private final JLabel titleLabel = new JLabel("Nouveau patient");

    private final JTextField nomField = new JTextField(15);
    private final JTextField prenomField = new JTextField(15);
    private final JTextField telephoneField = new JTextField(15);
    private final JTextField emailField = new JTextField(15);
    private final JTextField birthDateField = new JTextField(15);
    private final JComboBox<String> genderCombo = new JComboBox<>(new String[]{"Homme", "Femme"});
    private final JTextField adresseField = new JTextField(15);

    private final JButton cancelButton = new JButton("Annuler");
    private final JButton saveButton = new JButton("Enregistrer");

    public JLabel getTitleLabel() {
        return titleLabel;
    }

    public JTextField getNomField() {
        return nomField;
    }

    public JTextField getPrenomField() {
        return prenomField;
    }

    public JTextField getTelephoneField() {
        return telephoneField;
    }

    public JTextField getEmailField() {
        return emailField;
    }

    public JTextField getBirthDateField() {
        return birthDateField;
    }

    public JComboBox<String> getGenderCombo() {
        return genderCombo;
    }

    public JTextField getAdresseField() {
        return adresseField;
    }

    public PatientFormPanel() {
        setLayout(new BorderLayout());
        setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        add(titleLabel, BorderLayout.NORTH);

        JPanel grid = new JPanel(new GridLayout(4, 4, 10, 10));

        grid.add(new JLabel("Nom"));
        grid.add(nomField);
        grid.add(new JLabel("Date de naissance"));
        grid.add(birthDateField);

        grid.add(new JLabel("Prénom"));
        grid.add(prenomField);
        grid.add(new JLabel("Genre"));
        grid.add(genderCombo);

        grid.add(new JLabel("Téléphone"));
        grid.add(telephoneField);
        grid.add(new JLabel("Adresse"));
        grid.add(adresseField);

        grid.add(new JLabel("Email"));
        grid.add(emailField);
        grid.add(new JLabel(""));
        grid.add(new JLabel(""));

        add(grid, BorderLayout.CENTER);

        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        buttons.add(cancelButton);
        buttons.add(saveButton);

        add(buttons, BorderLayout.SOUTH);
    }

    public void clearForm() {
        titleLabel.setText("Nouveau patient");
        nomField.setText("");
        prenomField.setText("");
        telephoneField.setText("");
        emailField.setText("");
        birthDateField.setText("");
        genderCombo.setSelectedIndex(0);
        adresseField.setText("");
    }

    public JButton getSaveButton() {
        return saveButton;
    }

    public JButton getCancelButton() {
        return cancelButton;
    }
    public Object[] getData() {
       return new Object[]{
                prenomField.getText() , nomField.getText() , telephoneField.getText() , emailField.getText() , birthDateField.getText() , genderCombo.getSelectedIndex() , adresseField.getText()
        } ;
    }
}