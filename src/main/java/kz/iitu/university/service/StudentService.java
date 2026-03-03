package kz.iitu.university.service;

import kz.iitu.university.dto.StudentRequest;
import kz.iitu.university.entity.Course;
import kz.iitu.university.entity.Student;
import kz.iitu.university.entity.StudentProfile;
import kz.iitu.university.repository.CourseRepository;
import kz.iitu.university.repository.StudentRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**Task 3:**/
@Service
@Transactional
public class StudentService {

    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;

    public StudentService(StudentRepository studentRepository,
                          CourseRepository courseRepository) {
        this.studentRepository = studentRepository;
        this.courseRepository  = courseRepository;
    }

    public Student createStudent(StudentRequest req) {
        Student student = new Student();
        student.setFirstName(req.getFirstName());
        student.setLastName(req.getLastName());
        student.setEmail(req.getEmail());

        if (req.getAddress() != null || req.getPhone() != null || req.getBirthDate() != null) {
            StudentProfile profile = new StudentProfile();
            profile.setAddress(req.getAddress());
            profile.setPhone(req.getPhone());
            profile.setBirthDate(req.getBirthDate());

            student.setProfile(profile);
        }

        return studentRepository.save(student);
    }

    public Student assignCourse(Long studentId, Long courseId) {
        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new RuntimeException("Student not found: " + studentId));
        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new RuntimeException("Course not found: " + courseId));

        student.addCourse(course);

        return studentRepository.save(student);
    }

    @Transactional(readOnly = true)
    public Student getStudent(Long id) {
        return studentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found: " + id));
    }

    public void deleteStudent(Long id) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found: " + id));

        for (Course course : student.getCourses()) {
            course.getStudents().remove(student);
        }
        student.getCourses().clear();

        studentRepository.delete(student);
    }
}
