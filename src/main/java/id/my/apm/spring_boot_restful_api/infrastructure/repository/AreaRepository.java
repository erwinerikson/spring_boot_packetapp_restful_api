package id.my.apm.spring_boot_restful_api.infrastructure.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import id.my.apm.spring_boot_restful_api.domain.entity.Area;

@Repository
public interface AreaRepository extends JpaRepository<Area, String>, JpaSpecificationExecutor<Area> {
    
    Area findByAreaCode(String areaCode);
}
