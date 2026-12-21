package it.tommasofloro.resource_allocation_backend.repository.mongo;

import it.tommasofloro.resource_allocation_backend.document.FunctionDocument;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;
import java.util.Optional;

public interface FunctionMongoRepository extends MongoRepository<FunctionDocument, String> {

    List<FunctionDocument> findByDirectionId(String directionId);

    Optional<FunctionDocument> findByCode(String code);
}
