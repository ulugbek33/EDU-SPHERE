package uz.pdp.EduSphere.entity;

import jakarta.persistence.*;
import lombok.*;
import uz.pdp.EduSphere.entity.template.AbsLongEntity;

import java.time.LocalDateTime;


@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
@Entity
public class Assignment extends AbsLongEntity {

    private String title;

    @Column(columnDefinition = "text")
    private String description;

    private LocalDateTime dueDate;

    @ManyToOne(fetch = FetchType.LAZY)
    @ToString.Exclude
    @JoinColumn(name = "course_id")
    private Course course;
    
}
