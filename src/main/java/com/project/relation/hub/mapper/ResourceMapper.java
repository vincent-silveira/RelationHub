package com.project.relation.hub.mapper;

import com.project.relation.hub.dto.resource.ResourceFetchResponseDTO;
import com.project.relation.hub.dto.resource.ResourceSaveRequestDTO;
import com.project.relation.hub.entity.Resource;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ResourceMapper {

    Resource toEntity(ResourceSaveRequestDTO dto);

    ResourceFetchResponseDTO toResponseDTO(Resource resource);

    List<ResourceFetchResponseDTO> toResponseDTOList(List<Resource> resources);
}
