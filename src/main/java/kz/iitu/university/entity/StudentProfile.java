package kz.iitu.university.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import java.time.LocalDate;

/**Task 1**/
@Entity
@Table(name = "student_profiles")
public class StudentProfile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String address;

    private String phone;

    private LocalDate birthDate;

    // One-to-One

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "student_id", nullable = false)
    @JsonBackReference("student-profile")  // back-reference: excluded from JSON
    private Student student;



    public Long getId()                    { return id; }
    public void setId(Long id)             { this.id = id; }

    public String getAddress()             { return address; }
    public void setAddress(String a)       { this.address = a; }

    public String getPhone()               { return phone; }
    public void setPhone(String p)         { this.phone = p; }

    public LocalDate getBirthDate()        { return birthDate; }
    public void setBirthDate(LocalDate d)  { this.birthDate = d; }

    public Student getStudent()            { return student; }
    public void setStudent(Student s)      { this.student = s; }
}
