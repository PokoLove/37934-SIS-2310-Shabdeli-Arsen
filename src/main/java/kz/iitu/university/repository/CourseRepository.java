package kz.iitu.university.repository;

import kz.iitu.university.entity.Course;
import kz.iitu.university.service.CourseService;
import org.springframework.data.jpa.repository.JpaRepository;

/**Task 2**/

public interface CourseRepository extends JpaRepository<Course, Long> {
}


