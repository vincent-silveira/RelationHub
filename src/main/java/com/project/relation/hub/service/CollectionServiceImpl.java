package com.project.relation.hub.service;

import com.project.relation.hub.dto.collection.CollectionFetchResponseDTO;
import com.project.relation.hub.dto.collection.CollectionSaveRequestDTO;
import com.project.relation.hub.dto.collection.CollectionUpdateRequestDTO;
import com.project.relation.hub.exception.custom.CollectionNotFoundException;
import com.project.relation.hub.exception.custom.UserNotFoundException;
import com.project.relation.hub.entity.Collection;
import com.project.relation.hub.entity.User;
import com.project.relation.hub.mapper.CollectionMapper;
import com.project.relation.hub.repository.CollectionRepository;
import com.project.relation.hub.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class CollectionServiceImpl implements CollectionService{

    private final CollectionRepository collectionRepository;
    private final UserRepository userRepository;
    private final CollectionMapper collectionMapper;

    public CollectionServiceImpl(
            CollectionRepository collectionRepository,
            UserRepository userRepository,
            CollectionMapper collectionMapper){
        this.collectionRepository = collectionRepository;
        this.userRepository = userRepository;
        this.collectionMapper = collectionMapper;
    }

    @Override
    @Transactional
    public void saveCollection(CollectionSaveRequestDTO dto, Long userId) {
        User user = userRepository.findUser(userId);

        if(user == null)
            throw new UserNotFoundException("User with id: " + userId + " not found");

        Collection collection = collectionMapper.toSaveEntity(dto);
        collection.setUser(user);

        collectionRepository.saveCollection(collection);
    }

    @Override
    @Transactional
    public void updateCollection(Long id, CollectionUpdateRequestDTO dto, Long userId) {
        Collection collection = collectionRepository.findCollectionById(id, userId);

        if(collection == null)
            throw new CollectionNotFoundException("Collection with id: " + id + " not found");

        collection.setName(dto.getName());
        collection.setDescription(dto.getDescription());
    }

    @Override
    @Transactional
    public void deleteCollection(Long id, Long userId) {
        Collection collection = collectionRepository.findCollectionById(id, userId);

        if(collection == null)
            throw new CollectionNotFoundException("Collection with id: " + id + " not found");

        collectionRepository.deleteCollection(collection);
    }

    @Override
    @Transactional(readOnly = true)
    public CollectionFetchResponseDTO findCollectionById(Long id, Long userId) {
        Collection collection = collectionRepository.findCollectionById(id, userId);

        if(collection == null)
            throw new CollectionNotFoundException("Collection with id: " + id + " not found");

        return collectionMapper.toResponseDTO(collection);
    }

    @Override
    @Transactional( readOnly = true )
    public List<CollectionFetchResponseDTO> findAllCollections(Long userId) {
        List<Collection> collectionList = collectionRepository.findAllCollections(userId);

        return collectionMapper.toResponseDTOList(collectionList);
    }
}
