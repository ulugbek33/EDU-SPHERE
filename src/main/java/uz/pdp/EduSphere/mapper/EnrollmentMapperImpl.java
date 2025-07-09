package uz.pdp.EduSphere.mapper;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import uz.pdp.EduSphere.dto.CourseDTO;
import uz.pdp.EduSphere.dto.EnrollmentDTO;
import uz.pdp.EduSphere.dto.UserDTO;
import uz.pdp.EduSphere.entity.Enrollment;

@Service
@RequiredArgsConstructor
public class EnrollmentMapperImpl implements EnrollmentMapper {

    private final CourseMapper courseMapper;
    private final UserMapper userMapper;

    @Override
    public EnrollmentDTO toDTO(Enrollment enrollment) {
        CourseDTO courseDTO = courseMapper.toDTO(enrollment.getCourse());
        UserDTO userDTO = userMapper.toDTO(enrollment.getStudent());

        return new EnrollmentDTO(
                enrollment.getId(),
                userDTO,
                courseDTO,
                enrollment.getEnrollmentDate()
        );
    }
}
