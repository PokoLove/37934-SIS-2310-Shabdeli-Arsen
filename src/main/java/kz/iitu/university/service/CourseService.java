package kz.iitu.university.service;

import kz.iitu.university.dto.CourseRequest;
import kz.iitu.university.dto.LessonRequest;
import kz.iitu.university.entity.Course;
import kz.iitu.university.entity.Lesson;
import kz.iitu.university.repository.CourseRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**Task 3:**/
@Service
@Transactional
public class CourseService {

    private final CourseRepository courseRepository;

    public CourseService(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    public Course createCourse(CourseRequest req) {
        Course course = new Course();
        course.setTitle(req.getTitle());
        course.setCredits(req.getCredits());
        return courseRepository.save(course);
    }

    public Course addLesson(Long courseId, LessonRequest req) {
        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new RuntimeException("Course not found: " + courseId));

        Lesson lesson = new Lesson();
        lesson.setTopic(req.getTopic());
        lesson.setDuration(req.getDuration());

        course.addLesson(lesson);

        return courseRepository.save(course);
    }

    @Transactional(readOnly = true)
    public Course getCourse(Long id) {
        return courseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Course not found: " + id));
    }
}
