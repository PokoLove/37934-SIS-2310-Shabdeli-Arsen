package kz.iitu.university.entity;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

/** Task 1**/
@Entity
@Table(name = "students")
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String firstName;

    @Column(nullable = false)
    private String lastName;

    @Column(nullable = false, unique = true)
    private String email;


    @OneToOne(mappedBy = "student", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    @JsonManagedReference("student-profile")   // prevents infinite recursion
    private StudentProfile profile;

    @ManyToMany(cascade = {CascadeType.PERSIST, CascadeType.MERGE})
    @JoinTable(
            name = "student_course",
            joinColumns        = @JoinColumn(name = "student_id"),
            inverseJoinColumns = @JoinColumn(name = "course_id")
    )
    @JsonManagedReference("student-courses")
    private List<Course> courses = new ArrayList<>();


    public void setProfile(StudentProfile profile) {
        this.profile = profile;
        if (profile != null) {
            profile.setStudent(this);
        }
    }


    public void addCourse(Course course) {
        this.courses.add(course);
        course.getStudents().add(this);
    }



    public Long getId()                   { return id; }
    public void setId(Long id)            { this.id = id; }

    public String getFirstName()          { return firstName; }
    public void setFirstName(String n)    { this.firstName = n; }

    public String getLastName()           { return lastName; }
    public void setLastName(String n)     { this.lastName = n; }

    public String getEmail()              { return email; }
    public void setEmail(String e)        { this.email = e; }

    public StudentProfile getProfile()    { return profile; }

    public List<Course> getCourses()      { return courses; }
    public void setCourses(List<Course> c){ this.courses = c; }
}
