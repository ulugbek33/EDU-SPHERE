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
public class Course extends AbsLongEntity {

    private String name;

    @Column(columnDefinition = "text")
    private String description;

    @ManyToOne(fetch = FetchType.LAZY)
    @ToString.Exclude
    @JoinColumn(name = "teacher_id")
    private User teacher;

}
