package kz.iitu.university.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

/**Task 1**/
@Entity
@Table(name = "courses")
public class Course {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    @Column(nullable = false)
    private Integer credits;

    //Many-to-Many
    @ManyToMany(mappedBy = "courses")
    @JsonBackReference("student-courses")  // prevents infinite recursion
    private List<Student> students = new ArrayList<>();

    //One-to-Many

    @OneToMany(mappedBy = "course", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonManagedReference("course-lessons")
    private List<Lesson> lessons = new ArrayList<>();


    public void addLesson(Lesson lesson) {
        lessons.add(lesson);
        lesson.setCourse(this);
    }


    public Long getId()                    { return id; }
    public void setId(Long id)             { this.id = id; }

    public String getTitle()               { return title; }
    public void setTitle(String t)         { this.title = t; }

    public Integer getCredits()            { return credits; }
    public void setCredits(Integer c)      { this.credits = c; }

    public List<Student> getStudents()     { return students; }
    public void setStudents(List<Student> s){ this.students = s; }

    public List<Lesson> getLessons()       { return lessons; }
    public void setLessons(List<Lesson> l) { this.lessons = l; }
}
