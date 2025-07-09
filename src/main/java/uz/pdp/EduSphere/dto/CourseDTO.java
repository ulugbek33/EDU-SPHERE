package uz.pdp.EduSphere.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

/**
 * DTO for {@link uz.pdp.EduSphere.entity.Course}
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class CourseDTO implements Serializable {
    private Long id;
    private String name;
    private String description;
    private UserDTO teacher;
}