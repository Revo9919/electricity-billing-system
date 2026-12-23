package electricitybsystem;
import java.util.*;
public class User {
    
private int ID;
private String email;
private String password;  
private String fullName;
private char gender;
private int phone;

    public User(int ID, String email, String password, String fullName, char gender, int phone) {
        this.ID = ID;
        this.email = email;
        this.password = password;
        this.fullName = fullName;
        this.gender = gender;
        this.phone = phone;
    }

    public User(int ID) {
        this.ID = ID;
    }

    public User(int ID, String email, String fullName, char gender, int phone) {
        this.ID = ID;
        this.email = email;
        this.fullName = fullName;
        this.gender = gender;
        this.phone = phone;
    }
    

    public int getID() {
        return ID;
    }

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }

    public String getFullName() {
        return fullName;
    }

    public char getGender() {
        return gender;
    }

    public int getPhone() {
        return phone;
    }

    public void setID(int ID) {
        this.ID = ID;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public void setGender(char gender) {
        this.gender = gender;
    }

    public void setPhone(int phone) {
        this.phone = phone;
    }
    
    
    
    public void addUser() {
        // Logic to add user
    }

    public void removeUser() {
        // Logic to remove user
    }

    
    
}



