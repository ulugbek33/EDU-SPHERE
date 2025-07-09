package uz.pdp.EduSphere.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import lombok.*;
import uz.pdp.EduSphere.entity.template.AbsLongEntity;

import java.time.LocalDateTime;


@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
@Entity
public class Grade extends AbsLongEntity {

    @OneToOne
    @JoinColumn(name = "submission_id")
    private Submission submission;

    private Integer score;

    @Column(columnDefinition = "text")
    private String teacherComment;

    private LocalDateTime gradedAt;

}
