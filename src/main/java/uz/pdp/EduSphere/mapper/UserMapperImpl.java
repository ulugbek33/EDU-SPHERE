package uz.pdp.EduSphere.mapper;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import uz.pdp.EduSphere.dto.UserDTO;
import uz.pdp.EduSphere.entity.User;

@Service
@RequiredArgsConstructor
public class UserMapperImpl implements UserMapper {

    @Override
    public UserDTO toDTO(User user) {
        if (user == null)
            return null;

        return new UserDTO(
                user.getId(),
                user.getFullName(),
                user.getEmail(),
                user.getRole(),
                user.getPassword()
        );
    }

    @Override
    public User toEntity(UserDTO userDTO) {
        return null;
    }
}
