package uz.pdp.EduSphere.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * DTO for {@link uz.pdp.EduSphere.entity.Assignment}
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class AssignmentDTO implements Serializable {
    private Long id;
    private String title;
    private String description;
    private LocalDateTime dueDate;
    private CourseDTO course;
}