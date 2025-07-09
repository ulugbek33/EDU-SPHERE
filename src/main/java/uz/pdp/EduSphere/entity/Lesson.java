package uz.pdp.EduSphere.entity;

import jakarta.persistence.*;
import lombok.*;
import uz.pdp.EduSphere.entity.template.AbsLongEntity;


@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
@Entity
public class Lesson extends AbsLongEntity {

    private String title;

    @Column(columnDefinition = "text")
    private String content;

    @ManyToOne(fetch = FetchType.LAZY)
    @ToString.Exclude
    @JoinColumn(name = "course_id")
    private Course course;


}
