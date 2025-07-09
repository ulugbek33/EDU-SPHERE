package uz.pdp.EduSphere.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import uz.pdp.EduSphere.dto.AssignmentDTO;
import uz.pdp.EduSphere.dto.CourseDTO;
import uz.pdp.EduSphere.dto.SubmissionDTO;
import uz.pdp.EduSphere.service.AssignmentService;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class AssignmentController {

    private final AssignmentService assignmentService;

    @PostMapping("/courses/{courseId}/assignments")
    @PreAuthorize("hasRole('TEACHER')")
    public AssignmentDTO addAssignment(@PathVariable Long courseId, @RequestBody AssignmentDTO assignmentDTO) {
        return assignmentService.createAssignment(courseId, assignmentDTO);
    }

}

