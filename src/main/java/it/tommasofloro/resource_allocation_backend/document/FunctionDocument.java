package it.tommasofloro.resource_allocation_backend.document;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;
import org.springframework.data.mongodb.core.mapping.FieldType;

@Document(collection = "functions")
public class FunctionDocument {

    @Id
    private String id;

    private String code;

    private String name;

    @Field(targetType = FieldType.OBJECT_ID)
    private String directionId;

    public FunctionDocument() {
    }

    public FunctionDocument(String code, String name, String directionId) {
        this.code = code;
        this.name = name;
        this.directionId = directionId;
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

    public String getDirectionId() {
        return directionId;
    }
}
