package edu.sst.homerepairservicehub.controller;

import edu.sst.homerepairservicehub.dto.*;
import edu.sst.homerepairservicehub.service.RepairRequestService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/listings")
public class RepairRequestController {

    private final RepairRequestService service;

    public RepairRequestController(RepairRequestService service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public RepairRequestResponse create(@Valid @RequestBody RepairRequestCreateRequest request) {
        return service.create(request);
    }

    @GetMapping
    public List<RepairRequestResponse> findAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public RepairRequestResponse findById(@PathVariable Long id) {
        return service.findById(id);
    }

    @PutMapping("/{id}")
    public RepairRequestResponse replace(@PathVariable Long id,
            @Valid @RequestBody RepairRequestReplaceRequest request) {
        return service.replace(id, request);
    }

    @PatchMapping("/{id}")
    public RepairRequestResponse patch(@PathVariable Long id,
            @Valid @RequestBody RepairRequestPatchRequest request) {
        return service.patch(id, request);
    }

    @GetMapping("/search")
    public List<RepairRequestResponse> searchByTag(@RequestParam String tag) {
        return service.searchByTag(tag);
    }

    @GetMapping("/by-owner/{ownerId}")
    public List<RepairRequestResponse> findByOwnerId(@PathVariable Long ownerId) {
        return service.findByOwnerId(ownerId);
    }
}