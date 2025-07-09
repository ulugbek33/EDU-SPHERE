package uz.pdp.EduSphere.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import uz.pdp.EduSphere.entity.Assignment;

public interface AssignmentRepository extends JpaRepository<Assignment, Long> {
}