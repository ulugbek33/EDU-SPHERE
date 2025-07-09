package uz.pdp.EduSphere.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import uz.pdp.EduSphere.dto.GradeDTO;
import uz.pdp.EduSphere.service.GradeService;

import java.security.Principal;
import java.util.List;

@RequiredArgsConstructor
@RequestMapping("/api")
@RestController
public class GradeController {

    private final GradeService gradeService;

    @GetMapping("/my-children/{childId}/grades")
    @PreAuthorize("hasRole('PARENT')")
    public List<GradeDTO> readAllChildren(@PathVariable Long childId, Principal principal) {
        return gradeService.read(childId, principal.getName());
    }


    @PostMapping("/submissions/{submissionId}/grade")
    @PreAuthorize("hasRole('TEACHER')")
    public GradeDTO submission(@PathVariable Long submissionId, @RequestBody GradeDTO gradeDTO) {
        return gradeService.create(submissionId, gradeDTO);
    }

}
