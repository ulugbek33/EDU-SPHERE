package uz.pdp.EduSphere.mapper;

import uz.pdp.EduSphere.dto.EnrollmentDTO;
import uz.pdp.EduSphere.entity.Enrollment;

public interface EnrollmentMapper {

    EnrollmentDTO toDTO(Enrollment enrollment);

}
