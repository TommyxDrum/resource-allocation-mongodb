package it.tommasofloro.resource_allocation_backend.controller;


import it.tommasofloro.resource_allocation_backend.dto.response.ActivityResponse;
import it.tommasofloro.resource_allocation_backend.service.ActivityService;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PagedModel;
import org.springframework.data.web.SortDefault;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import org.springframework.data.domain.Pageable;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Set;

@RestController
@RequestMapping("/api/activities")
public class ActivityController {

    private final ActivityService activityService;
    private static final Set<String> ALLOWED_SORT_FIELDS = Set.of("id", "code", "name");

    public ActivityController(ActivityService activityService) {
        this.activityService = activityService;
    }

    @GetMapping
    public List<ActivityResponse> search(
            @RequestParam(name = "code", required = false) String code,
            @RequestParam(name = "name", required = false) String name) {

        return activityService.search(code, name);
    }

    @GetMapping("/paged")
    public PagedModel<ActivityResponse> searchPage(

            @RequestParam(name = "code", required = false)
            String code,

            @RequestParam(name = "name", required = false)
            String name,

            @RequestParam(name = "page", defaultValue = "0")
            @Min(value = 0, message = "La pagina non può essere negativa")
            @Max(value = 10000, message = "Indice pagina troppo elevato")
            int page,

            @RequestParam(name = "size", defaultValue = "20")
            @Min(value = 1, message = "La dimensione minima è 1")
            @Max(value = 100, message = "La dimensione massima è 100")
            int size,

            @SortDefault(sort = "code", direction = Sort.Direction.ASC)
            Sort sort
            ) {

        for (Sort.Order order : sort) {
            if (!ALLOWED_SORT_FIELDS.contains(order.getProperty())) {
                throw new ResponseStatusException(
                        HttpStatus.BAD_REQUEST,
                        "Campo di ordinamento non consentito"
                );
            }
        }

        if (sort.getOrderFor("id") == null) {
            sort = sort.and(Sort.by("id").ascending());
        }

        Pageable pageable = PageRequest.of(page, size, sort);

        Page<ActivityResponse> activities = activityService.search(code, name, pageable);

        return new PagedModel<>(activities);
    }
}