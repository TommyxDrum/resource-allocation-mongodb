package it.tommasofloro.resource_allocation_backend.document;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "directions")
public class DirectionDocument {

    @Id
    private String id;

    private String code;

    private String name;

    public DirectionDocument() {
    }

    public DirectionDocument(String code, String name) {
        this.code = code;
        this.name = name;
    }

    public String getId() {
        return id;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }
}
