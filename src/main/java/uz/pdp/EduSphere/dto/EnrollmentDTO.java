package uz.pdp.EduSphere.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDate;

/**
 * DTO for {@link uz.pdp.EduSphere.entity.Enrollment}
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class EnrollmentDTO implements Serializable {
    private Long id;
    private UserDTO student;
    private CourseDTO course;
    private LocalDate enrollmentDate;
}