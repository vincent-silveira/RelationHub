package com.project.relation.hub.service;

import com.project.relation.hub.exception.custom.CollectionNotFoundException;
import com.project.relation.hub.exception.custom.ResourceNotFoundException;
import com.project.relation.hub.dto.resource.ResourceFetchResponseDTO;
import com.project.relation.hub.dto.resource.ResourceSaveRequestDTO;
import com.project.relation.hub.dto.resource.ResourceUpdateRequestDTO;
import com.project.relation.hub.entity.Collection;
import com.project.relation.hub.entity.Resource;
import com.project.relation.hub.mapper.ResourceMapper;
import com.project.relation.hub.repository.CollectionRepository;
import com.project.relation.hub.repository.ResourceRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ResourceServiceImpl implements ResourceService{

    private final ResourceRepository resourceRepository;
    private final CollectionRepository collectionRepository;
    private final ResourceMapper resourceMapper;

    public ResourceServiceImpl(ResourceRepository resourceRepository,
                               CollectionRepository collectionRepository,
                               ResourceMapper resourceMapper){
        this.resourceRepository = resourceRepository;
        this.collectionRepository = collectionRepository;
        this.resourceMapper = resourceMapper;
    }


    @Override
    @Transactional
    public void saveResource(ResourceSaveRequestDTO dto,
                             Long collectionId, Long userId) {
        Collection collection = collectionRepository
                .findCollectionById(collectionId, userId);

        if(collection == null)
            throw new CollectionNotFoundException("Collection with id: " + collectionId + " not found");

        Resource resource = resourceMapper.toEntity(dto);
        resource.setCollection(collection);

        resourceRepository.saveResource(resource);
    }

    @Override
    @Transactional
    public void updateResource(Long id,
                               ResourceUpdateRequestDTO dto,
                               Long collectionId, Long userId) {

        Resource resource = resourceRepository.findResourceById(id, collectionId, userId);

        if(resource == null){
            throw new ResourceNotFoundException("Resource with id: " + id + " not found");
        }

        resource.setTitle(dto.getTitle());
        resource.setContent(dto.getContent());
        resource.setUrl(dto.getUrl());

    }

    @Override
    @Transactional
    public void deleteResource(Long id, Long collectionId, Long userId) {
        Resource resource = resourceRepository.findResourceById(id, collectionId, userId);

        if(resource == null){
            throw new ResourceNotFoundException("Resource with id: " + id + " not found");
        }

        resourceRepository.deleteResource(resource);
    }

    @Override
    @Transactional(readOnly = true)
    public ResourceFetchResponseDTO findResourceById(Long id, Long collectionId, Long userId) {
        Resource resource = resourceRepository.findResourceById(id, collectionId, userId);

        if(resource == null){
            throw new ResourceNotFoundException("Resource with id: " + id + " not found");
        }

        return resourceMapper.toResponseDTO(resource);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ResourceFetchResponseDTO> findAllResources(Long collectionId, Long userId) {
        List<Resource> resourceList = resourceRepository.findAllResources(collectionId, userId);

        return resourceMapper.toResponseDTOList(resourceList);
    }
}
