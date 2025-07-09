package uz.pdp.EduSphere.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * DTO for {@link uz.pdp.EduSphere.entity.Grade}
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class GradeDTO implements Serializable {
    private Long id;
    private Long submissionId;
    private Integer score;
    private String teacherComment;
    private LocalDateTime gradedAt;
}