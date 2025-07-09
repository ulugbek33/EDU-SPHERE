package uz.pdp.EduSphere.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import uz.pdp.EduSphere.dto.GradeDTO;
import uz.pdp.EduSphere.entity.Grade;
import uz.pdp.EduSphere.entity.ParentStudentLink;
import uz.pdp.EduSphere.entity.Submission;
import uz.pdp.EduSphere.entity.User;
import uz.pdp.EduSphere.enums.StatusEnum;
import uz.pdp.EduSphere.mapper.GradeMapper;
import uz.pdp.EduSphere.repository.GradeRepository;
import uz.pdp.EduSphere.repository.ParentStudentLinkRepository;
import uz.pdp.EduSphere.repository.SubmissionRepository;
import uz.pdp.EduSphere.repository.UserRepository;
import uz.pdp.EduSphere.service.GradeService;

import java.util.List;
import java.util.stream.Collectors;

import static java.util.stream.Collectors.toList;

@Service
@RequiredArgsConstructor
public class GradeServiceImpl implements GradeService {

    private final GradeRepository gradeRepository;
    private final SubmissionRepository submissionRepository;
    private final GradeMapper gradeMapper;
    private final ParentStudentLinkRepository parentStudentLinkRepository;
    private final UserRepository userRepository;

    @Override
    public GradeDTO create(Long submissionId, GradeDTO gradeDTO) {

        Submission submission = submissionRepository.findByIdOrThrow(submissionId);

        Grade grade = new Grade();
        if (submission.getStatus() != StatusEnum.GRADED)
            submission.setStatus(StatusEnum.GRADED);

        grade.setSubmission(submission);
        grade.setGradedAt(gradeDTO.getGradedAt());
        grade.setScore(gradeDTO.getScore());
        grade.setTeacherComment(gradeDTO.getTeacherComment());

        Grade save = gradeRepository.save(grade);

        return gradeMapper.toDTO(save);
    }

    @Override
    public List<GradeDTO> read(Long childId, String parentUserName) {

        User parent = userRepository.findByUsername(parentUserName)
                .orElseThrow(() -> new RuntimeException("Parent user not found"));

        boolean b = parentStudentLinkRepository.existsByParentIdAndStudentId(parent.getId(), childId);
        if (!b)
            throw new RuntimeException("Ushbu o'quvchi sizning farzandingiz emas !!! ");

        List<Grade> grades = gradeRepository.findAllBySubmissionStudentId(childId);

        return grades.stream()
                .map(gradeMapper::toDTO)
                .collect(Collectors.toList());
    }


}
