package uz.pdp.EduSphere.service;

import uz.pdp.EduSphere.dto.AssignmentDTO;
import uz.pdp.EduSphere.dto.SubmissionDTO;

public interface AssignmentService {

    AssignmentDTO createAssignment(Long courseId,AssignmentDTO assignmentDTO);

    }
