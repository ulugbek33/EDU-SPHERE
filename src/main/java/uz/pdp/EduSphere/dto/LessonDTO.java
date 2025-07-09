package uz.pdp.EduSphere.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

/**
 * DTO for {@link uz.pdp.EduSphere.entity.Lesson}
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class LessonDTO implements Serializable {
    private Long id;
    private String title;
    private String content;
    private CourseDTO course;
}