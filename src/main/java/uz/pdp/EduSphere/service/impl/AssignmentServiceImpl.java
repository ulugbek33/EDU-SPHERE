package uz.pdp.EduSphere.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import uz.pdp.EduSphere.dto.AssignmentDTO;
import uz.pdp.EduSphere.entity.Assignment;
import uz.pdp.EduSphere.entity.Course;
import uz.pdp.EduSphere.mapper.AssignmentMapper;
import uz.pdp.EduSphere.repository.AssignmentRepository;
import uz.pdp.EduSphere.repository.CourseRepository;
import uz.pdp.EduSphere.service.AssignmentService;

@Service
@RequiredArgsConstructor
public class AssignmentServiceImpl implements AssignmentService {

    private final CourseRepository courseRepository;
    private final AssignmentMapper assignmentMapper;
    private final AssignmentRepository assignmentRepository;

    @Override
    @Transactional
    public AssignmentDTO createAssignment(Long courseId, AssignmentDTO assignmentDTO) {

        Course course = courseRepository.findByIdOrThrow(courseId);

        Assignment assignment = assignmentMapper.toEntity(assignmentDTO);
        assignment.setCourse(course);

        Assignment save = assignmentRepository.save(assignment);

        return assignmentMapper.toDTO(save);
    }

}
