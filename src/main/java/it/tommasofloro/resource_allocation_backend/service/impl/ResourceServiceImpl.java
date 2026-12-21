package it.tommasofloro.resource_allocation_backend.service.impl;

import it.tommasofloro.resource_allocation_backend.aop.annotation.LogExecution;
import it.tommasofloro.resource_allocation_backend.dto.response.ResourceResponse;
import it.tommasofloro.resource_allocation_backend.exception.FunctionNotFoundException;
import it.tommasofloro.resource_allocation_backend.mapper.ResourceMapper;
import it.tommasofloro.resource_allocation_backend.repository.FunctionRepository;
import it.tommasofloro.resource_allocation_backend.repository.ResourceRepository;
import it.tommasofloro.resource_allocation_backend.repository.mongo.FunctionMongoRepository;
import it.tommasofloro.resource_allocation_backend.repository.mongo.ResourceMongoRepository;
import it.tommasofloro.resource_allocation_backend.service.ResourceService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ResourceServiceImpl implements ResourceService {

    private final ResourceMongoRepository resourceRepository;
    private final FunctionMongoRepository functionRepository;
    private final ResourceMapper resourceMapper;

    private static final Logger log =
            LoggerFactory.getLogger(ResourceServiceImpl.class);

    public ResourceServiceImpl(
            ResourceMongoRepository resourceRepository,
                           FunctionMongoRepository functionRepository,
                           ResourceMapper resourceMapper) {
        this.resourceRepository = resourceRepository;
        this.functionRepository = functionRepository;
        this.resourceMapper = resourceMapper;
    }

    @Override
    @LogExecution
    public List<ResourceResponse> findByFunctionId(String functionId) {

        //log.debug("Avvio recupero risorse della funzione con id: {}",functionId);

        if (!functionRepository.existsById(functionId)) {
            throw new FunctionNotFoundException(functionId);
        }

        List<ResourceResponse> responses = resourceRepository.findByFunctionId(functionId)
                .stream()
                .map(resourceMapper::toResponse)
                .toList();

        //log.debug("Recupero risorse della funzione con id: {} completato: {} risultati", functionId, responses.size());

        return responses;
    }
}