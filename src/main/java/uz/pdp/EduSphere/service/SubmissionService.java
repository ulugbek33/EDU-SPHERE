package uz.pdp.EduSphere.service;

import uz.pdp.EduSphere.dto.SubmissionDTO;

import java.util.List;

public interface SubmissionService {

    List<SubmissionDTO> readAll(Long assignmentId);

    SubmissionDTO create(Long assignmentId, SubmissionDTO submissionDTO);

}
