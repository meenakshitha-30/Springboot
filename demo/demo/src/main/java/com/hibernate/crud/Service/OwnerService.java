package com.hibernate.crud.Service;

import com.hibernate.crud.dto.OwnerDTO;
import com.hibernate.crud.Exception.DuplicateOwnerFoundException;
import com.hibernate.crud.Exception.OwnerNotFoundException;

import java.util.List;


public interface OwnerService {
    void saveOwner(OwnerDTO ownerDTO) throws DuplicateOwnerFoundException;
    OwnerDTO findOwner(int ownerId) throws OwnerNotFoundException;

    void updatePetDetails(int ownerId,String petName);

    void deleteOwner(int ownerId) throws OwnerNotFoundException;

    List<OwnerDTO> findAllOwner();


}
