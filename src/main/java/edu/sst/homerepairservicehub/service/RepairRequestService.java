package edu.sst.homerepairservicehub.service;

import edu.sst.homerepairservicehub.dto.*;
import edu.sst.homerepairservicehub.entity.CustomerProfile;
import edu.sst.homerepairservicehub.entity.RepairRequest;
import edu.sst.homerepairservicehub.repository.CustomerProfileRepository;
import edu.sst.homerepairservicehub.repository.RepairRequestRepository;
import java.util.HashSet;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
@Transactional
public class RepairRequestService {

    private final RepairRequestRepository repository;
    private final CustomerProfileRepository profileRepository;

    public RepairRequestService(RepairRequestRepository repository,
                                CustomerProfileRepository profileRepository) {
        this.repository = repository;
        this.profileRepository = profileRepository;
    }

    public RepairRequestResponse create(RepairRequestCreateRequest request) {
        RepairRequest repair = new RepairRequest();
        repair.setOwner(getOwner(request.customerId()));
        repair.setTitle(request.title());
        repair.setDescription(request.description());
        repair.setCategoryTags(new HashSet<>(request.categoryTags()));
        return toResponse(repository.save(repair));
    }

    public List<RepairRequestResponse> findAll() {
        return repository.findAll().stream().map(this::toResponse).toList();
    }

    public RepairRequestResponse findById(Long id) {
        return toResponse(getRepair(id));
    }

    public RepairRequestResponse replace(Long id, RepairRequestReplaceRequest request) {
        RepairRequest repair = getRepair(id);
        repair.setOwner(getOwner(request.customerId()));
        repair.setTitle(request.title());
        repair.setDescription(request.description());
        repair.setCategoryTags(new HashSet<>(request.categoryTags()));
        return toResponse(repository.save(repair));
    }

    public RepairRequestResponse patch(Long id, RepairRequestPatchRequest request) {
        RepairRequest repair = getRepair(id);
        if (request.customerId() != null) repair.setOwner(getOwner(request.customerId()));
        if (request.title() != null) repair.setTitle(request.title());
        if (request.description() != null) repair.setDescription(request.description());
        if (request.categoryTags() != null) repair.setCategoryTags(new HashSet<>(request.categoryTags()));
        return toResponse(repository.save(repair));
    }

    public List<RepairRequestResponse> searchByTag(String tag) {
        return repository.findDistinctByTag(tag).stream().map(this::toResponse).toList();
    }

    public List<RepairRequestResponse> findByOwnerId(Long ownerId) {
        getOwner(ownerId);
        return repository.findByOwner_Id(ownerId).stream().map(this::toResponse).toList();
    }

    private RepairRequest getRepair(Long id) {
        return repository.findById(id).orElseThrow(
                () -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Repair request not found"));
    }

    private CustomerProfile getOwner(Long id) {
        return profileRepository.findById(id).orElseThrow(
                () -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Owner profile not found"));
    }

    private RepairRequestResponse toResponse(RepairRequest r) {
        return new RepairRequestResponse(r.getId(), r.getTitle(), r.getDescription(),
                new HashSet<>(r.getCategoryTags()), r.getOwner().getId());
    }
}