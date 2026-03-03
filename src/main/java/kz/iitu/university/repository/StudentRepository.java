package kz.iitu.university.repository;

import kz.iitu.university.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

/**Task 2**/
public interface StudentRepository extends JpaRepository<Student, Long> {
}
