package uz.pdp.EduSphere.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import uz.pdp.EduSphere.dto.SubmissionDTO;
import uz.pdp.EduSphere.service.SubmissionService;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/assignments")
public class SubmissionServiceController {

    private final SubmissionService submissionService;

    @GetMapping("/{assignmentId}/submissions")
    @PreAuthorize("hasRole('TEACHER')")
    public List<SubmissionDTO> read(@PathVariable Long assignmentId) {
        return submissionService.readAll(assignmentId);
    }


    @PostMapping("/{assignmentId}/submit")
    @PreAuthorize("hasRole('STUDENT')")
    public SubmissionDTO submit(@PathVariable Long assignmentId, @RequestBody SubmissionDTO submissionDTO) {
        return submissionService.create(assignmentId, submissionDTO);
    }

}



