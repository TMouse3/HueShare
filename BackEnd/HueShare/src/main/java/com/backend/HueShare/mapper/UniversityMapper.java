package com.backend.HueShare.mapper;

import com.backend.HueShare.entity.University;
import com.backend.HueShare.dto.response.UniversityResponseDto;
import org.mapstruct.Mapper;
import org.springframework.stereotype.Component;

@Component
@Mapper(componentModel = "spring")
public class UniversityMapper {
    public static UniversityResponseDto toDto(University u) {
        if (u == null) return null;
        return new UniversityResponseDto(
            u.getUniID(),
            u.getUniName(),
            u.getUniShortName(),
            u.getDescription(),
            u.getCreateAt()
        );


}    
}