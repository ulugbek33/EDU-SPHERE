package uz.pdp.EduSphere.mapper;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import uz.pdp.EduSphere.dto.AssignmentDTO;
import uz.pdp.EduSphere.dto.CourseDTO;
import uz.pdp.EduSphere.entity.Assignment;
import uz.pdp.EduSphere.entity.Course;

@Service
@RequiredArgsConstructor
public class AssignmentMapperImpl implements AssignmentMapper {

    private final CourseMapper courseMapper;

    @Override
    public AssignmentDTO toDTO(Assignment assignment) {
        if (assignment == null)
            return null;

        CourseDTO courseDTO = courseMapper.toDTO(assignment.getCourse());

        return new AssignmentDTO(
                assignment.getId(),
                assignment.getTitle(),
                assignment.getDescription(),
                assignment.getDueDate(),
                courseDTO
        );
    }

    @Override
    public Assignment toEntity(AssignmentDTO assignmentDTO) {
        if (assignmentDTO == null)
            return null;

        Course course = courseMapper.toEntity(assignmentDTO.getCourse());

        return new Assignment(
                assignmentDTO.getTitle(),
                assignmentDTO.getDescription(),
                assignmentDTO.getDueDate(),
                course
        );
    }
}
