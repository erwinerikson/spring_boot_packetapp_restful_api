package id.my.apm.spring_boot_restful_api.infrastructure.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;

import id.my.apm.spring_boot_restful_api.domain.entity.Courier;

public interface CourierRepository extends JpaRepository<Courier, String>, JpaSpecificationExecutor<Courier> {
    
    @Query("SELECT c FROM Courier c WHERE c.initial LIKE :initial%")
    Courier findFirstByInitial(String initial);

    @Query("SELECT c FROM Courier c WHERE c.username LIKE :username%")
    Courier findFirstByUsername(String username);

    Optional<Courier> findFirstByToken(String token);

    Optional<Courier> findByInitial(String initial);
}
