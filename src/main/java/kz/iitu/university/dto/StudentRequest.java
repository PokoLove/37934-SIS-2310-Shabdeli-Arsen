package kz.iitu.university.dto;

import java.time.LocalDate;

public class StudentRequest {
    private String firstName;
    private String lastName;
    private String email;
    private String address;
    private String phone;
    private LocalDate birthDate;

    public String getFirstName()          { return firstName; }
    public void setFirstName(String n)    { this.firstName = n; }

    public String getLastName()           { return lastName; }
    public void setLastName(String n)     { this.lastName = n; }

    public String getEmail()              { return email; }
    public void setEmail(String e)        { this.email = e; }

    public String getAddress()            { return address; }
    public void setAddress(String a)      { this.address = a; }

    public String getPhone()              { return phone; }
    public void setPhone(String p)        { this.phone = p; }

    public LocalDate getBirthDate()       { return birthDate; }
    public void setBirthDate(LocalDate d) { this.birthDate = d; }
}