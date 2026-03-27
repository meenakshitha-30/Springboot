package com.hibernate.crud.Repository.impl;

import com.hibernate.crud.config.DatabaseConfig;
import com.hibernate.crud.dto.OwnerDTO;
import com.hibernate.crud.entity.Owner;
import com.hibernate.crud.repository.OwnerRepository;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import java.security.PublicKey;
import java.util.List;
public class OwnerRepositoryImpl  implements OwnerRepository {
    private SessionFactory sessionFactory=
            DatabaseConfig.getSessionFactory();

    @Override
    public OwnerDTO findOwner(int ownerId) {
        return null;
    }

    @Override
    public void updatePetDetails(int ownerId, String petName) {

    }

    @Override
    public void deleteOwner(int ownerId) {

    }

    @Override
    public List<Owner> findAllOwner() {
        return List.of();
    }

    @Override
    public void saveOwner(Owner owner){
        try(Session session=sessionFactory.openSession()){
            Transaction transaction= session.beginTransaction();
            session.persist(owner);
            transaction.commit();
        }
    }
}

