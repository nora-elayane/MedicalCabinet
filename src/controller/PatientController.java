package controller;

import exception.ValidationException;
import model.Patient;
import service.PatientService;
import view.MainFrame;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List ;
import javax.swing.*;
import java.sql.SQLException;

public class PatientController {
    private Patient editingPatient = null ;
    private List<Patient> currentPatients = new ArrayList<>() ;
    private PatientService service = new PatientService() ;
    private MainFrame m = new MainFrame() ;
    public PatientController() {
        //ajouter :
    m.getPatientListPanel().getAddButton().addActionListener((e)->{
        m.showFormForAdd();
    });
    //annuler
    m.getPatientFormPanel().getCancelButton().addActionListener((e)->{
        editingPatient = null ;
        m.showList();
    });

        //delete
    m.getPatientListPanel().getDeleteButton().addActionListener((e)->{
      int selectedRow =  m.getPatientListPanel().getTable().getSelectedRow() ;
      if(selectedRow == -1) {
          return;
      }
      int id = (int) m.getPatientListPanel().getTableModel().getValueAt(selectedRow , 0);
      int confirm = JOptionPane.showConfirmDialog(m , "Voulez vous vraiment supprimer ce Patient ? " , "confirmation " , JOptionPane.YES_NO_OPTION) ;
      if(confirm == JOptionPane.YES_OPTION){
          for(Patient patient : currentPatients) {
              if(patient.getId() == id){
                  try{
                      service.deletePatient(patient);
                      this.loadPatients();
                      JOptionPane.showMessageDialog(m , "Patient supprimé avec succé ! ");
                      break;
                  }catch (SQLException  err){
                      JOptionPane.showMessageDialog(m , "Erreur lors de l'execution " + err.getMessage() );
                  }catch (ValidationException v){
                      JOptionPane.showMessageDialog(m , v.getMessage());

                  }
              }
          }
      }
    });

    //ajouter store :
        m.getPatientFormPanel().getSaveButton().addActionListener((e)->{
            Object[] data = m.getPatientFormPanel().getData() ;
           String firstName = data[0].toString();
           String lastName = data[1].toString() ;
           String phone = data[2].toString()  ;
           String email = data[3].toString() ;
           int gender = (int) data[5] ;
           String genre ;
           if(gender == -1) {
               JOptionPane.showMessageDialog(m , "vous avez besoin de choisissez un genre !!");
               return;
           }else if(gender == 0) {
               genre = "M" ;
           }else{
               genre = "F" ;
           }
           String adress = data[6].toString() ;
            try{
                LocalDate birth = LocalDate.parse(data[4].toString()) ;
                Patient p = new Patient(firstName , lastName , phone , email , birth , genre , adress) ;
                if(editingPatient == null) {
                    service.addPatient(p);
                    JOptionPane.showMessageDialog(m , "Patient ajouté avec succé");

                }else{
                    p.setId(editingPatient.getId());
                    service.modifyPatient(p);
                    JOptionPane.showMessageDialog(m , "Patient Modifié avec succé");
                    editingPatient = null ;
                }
                m.getPatientFormPanel().clearForm();
                this.loadPatients();
                m.showList();
            }catch (SQLException s){
                JOptionPane.showMessageDialog(m , s.getMessage());
            }catch (ValidationException v){
                JOptionPane.showMessageDialog(m , v.getMessage());
            }catch(DateTimeParseException t){
                JOptionPane.showMessageDialog(m , "Format de date invalide (AAAA-MM-JJ)");
            }
            catch (Exception er){
                JOptionPane.showMessageDialog(m , er.getMessage());
            }
        });
        // search :
        m.getPatientListPanel().getSearchButton().addActionListener((e)->{
            String part = m.getPatientListPanel().getSearchField().getText() ;
            try{
                List<Patient> result = service.search(part) ;
                m.getPatientListPanel().setPatients(result);
                currentPatients = result;
            }catch (SQLException y) {
                JOptionPane.showMessageDialog(m , y.getMessage());
            }
        });

        //modifier :

        m.getPatientListPanel().getEditButton().addActionListener((e)->{
            int selectedRow =  m.getPatientListPanel().getTable().getSelectedRow() ;
            if(selectedRow == -1) {
                return;
            }
            int id = (int) m.getPatientListPanel().getTableModel().getValueAt(selectedRow , 0);

            for(Patient p : currentPatients) {
                if(p.getId() == id){
                    editingPatient = p ;
                    m.showFormForEdit(p);
                    break;
                }
            }
        });

    }
    public  void loadPatients()  {
        try {
            currentPatients =  service.patientList() ;
            m.getPatientListPanel().setPatients(currentPatients);
        }catch (SQLException e){
            JOptionPane.showMessageDialog(m ,  "Erreur lors du chargement des patients : " + e.getMessage(),
                    "Erreur base de données",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    public MainFrame getM() {
        return m;
    }
}
