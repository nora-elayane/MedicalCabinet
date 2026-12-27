package service;

import dao.PatientDAO;
import exception.ValidationException;
import model.Patient;

import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class PatientService {
    private final PatientDAO pDao ;
    private static final Pattern phonePattern = Pattern.compile("^0[5-7]\\d{8}$") ;
    private static final Pattern emailPattern = Pattern.compile("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$") ;
    public PatientService() {
        this.pDao = new PatientDAO() ;
    }

    public List<Patient> patientList() throws SQLException {
        return pDao.patientsList() ;
    }

    private void validateAndNormalize(Patient p) throws ValidationException{
        if(p == null) throw new ValidationException("Patient introuvable.") ;
        if(p.getEmail() == null || p.getEmail().isBlank()) throw new ValidationException("Email est indispensable ! ") ;
        if(p.getPhone() == null || p.getPhone().isBlank()) throw new ValidationException("Phone est indispensable ! ") ;
        if(p.getFirstName() == null || p.getFirstName().isBlank() ) throw new ValidationException("prenom est indispensable ! ") ;
        if(p.getLastName() == null || p.getLastName().isBlank() ) throw new ValidationException("Nom est indispensable ! ") ;
        if(p.getBirthDate() == null || p.getBirthDate().isAfter(LocalDate.now()) ) throw new ValidationException("Date est invalid ");
        if(p.getGender() == null || p.getGender().isBlank()) throw new ValidationException("Genre est indispensable ");



        p.setEmail(p.getEmail().toLowerCase().trim()) ;
        p.setPhone(p.getPhone().trim());
        p.setFirstName(p.getFirstName().trim());
        p.setLastName(p.getLastName().trim());


        Matcher match = phonePattern.matcher(p.getPhone()) ;
        Matcher matchEmail = emailPattern.matcher(p.getEmail()) ;

        if(!match.matches()) throw new ValidationException("invalid phone") ;
        if(!matchEmail.matches()) throw new ValidationException("invalid Email") ;
        if(p.getAdress() == null || p.getAdress().isBlank()) {
            p.setAdress(null);
        }else{
            p.setAdress(p.getAdress().trim());
        }

    }

    public void addPatient(Patient p ) throws ValidationException ,SQLException {
            validateAndNormalize(p);
            pDao.addPatient(p) ;

        }

        public void deletePatient(Patient p ) throws ValidationException ,  SQLException{
            if(p == null) throw new ValidationException("Patient introuvable.") ;
            if((p.getId() <= 0)) {
                throw new ValidationException("id introuvable !!") ;
            }
            pDao.deletePatient(p) ;
        }

        public void modifyPatient(Patient p ) throws SQLException , ValidationException {
            validateAndNormalize(p) ;
            if((p.getId() <= 0)) {
                throw new ValidationException("Identifiant patient invalide !") ;
            }
            pDao.modifyPatient(p) ;
        }

    public List<Patient> search(String part) throws SQLException {
       return pDao.search(part) ;
    }


    }



