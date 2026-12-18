package it.tommasofloro.resource_allocation_backend.repository.mongo;

import it.tommasofloro.resource_allocation_backend.document.DirectionDocument;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.data.mongo.DataMongoTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@DataMongoTest
public class DirectionMongoRepositoryIT {

    @Autowired
    private DirectionMongoRepository repository;

    @Test
    void shouldFindAllDirections() {

        //Act
        List<DirectionDocument> directions = repository.findAll();

        //Assert
        assertEquals(2, directions.size());

        assertTrue(directions.stream()
                .anyMatch(d -> "TEC".equals(d.getCode())));

        assertTrue(directions.stream()
                .anyMatch(d -> "HR".equals(d.getCode())));

        directions.forEach(direction -> {
            assertNotNull(direction.getId());
            assertNotNull(direction.getName());
        });
    }
}