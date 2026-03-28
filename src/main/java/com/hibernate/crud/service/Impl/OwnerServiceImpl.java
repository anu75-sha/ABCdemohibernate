package com.hibernate.crud.service.Impl;

import com.hibernate.crud.Util.MapperUtil;
import com.hibernate.crud.dto.OwnerDTO;
import com.hibernate.crud.entity.Owner;
import com.hibernate.crud.exception.DuplicateOwnerFoundException;
import com.hibernate.crud.exception.OwnerNotFoundException;
import com.hibernate.crud.repository.OwnerRepository;
import com.hibernate.crud.repository.Impl.OwnerRepositoryImpl;
import com.hibernate.crud.service.OwnerService;
import com.hibernate.crud.Util.MapperUtil;

import java.util.List;
import java.util.Objects;


public class OwnerServiceImpl implements OwnerService {
    private OwnerRepository ownerRepository;

    public OwnerServiceImpl(){
        this.ownerRepository=new OwnerRepositoryImpl();
    }
    @Override
    public void saveOwner(OwnerDTO ownerDTO) throws DuplicateOwnerFoundException {
        Owner owner = ownerRepository.findOwner(ownerDTO.getId());
        if (Objects.nonNull(owner)){
            throw new DuplicateOwnerFoundException("Owner already exists");
        }
        ownerRepository.saveOwner(MapperUtil.DTOToEntity(ownerDTO));

    }

    @Override
    public OwnerDTO findOwner(int ownerId) throws OwnerNotFoundException {
        Owner owner=ownerRepository.findOwner(ownerId);
        if (Objects.isNull(owner)){
            throw new OwnerNotFoundException("owner not found");
        }
        return MapperUtil.EntityToDTO(owner);
    }

    @Override
    public void updatePetDetails(int owner, String petName) throws OwnerNotFoundException {

    }

    @Override
    public void deleteOwner(int ownerId) throws OwnerNotFoundException {
        Owner owner = ownerRepository.findOwner(ownerId);
        if (Objects.isNull(owner)) {
            throw new OwnerNotFoundException("owner not found");
        }
        ownerRepository.deleteOwner(ownerId);
    }

    @Override
    public List<OwnerDTO> findAllOwners() {
        return ownerRepository.findAllOwners().stream().map(owner->MapperUtil.EntityToDTO(owner)).toList();
    }
}