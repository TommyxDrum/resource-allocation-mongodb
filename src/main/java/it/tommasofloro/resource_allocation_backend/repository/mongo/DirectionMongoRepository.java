package it.tommasofloro.resource_allocation_backend.repository.mongo;

import it.tommasofloro.resource_allocation_backend.document.DirectionDocument;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;

public interface DirectionMongoRepository extends MongoRepository<DirectionDocument, String> {

    Optional<DirectionDocument>findByCode(String code);
}
