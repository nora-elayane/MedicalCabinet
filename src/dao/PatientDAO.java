package dao;

import database.DatabaseConnection;
import model.Patient;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class PatientDAO {

    public List<Patient> patientsList() throws SQLException {
        List<Patient> patients = new ArrayList<>() ;
        try (
                Connection con = DatabaseConnection.getConnection() ;
                Statement stmt = con.createStatement() ;
                ResultSet data = stmt.executeQuery("SELECT * FROM patients")
                ){
            while(data.next()){
                Patient p = new Patient(data.getInt("id") , data.getString("first_name") , data.getString("last_name")
                        , data.getString("phone"), data.getString("email") , data.getObject("birth_date" , LocalDate.class)  , data.getString("gender") , data.getString("adress") ) ;
                patients.add(p) ;
            }

        }
        return patients ;
    }

    public int addPatient(Patient p ) throws SQLException {
        try(
                Connection conn = DatabaseConnection.getConnection() ;
                PreparedStatement stmt = conn.prepareStatement("INSERT INTO patients(first_name ,last_name , phone , email , birth_date , gender , adress ) VALUES(? , ? , ? , ? , ? , ? , ? )")
                ){
            stmt.setString(1 , p.getFirstName());
            stmt.setString(2 , p.getLastName());
            stmt.setString(3 , p.getPhone());
            stmt.setString(4 , p.getEmail());
            stmt.setObject(5 , p.getBirthDate());
            stmt.setString(6 , p.getGender());
            stmt.setString(7 , p.getAdress());
            return  stmt.executeUpdate() ;

        }
    }

    public int modifyPatient(Patient p) throws SQLException{
        try(
                Connection con = DatabaseConnection.getConnection() ;
                PreparedStatement stmt = con.prepareStatement("UPDATE patients SET first_name = ? , last_name = ? , phone = ? , email = ? , birth_date = ? , gender = ? , adress = ? WHERE id = ?  ")
                ){
            stmt.setString(1 , p.getFirstName());
            stmt.setString(2 , p.getLastName());
            stmt.setString(3 , p.getPhone());
            stmt.setString(4 , p.getEmail());
            stmt.setObject(5 , p.getBirthDate());
            stmt.setString(6 , p.getGender());
            stmt.setString(7 , p.getAdress());
            stmt.setInt(8 , p.getId());

            return stmt.executeUpdate() ;

        }
    }

    public int deletePatient(Patient p ) throws SQLException {
        try(
                Connection con = DatabaseConnection.getConnection() ;
                PreparedStatement stmt = con.prepareStatement("DELETE FROM patients WHERE id = ?")
                ){
                stmt.setInt(1 , p.getId());
                return stmt.executeUpdate() ;
        }
    }

    public List<Patient> search(String part) throws SQLException {
        List<Patient> patients = new ArrayList<>() ;
        try(
                Connection con = DatabaseConnection.getConnection() ;
                PreparedStatement stmt = con.prepareStatement("SELECT * FROM patients WHERE first_name LIKE ? OR last_name LIKE ? ") ;
                ){
            stmt.setString(1 , "%" + part + "%");
            stmt.setString(2 , "%" + part + "%");
            try(ResultSet data = stmt.executeQuery()){
                while(data.next()){
                    Patient p = new Patient(data.getInt("id") , data.getString("first_name") , data.getString("last_name") ,
                            data.getString("phone"), data.getString("email") , data.getObject("birth_date" , LocalDate.class)  , data.getString("gender") , data.getString("adress") ) ;
                    patients.add(p) ;
                }
            }

        }
        return patients ;
    }
}
