package surya.project.sms_backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import surya.project.sms_backend.entity.Student;

public interface StudentRepository extends JpaRepository<Student, Long> {

}
