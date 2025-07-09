package uz.pdp.EduSphere.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import uz.pdp.EduSphere.dto.CourseDTO;
import uz.pdp.EduSphere.projection.GradeavgProjection;
import uz.pdp.EduSphere.service.CourseService;

import java.util.List;

@RequiredArgsConstructor
@RequestMapping("/api/my")
@RestController
public class CourseController {

    private final CourseService courseService;

    @GetMapping("/courses")
    @PreAuthorize("hasRole('STUDENT')")
    public List<CourseDTO> getCourses() {
        return courseService.getMyCourses();
    }

    @GetMapping("/reports/courses/{courseId}/performance")
    @PreAuthorize("hasRole('ADMIN')")
    public  List<GradeavgProjection> getPerformance(@PathVariable Long courseId) {
        return courseService.read(courseId);
    }

}
