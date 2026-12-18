package it.tommasofloro.resource_allocation_backend.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.stereotype.Component;

@Component
public class MongoConnectionCheck implements CommandLineRunner {

    private static final Logger log =
            LoggerFactory.getLogger(MongoConnectionCheck.class);

    private final MongoTemplate mongoTemplate;

    public MongoConnectionCheck(MongoTemplate mongoTemplate) {
        this.mongoTemplate = mongoTemplate;
    }

    @Override
    public void run(String... args) {

        long directions = mongoTemplate
                .getCollection("directions")
                .countDocuments();

        long functions = mongoTemplate
                .getCollection("functions")
                .countDocuments();

        log.info("Database MongoDB: {}",
                mongoTemplate.getDb().getName());

        log.info("Direzioni trovate: {}", directions);
        log.info("Funzioni trovate: {}", functions);
    }
}