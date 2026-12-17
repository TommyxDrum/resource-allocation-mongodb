package it.tommasofloro.resource_allocation_backend.service;

import it.tommasofloro.resource_allocation_backend.dto.response.ActivityResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface ActivityService {

    List<ActivityResponse> search(String code, String name);

    Page<ActivityResponse> search(
            String code,
            String name,
            Pageable pageable);
}
