package uz.pdp.EduSphere.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.Value;
import uz.pdp.EduSphere.enums.RoleEnum;

import java.io.Serializable;

/**
 * DTO for {@link uz.pdp.EduSphere.entity.User}
 */
@AllArgsConstructor
@NoArgsConstructor
@Data
public class UserDTO implements Serializable {
    private Long id;
    private String fullName;
    private String email;
    private RoleEnum role;
    private String password;
}