package uz.pdp.EduSphere.mapper;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import uz.pdp.EduSphere.dto.CourseDTO;
import uz.pdp.EduSphere.dto.UserDTO;
import uz.pdp.EduSphere.entity.Course;
import uz.pdp.EduSphere.entity.User;

@Service
@RequiredArgsConstructor
public class CourseMapperImpl implements CourseMapper {

    private final UserMapper userMapper;

    @Override
    public CourseDTO toDTO(Course course) {
        UserDTO userDTO = userMapper.toDTO(course.getTeacher());
        return new CourseDTO(
                course.getId(),
                course.getName(),
                course.getDescription(),
                userDTO
        );
    }

    @Override
    public Course toEntity(CourseDTO courseDTO) {
        return null;
    }
}
