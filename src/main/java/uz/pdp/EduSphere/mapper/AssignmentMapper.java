package uz.pdp.EduSphere.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import uz.pdp.EduSphere.dto.AssignmentDTO;
import uz.pdp.EduSphere.entity.Assignment;

//@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface AssignmentMapper {

    AssignmentDTO toDTO(Assignment assignment);
    Assignment toEntity(AssignmentDTO assignmentDTO);

}
