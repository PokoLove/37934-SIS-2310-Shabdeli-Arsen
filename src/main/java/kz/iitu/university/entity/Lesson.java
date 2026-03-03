package kz.iitu.university.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;

/**Task 1**/
@Entity
@Table(name = "lessons")
public class Lesson {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String topic;

    @Column(nullable = false)
    private Integer duration;   // minutes

    //Many-to-One
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "course_id", nullable = false)
    @JsonBackReference("course-lessons")  // prevents infinite recursion
    private Course course;


    public Long getId()                  { return id; }
    public void setId(Long id)           { this.id = id; }

    public String getTopic()             { return topic; }
    public void setTopic(String t)       { this.topic = t; }

    public Integer getDuration()         { return duration; }
    public void setDuration(Integer d)   { this.duration = d; }

    public Course getCourse()            { return course; }
    public void setCourse(Course c)      { this.course = c; }
}
