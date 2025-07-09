package uz.pdp.EduSphere.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import uz.pdp.EduSphere.dto.CourseDTO;
import uz.pdp.EduSphere.entity.Course;

//@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface CourseMapper {

    CourseDTO toDTO(Course course);

    Course toEntity(CourseDTO courseDTO);

}
