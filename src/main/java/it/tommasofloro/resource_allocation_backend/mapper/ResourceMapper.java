package it.tommasofloro.resource_allocation_backend.mapper;

import it.tommasofloro.resource_allocation_backend.document.ResourceDocument;
import it.tommasofloro.resource_allocation_backend.dto.response.ResourceResponse;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ResourceMapper {

    ResourceResponse toResponse(ResourceDocument resource);
}
