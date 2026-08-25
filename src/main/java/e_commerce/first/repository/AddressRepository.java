package e_commerce.first.repository;

import e_commerce.first.model.Addresses;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AddressRepository extends JpaRepository<Addresses,Long> {

    List<Addresses> findByUsersId(Long userId);
}
