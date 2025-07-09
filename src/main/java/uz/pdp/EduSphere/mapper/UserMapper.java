package uz.pdp.EduSphere.mapper;

import uz.pdp.EduSphere.dto.UserDTO;
import uz.pdp.EduSphere.entity.User;


public interface UserMapper {

    UserDTO toDTO(User user);
    User toEntity(UserDTO userDTO);
}
