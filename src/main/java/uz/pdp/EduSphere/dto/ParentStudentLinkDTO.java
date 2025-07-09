package uz.pdp.EduSphere.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

/**
 * DTO for {@link uz.pdp.EduSphere.entity.ParentStudentLink}
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class ParentStudentLinkDTO implements Serializable {
    private Long id;
    private UserDTO parent;
    private UserDTO student;
}