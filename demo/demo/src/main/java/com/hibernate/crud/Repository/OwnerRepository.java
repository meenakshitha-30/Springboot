import com.hibernate.crud.dto.OwnerDTO;
import com.hibernate.crud.entity.Owner;


import java.util.List;

public interface OwnerRepository {

    void saveOwner(OwnerDTO ownerDTO) ;
    OwnerDTO findOwner(int ownerId) ;

    void updatePetDetails(int ownerId,String petName);

    void deleteOwner(int ownerId) ;

    List<Owner> findAllOwner();
}
