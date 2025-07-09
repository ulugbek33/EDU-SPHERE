package uz.pdp.EduSphere.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import uz.pdp.EduSphere.dto.SubmissionDTO;
import uz.pdp.EduSphere.entity.Assignment;
import uz.pdp.EduSphere.entity.Submission;
import uz.pdp.EduSphere.mapper.SubmissionMapper;
import uz.pdp.EduSphere.repository.AssignmentRepository;
import uz.pdp.EduSphere.repository.SubmissionRepository;
import uz.pdp.EduSphere.service.SubmissionService;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class SubmissionServiceImpl implements SubmissionService {

    private final SubmissionRepository submissionRepository;
    private final SubmissionMapper submissionMapper;
    private final AssignmentRepository assignmentRepository;

    @Override
    public List<SubmissionDTO> readAll(Long assignmentId) {

        List<Submission> submissions = submissionRepository.findByAssignmentId(assignmentId);

        return submissions.stream()
                .map(submissionMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public SubmissionDTO create(Long assignmentId, SubmissionDTO submissionDTO) {

        Assignment assignment = assignmentRepository.findById(assignmentId)
                .orElseThrow(() -> new IllegalArgumentException("Assignment not found"));

        if (assignment.getDueDate().isBefore(LocalDateTime.now())) {
            throw new RuntimeException("Vazifa muhlati tugab bo'lgan !!!");
        }

        Submission submission = submissionMapper.toEntity(submissionDTO);

        submissionRepository.save(submission);

        return submissionMapper.toDTO(submission);
    }

}
