package uz.pdp.EduSphere.entity;

import jakarta.persistence.*;
import lombok.*;
import uz.pdp.EduSphere.entity.template.AbsLongEntity;
import uz.pdp.EduSphere.enums.StatusEnum;

import java.time.LocalDateTime;

@AllArgsConstructor
@NoArgsConstructor
@ToString
@Getter
@Setter
@Entity
public class Submission extends AbsLongEntity {

    @ManyToOne(fetch = FetchType.LAZY)
    @ToString.Exclude
    @JoinColumn(name = "assignment_id")
    private Assignment assignment;

    @ManyToOne(fetch = FetchType.LAZY)
    @ToString.Exclude
    @JoinColumn(name = "student_id")
    private User student;

    @Column(columnDefinition = "text")
    private String submissionComment;

    private LocalDateTime submittedAt;

    @Enumerated(EnumType.STRING)
    private StatusEnum status;


}
