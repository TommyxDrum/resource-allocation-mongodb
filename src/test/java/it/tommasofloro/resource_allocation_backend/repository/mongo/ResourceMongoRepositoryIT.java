package it.tommasofloro.resource_allocation_backend.repository.mongo;

import it.tommasofloro.resource_allocation_backend.document.FunctionDocument;
import it.tommasofloro.resource_allocation_backend.document.ResourceDocument;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.data.mongo.DataMongoTest;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

@DataMongoTest
public class ResourceMongoRepositoryIT {

    @Autowired
    private ResourceMongoRepository resourceMongoRepository;

    @Autowired
    private FunctionMongoRepository functionMongoRepository;

    @Test
    void shouldFindResourceByFunctionId() {

        //Arrange
        FunctionDocument functionDevDocument = functionMongoRepository
                .findByCode("DEV")
                .orElseThrow();

        String functionalId = functionDevDocument.getId();

        //Act
        List<ResourceDocument> resourceDocuments = resourceMongoRepository
                .findByFunctionId(functionalId);

        //Assert
        assertEquals(2, resourceDocuments.size());

        assertTrue(resourceDocuments.stream()
                .anyMatch(r -> "EMP001".equals(r.getEmployeeCode())));

        assertTrue(resourceDocuments.stream()
                .anyMatch(r -> "EMP002".equals(r.getEmployeeCode())));

        assertTrue(resourceDocuments.stream()
                .allMatch(r -> functionalId.equals(r.getFunctionId())));
    }
}