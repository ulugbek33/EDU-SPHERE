package uz.pdp.EduSphere.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import uz.pdp.EduSphere.entity.Submission;

import java.util.List;

public interface SubmissionRepository extends JpaRepository<Submission, Long> {

    List<Submission> findByAssignmentId(Long assignmentId);

    default Submission findByIdOrThrow(Long id) {
        return findById(id)
                .orElseThrow(() -> new RuntimeException("Submission not found"));
    }
}