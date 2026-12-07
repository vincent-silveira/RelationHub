package com.project.relation.hub.repository;

import com.project.relation.hub.entity.User;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Repository;

@Repository
public class UserRepository {
    @PersistenceContext
    private EntityManager userEntityManager;

    public void saveUser(User user){
        userEntityManager.persist(user);
    }

    public User findUser(Long id){
        return userEntityManager.find(User.class, id);
    }

    public void updateUser(Long id, User user){
        User fetchedUser = findUser(id);

        if(fetchedUser == null){
            return;
        }

        fetchedUser.setName(user.getName());
        fetchedUser.setEmail(user.getEmail());
    }
}
