package com.hibernate.crud.repository;

import com.hibernate.crud.dto.OwnerDTO;
import com.hibernate.crud.entity.Owner;
import com.hibernate.crud.exception.DuplicateOwnerFoundException;
import com.hibernate.crud.exception.OwnerNotFoundException;

import java.util.List;

public interface OwnerRepository {
    void saveOwner(Owner owner) throws DuplicateOwnerFoundException;
    Owner findOwner(int ownerId) throws OwnerNotFoundException;
    void updatePetDetails(int owner,String petName)throws OwnerNotFoundException;
    void deleteOwner(int ownerId )throws OwnerNotFoundException;
    List<Owner> findAllOwners();
}