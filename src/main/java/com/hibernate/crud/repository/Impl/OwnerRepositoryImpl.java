package com.hibernate.crud.repository.Impl;

import com.hibernate.crud.config.DatabaseConfig;
import com.hibernate.crud.dto.OwnerDTO;
import com.hibernate.crud.entity.Owner;
import com.hibernate.crud.exception.DuplicateOwnerFoundException;
import com.hibernate.crud.exception.OwnerNotFoundException;
import com.hibernate.crud.repository.OwnerRepository;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import java.util.List;


public class OwnerRepositoryImpl implements OwnerRepository {
    private SessionFactory sessionFactory = DatabaseConfig.sessionFactory();

    @Override
    public void saveOwner(Owner owner){
        try(Session session=sessionFactory.openSession()){
            Transaction transaction=session.beginTransaction();
            session.persist(owner);
            transaction.commit();
        }


    }

    @Override
    public Owner findOwner(int ownerId) throws OwnerNotFoundException {
        try(Session session = sessionFactory.openSession()){
            return session.find(Owner.class,ownerId);
        }
    }

    @Override
    public void updatePetDetails(int ownerId, String petName) throws OwnerNotFoundException {
        try(Session session=sessionFactory.openSession()){
            Transaction transaction=session.beginTransaction();
            var owner=session.find(Owner.class,ownerId);
            owner.setPetName(petName);
            session.merge(owner);
            transaction.commit();;
        }
    }

    @Override
    public void deleteOwner(int ownerId) throws OwnerNotFoundException {
        try (Session session = sessionFactory.openSession()) {
            Transaction transaction = session.beginTransaction();
            session.remove(session.find(Owner.class,ownerId));
            transaction.commit();
        }
    }
    @Override
    public List<Owner> findAllOwners() {
        return List.of();
    }
}