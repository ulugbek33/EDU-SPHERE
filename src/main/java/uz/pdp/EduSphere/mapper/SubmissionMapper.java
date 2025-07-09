package uz.pdp.EduSphere.mapper;

import uz.pdp.EduSphere.dto.SubmissionDTO;
import uz.pdp.EduSphere.entity.Submission;

public interface SubmissionMapper {
    SubmissionDTO toDTO(Submission submission);
    Submission toEntity(SubmissionDTO submissionDTO);

}
