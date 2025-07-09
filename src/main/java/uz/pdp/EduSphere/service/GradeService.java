package uz.pdp.EduSphere.service;

import uz.pdp.EduSphere.dto.GradeDTO;

import java.util.List;

public interface GradeService {

    GradeDTO create(Long submissionId, GradeDTO gradeDTO);

    List<GradeDTO> read(Long childId,String parentUserName);


}
