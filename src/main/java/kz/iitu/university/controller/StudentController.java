package kz.iitu.university.controller;

import kz.iitu.university.dto.StudentRequest;
import kz.iitu.university.entity.Student;
import kz.iitu.university.service.StudentService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

/**Task 4: REST API**/
@RestController
@RequestMapping("/students")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Student createStudent(@RequestBody StudentRequest request) {
        return studentService.createStudent(request);
    }


    @PostMapping("/{studentId}/courses/{courseId}")
    public Student assignCourse(@PathVariable Long studentId,
                                @PathVariable Long courseId) {
        return studentService.assignCourse(studentId, courseId);
    }


    @GetMapping("/{id}")
    public Student getStudent(@PathVariable Long id) {
        return studentService.getStudent(id);
    }
}
