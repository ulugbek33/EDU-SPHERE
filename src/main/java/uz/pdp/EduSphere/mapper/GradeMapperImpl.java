package uz.pdp.EduSphere.mapper;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import uz.pdp.EduSphere.dto.GradeDTO;
import uz.pdp.EduSphere.entity.Grade;

@Service
@RequiredArgsConstructor
public class GradeMapperImpl implements GradeMapper {

    private final SubmissionMapper submissionMapper;

    @Override
    public GradeDTO toDTO(Grade grade) {
        return new GradeDTO(
                grade.getId(),
                grade.getSubmission().getId(),
                grade.getScore(),
                grade.getTeacherComment(),
                grade.getGradedAt()
        );
    }

    @Override
    public Grade toEntity(GradeDTO gradeDTO) {

        return null;
//                Grade(
//                gradeDTO.getSubmissionId(),
//                gradeDTO.getScore(),
//                gradeDTO.getTeacherComment(),
//                gradeDTO.getGradedAt()
//        );
    }
}
