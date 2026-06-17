package repairsiteproject.rahul.repairsite.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import repairsiteproject.rahul.repairsite.model.ServiceEntity;

public interface ServiceRepository extends JpaRepository<ServiceEntity, Long> {
}