package it.tommasofloro.resource_allocation_backend.repository.mongo;

import it.tommasofloro.resource_allocation_backend.document.ResourceDocument;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;
import java.util.Optional;

public interface ResourceMongoRepository extends MongoRepository<ResourceDocument, String> {

    List<ResourceDocument> findByFunctionId(String functionId);

    Optional<ResourceDocument> findByEmployeeCode(String employeeCode);
}
