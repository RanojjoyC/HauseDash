package edu.sst.homerepairservicehub.service;

import edu.sst.homerepairservicehub.dto.*;
import edu.sst.homerepairservicehub.entity.CustomerProfile;
import edu.sst.homerepairservicehub.repository.CustomerProfileRepository;
import java.util.HashSet;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
@Transactional
public class CustomerProfileService {

    private final CustomerProfileRepository repository;

    public CustomerProfileService(CustomerProfileRepository repository) {
        this.repository = repository;
    }

    public CustomerProfileResponse create(CustomerProfileCreateRequest request) {
        checkEmail(request.email(), null);
        CustomerProfile profile = new CustomerProfile();
        profile.setName(request.name());
        profile.setEmail(request.email());
        profile.setDescription(request.description());
        profile.setAreaTags(new HashSet<>(request.areaTags()));
        return toResponse(repository.save(profile));
    }

    public List<CustomerProfileResponse> findAll() {
        return repository.findAll().stream().map(this::toResponse).toList();
    }

    public CustomerProfileResponse findById(Long id) {
        return toResponse(getProfile(id));
    }

    public CustomerProfileResponse replace(Long id, CustomerProfileReplaceRequest request) {
        CustomerProfile profile = getProfile(id);
        checkEmail(request.email(), id);
        profile.setName(request.name());
        profile.setEmail(request.email());
        profile.setDescription(request.description());
        profile.setAreaTags(new HashSet<>(request.areaTags()));
        return toResponse(repository.save(profile));
    }

    public CustomerProfileResponse patch(Long id, CustomerProfilePatchRequest request) {
        CustomerProfile profile = getProfile(id);
        if (request.email() != null) {
            checkEmail(request.email(), id);
            profile.setEmail(request.email());
        }
        if (request.name() != null) profile.setName(request.name());
        if (request.description() != null) profile.setDescription(request.description());
        if (request.areaTags() != null) profile.setAreaTags(new HashSet<>(request.areaTags()));
        return toResponse(repository.save(profile));
    }

    public List<CustomerProfileResponse> searchByTag(String tag) {
        return repository.findDistinctByTag(tag).stream().map(this::toResponse).toList();
    }

    private CustomerProfile getProfile(Long id) {
        return repository.findById(id).orElseThrow(
                () -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Profile not found"));
    }

    // currentId is the profile being updated, or null when creating
    private void checkEmail(String email, Long currentId) {
        repository.findByEmailIgnoreCase(email).ifPresent(existing -> {
            if (!existing.getId().equals(currentId)) {
                throw new ResponseStatusException(HttpStatus.CONFLICT, "Email already in use");
            }
        });
    }

    private CustomerProfileResponse toResponse(CustomerProfile p) {
        return new CustomerProfileResponse(p.getId(), p.getName(), p.getEmail(),
                p.getDescription(), new HashSet<>(p.getAreaTags()));
    }
}