package com.project.relation.hub.mapper;

import com.project.relation.hub.dto.collection.CollectionFetchResponseDTO;
import com.project.relation.hub.dto.collection.CollectionSaveRequestDTO;
import com.project.relation.hub.entity.Collection;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface CollectionMapper {

    Collection toSaveEntity(CollectionSaveRequestDTO dto);

    CollectionFetchResponseDTO toResponseDTO(Collection collection);

    List<CollectionFetchResponseDTO> toResponseDTOList(List<Collection> collections);
}
