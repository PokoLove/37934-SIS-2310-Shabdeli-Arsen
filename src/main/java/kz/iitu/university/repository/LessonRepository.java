package kz.iitu.university.repository;

import kz.iitu.university.entity.Lesson;
import org.springframework.data.jpa.repository.JpaRepository;

/**Task 2**/
public interface LessonRepository extends JpaRepository<Lesson, Long> {
}
