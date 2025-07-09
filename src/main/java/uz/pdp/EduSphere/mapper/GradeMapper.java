package uz.pdp.EduSphere.mapper;

import uz.pdp.EduSphere.dto.GradeDTO;
import uz.pdp.EduSphere.entity.Grade;

public interface GradeMapper {

    GradeDTO toDTO(Grade grade);

    Grade toEntity(GradeDTO gradeDTO);

}
