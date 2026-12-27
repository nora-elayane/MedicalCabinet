package view;

import model.Patient;

import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame {
    private  final CardLayout cardLayout = new CardLayout() ;
    private final JPanel cardsPanel = new JPanel(cardLayout) ;
    private final PatientListPanel patientListPanel = new PatientListPanel() ;
    private final PatientFormPanel patientFormPanel = new PatientFormPanel() ;
    private static final String CARD_LIST = "LIST" ;
    private static final String CARD_FORM = "FORM" ;

  public MainFrame() {
      super("Medical Cabinet");
      setDefaultCloseOperation( EXIT_ON_CLOSE) ;
      setSize(1300 , 550);
      setLocationRelativeTo(null);
      cardsPanel.add(patientListPanel , CARD_LIST) ;
      cardsPanel.add(patientFormPanel , CARD_FORM) ;
      add(cardsPanel , BorderLayout.CENTER) ;
      cardLayout.show(cardsPanel , CARD_LIST);

  }

    public PatientListPanel getPatientListPanel() {
        return patientListPanel;
    }
    public PatientFormPanel getPatientFormPanel() {
      return patientFormPanel ;
    }

    public void showList() {
      cardLayout.show(cardsPanel , CARD_LIST);
  }
  public void showFormForAdd() {
      patientFormPanel.clearForm();
      patientFormPanel.getTitleLabel().setText("Ajouter Patient : ");
      cardLayout.show(cardsPanel , CARD_FORM );
  }
  public void showFormForEdit(Patient p ) {
      cardLayout.show(cardsPanel , CARD_FORM);
      patientFormPanel.getTitleLabel().setText("Modifier Patient : ");
      patientFormPanel.getNomField().setText(p.getLastName());
      patientFormPanel.getPrenomField().setText(p.getFirstName());
      patientFormPanel.getTelephoneField().setText(p.getPhone());
      patientFormPanel.getEmailField().setText(p.getEmail());
      patientFormPanel.getAdresseField().setText(p.getAdress());
      patientFormPanel.getBirthDateField().setText( p.getBirthDate().toString());
      if(p.getGender().equals("M")){
          patientFormPanel.getGenderCombo().setSelectedIndex(0) ;
      }else{
          patientFormPanel.getGenderCombo().setSelectedIndex(1) ;

      }
  }
}
