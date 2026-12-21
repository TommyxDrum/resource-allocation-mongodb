package it.tommasofloro.resource_allocation_backend.dto.response;

public record FunctionResponse(
        String id,
        String code,
        String name,
        String directionId  //Esponiamo solo l'identificativo della direzione
    ) {
}
