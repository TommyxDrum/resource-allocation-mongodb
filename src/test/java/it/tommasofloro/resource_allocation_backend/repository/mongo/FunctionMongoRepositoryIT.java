package it.tommasofloro.resource_allocation_backend.repository.mongo;

import it.tommasofloro.resource_allocation_backend.document.DirectionDocument;
import it.tommasofloro.resource_allocation_backend.document.FunctionDocument;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.data.mongo.DataMongoTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

@DataMongoTest
public class FunctionMongoRepositoryIT {

    @Autowired
    private FunctionMongoRepository functionMongoRepository;

    @Autowired
    private DirectionMongoRepository directionMongoRepository;

    @Test
    void shouldFindFunctionsByDirectionId() {

        //Arrange
        DirectionDocument tecnologia = directionMongoRepository
                .findByCode("TEC")
                .orElseThrow();

        //Act
        List<FunctionDocument> functionDocuments = functionMongoRepository
                .findByDirectionId(tecnologia.getId());

        //Assert
        assertEquals(2, functionDocuments.size());

        assertTrue(functionDocuments.stream()
                .anyMatch(f -> f.getCode().equals("DEV")));

        assertTrue(functionDocuments.stream()
                .anyMatch(f -> f.getCode().equals("INF")));

        assertTrue(functionDocuments.stream()
                .allMatch(f -> f.getDirectionId()
                        .equals(tecnologia.getId())));
    }
}
