package uz.pdp.EduSphere.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import uz.pdp.EduSphere.entity.Course;

public interface CourseRepository extends JpaRepository<Course, Long> {

    default Course findByIdOrThrow(Long id) {
        return findById(id)
                .orElseThrow(() -> new RuntimeException("Course not found"));
    }
}