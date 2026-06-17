package repairsiteproject.rahul.repairsite.service;

import repairsiteproject.rahul.repairsite.model.ServiceEntity;
import repairsiteproject.rahul.repairsite.repository.ServiceRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ServiceService {

    private final ServiceRepository repository;

    public ServiceService(ServiceRepository repository) {
        this.repository = repository;
    }

    // SAVE (ADD + UPDATE)
    public ServiceEntity save(ServiceEntity service) {
        return repository.save(service);
    }

    // GET ALL (USED IN CONTROLLER)
    public List<ServiceEntity> getAll() {
        return repository.findAll();
    }

    // GET BY ID (USED IN CONTROLLER)
    public ServiceEntity getById(Long id) {
        return repository.findById(id).orElse(null);
    }

    // DELETE (USED IN CONTROLLER)
    public void delete(Long id) {
        repository.deleteById(id);
    }
}