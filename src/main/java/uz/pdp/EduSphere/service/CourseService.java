package uz.pdp.EduSphere.service;

import uz.pdp.EduSphere.dto.CourseDTO;
import uz.pdp.EduSphere.projection.GradeavgProjection;

import java.util.List;

public interface CourseService {

    List<CourseDTO> getMyCourses();

    List<GradeavgProjection> read(Long courseId);

}
