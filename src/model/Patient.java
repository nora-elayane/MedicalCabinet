package model;

import java.time.LocalDate;

public class Patient {
    private int id ;
    private String firstName ;
    private String lastName ;
    private String phone ;
    private String email ;
    private LocalDate birthDate ;
    private String gender ;
    private String adress ;

    public Patient(){

    }
    public Patient(int id , String firstName , String lastName , String phone ,String email ,  LocalDate birthDate , String gender , String adress ) {
        this.id = id ;
        this.firstName = firstName ;
        this.lastName = lastName ;
        this.phone = phone ;
        this.email = email ;
        this.birthDate = birthDate ;
        this.gender = gender ;
        this.adress = adress ;
    }
    public Patient(  String firstName , String lastName , String phone ,String email ,  LocalDate birthDate , String gender , String adress ) {
        this.firstName = firstName ;
        this.lastName = lastName ;
        this.phone = phone ;
        this.email = email ;
        this.birthDate = birthDate ;
        this.gender = gender ;
        this.adress = adress ;
    }

    public int getId() {
        return id;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }
    public String getPhone(){
        return phone  ;
    }

    public String getEmail() {
        return email;
    }

    public LocalDate getBirthDate() {
        return birthDate;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getGender() {
        return gender;
    }

    public String getAdress() {
        return adress;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setBirthDate(LocalDate birthDate) {
        this.birthDate = birthDate;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public void setAdress(String adress) {
        this.adress = adress;
    }
}
