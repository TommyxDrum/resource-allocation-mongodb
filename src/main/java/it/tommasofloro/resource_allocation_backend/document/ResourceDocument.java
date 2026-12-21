package it.tommasofloro.resource_allocation_backend.document;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;
import org.springframework.data.mongodb.core.mapping.FieldType;

@Document(collection = "resources")
public class ResourceDocument {

    @Id
    private String id;

    private String employeeCode;

    private String firstName;

    private String lastName;

    private String category;

    @Field(targetType = FieldType.OBJECT_ID)
    private String functionId;

    public ResourceDocument() {
    }

    public ResourceDocument(String employeeCode,
                            String firstName,
                            String lastName,
                            String category,
                            String functionId) {

        this.employeeCode = employeeCode;
        this.firstName = firstName;
        this.lastName = lastName;
        this.category = category;
        this.functionId = functionId;
    }

    public String getId() {
        return id;
    }

    public String getEmployeeCode() {
        return employeeCode;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getCategory() {
        return category;
    }

    public String getFunctionId() {
        return functionId;
    }
}
