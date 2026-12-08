package com.project.relation.hub.service;

import com.project.relation.hub.dto.collection.CollectionFetchResponseDTO;
import com.project.relation.hub.dto.collection.CollectionSaveRequestDTO;
import com.project.relation.hub.dto.collection.CollectionUpdateRequestDTO;


import java.util.List;

public interface CollectionService {

    void saveCollection(CollectionSaveRequestDTO dto, Long userId);

    void updateCollection(Long id, CollectionUpdateRequestDTO dto, Long userId);

    void deleteCollection(Long id, Long userId);

    CollectionFetchResponseDTO findCollectionById(Long id, Long userId);

    List<CollectionFetchResponseDTO> findAllCollections(Long userId);
}
