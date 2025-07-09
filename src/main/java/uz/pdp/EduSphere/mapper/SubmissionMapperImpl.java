package uz.pdp.EduSphere.mapper;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import uz.pdp.EduSphere.dto.AssignmentDTO;
import uz.pdp.EduSphere.dto.SubmissionDTO;
import uz.pdp.EduSphere.dto.UserDTO;
import uz.pdp.EduSphere.entity.Assignment;
import uz.pdp.EduSphere.entity.Submission;
import uz.pdp.EduSphere.entity.User;

@Service
@RequiredArgsConstructor
public class SubmissionMapperImpl implements SubmissionMapper {

    private final AssignmentMapper assignmentMapper;
    private final UserMapper userMapper;

    @Override
    public SubmissionDTO toDTO(Submission submission) {

        if (submission == null)
            return null;

        AssignmentDTO assignmentDTO = assignmentMapper.toDTO(submission.getAssignment());
        UserDTO userDTO = userMapper.toDTO(submission.getStudent());

        return new SubmissionDTO(
                submission.getId(),
                assignmentDTO,
                userDTO,
                submission.getSubmissionComment(),
                submission.getSubmittedAt(),
                submission.getStatus()
        );
    }

    @Override
    public Submission toEntity(SubmissionDTO submissionDTO) {
        if (submissionDTO == null)
            return null;

        Assignment assignment = assignmentMapper.toEntity(submissionDTO.getAssignment());
        User student = userMapper.toEntity(submissionDTO.getStudent());

        return new Submission(
                assignment,
                student,
                submissionDTO.getSubmissionComment(),
                submissionDTO.getSubmittedAt(),
                submissionDTO.getStatus()
        );
    }
}
