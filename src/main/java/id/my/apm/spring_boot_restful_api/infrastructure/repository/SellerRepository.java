package id.my.apm.spring_boot_restful_api.infrastructure.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;

import id.my.apm.spring_boot_restful_api.domain.entity.Seller;

public interface SellerRepository extends JpaRepository<Seller, String>, JpaSpecificationExecutor<Seller> {
    
    @Query("SELECT c FROM Seller c WHERE c.id = :id")
    Seller findFirstById(String id);

    @Query("SELECT c FROM Seller c WHERE c.username = :username")
    Seller findFirstByUsername(String username);

    Optional<Seller> findFirstByToken(String token);
}
