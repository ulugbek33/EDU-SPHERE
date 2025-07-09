package uz.pdp.EduSphere.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import uz.pdp.EduSphere.entity.Lesson;

public interface LessonRepository extends JpaRepository<Lesson, Long> {
}