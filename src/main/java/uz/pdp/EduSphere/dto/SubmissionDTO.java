package uz.pdp.EduSphere.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import uz.pdp.EduSphere.enums.StatusEnum;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * DTO for {@link uz.pdp.EduSphere.entity.Submission}
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class SubmissionDTO implements Serializable {
    private Long id;
    private AssignmentDTO assignment;
    private UserDTO student;
    private String submissionComment;
    private LocalDateTime submittedAt;
    private StatusEnum status;
}