package uz.pdp.EduSphere.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import uz.pdp.EduSphere.entity.Grade;
import uz.pdp.EduSphere.entity.ParentStudentLink;
import uz.pdp.EduSphere.projection.GradeavgProjection;

import java.util.List;

public interface GradeRepository extends JpaRepository<Grade, Long> {

    List<Grade> findAllBySubmissionStudentId(Long studentId);


    @Query(value = """
                        select s.student.id as studentId,
                        s.student.fullName as studentName,
                        avg(g.score) as avgScore
                       from Grade g
                       join g.submission s
                       join s.assignment a
                       where a.course.id = :courseId
                       group by s.student.id, s.student.fullName                                        
            """, nativeQuery = true)
    List<GradeavgProjection> getAll(@Param("courseId") Long courseId);
}