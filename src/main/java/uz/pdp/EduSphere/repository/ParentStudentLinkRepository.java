package uz.pdp.EduSphere.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import uz.pdp.EduSphere.entity.ParentStudentLink;

import java.util.List;

public interface ParentStudentLinkRepository extends JpaRepository<ParentStudentLink, Long> {

    boolean existsByParentIdAndStudentId(Long parentId, Long studentId);

}