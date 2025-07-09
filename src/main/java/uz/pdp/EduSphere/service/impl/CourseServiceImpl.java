package uz.pdp.EduSphere.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import uz.pdp.EduSphere.dto.CourseDTO;
import uz.pdp.EduSphere.entity.Enrollment;
import uz.pdp.EduSphere.entity.User;
import uz.pdp.EduSphere.mapper.CourseMapper;
import uz.pdp.EduSphere.projection.GradeavgProjection;
import uz.pdp.EduSphere.repository.EnrollmentRepository;
import uz.pdp.EduSphere.repository.GradeRepository;
import uz.pdp.EduSphere.repository.UserRepository;
import uz.pdp.EduSphere.service.CourseService;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CourseServiceImpl implements CourseService {

    private final EnrollmentRepository enrollmentRepository;
    private final UserRepository userRepository;
    private final CourseMapper courseMapper;
    private final GradeRepository gradeRepository;

    @Override
    public List<CourseDTO> getMyCourses() {

        String username = SecurityContextHolder.getContext().getAuthentication().getName();

        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        List<Enrollment> enrollments = enrollmentRepository
                .findByStudentId(user.getId());

        return enrollments.stream()
                .map(enrollment -> courseMapper.toDTO(enrollment.getCourse()))
                .collect(Collectors.toList());
    }

    @Override
    public List<GradeavgProjection> read(Long courseId) {

        return gradeRepository.getAll(courseId);
    }

}
