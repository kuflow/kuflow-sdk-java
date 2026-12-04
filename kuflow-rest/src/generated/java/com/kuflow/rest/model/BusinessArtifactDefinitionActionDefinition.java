/*
 * The MIT License
 * Copyright © 2021-present KuFlow S.L.
 *
 * Permission is hereby granted, free of charge, to any person obtaining a copy
 * of this software and associated documentation files (the "Software"), to deal
 * in the Software without restriction, including without limitation the rights
 * to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
 * copies of the Software, and to permit persons to whom the Software is
 * furnished to do so, subject to the following conditions:
 *
 * The above copyright notice and this permission notice shall be included in
 * all copies or substantial portions of the Software.
 *
 * THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
 * IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
 * FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE
 * AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER
 * LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
 * OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN
 * THE SOFTWARE.
 */

package com.kuflow.rest.model;

import com.azure.core.annotation.Fluent;
import com.azure.core.annotation.Generated;
import com.azure.json.JsonReader;
import com.azure.json.JsonSerializable;
import com.azure.json.JsonToken;
import com.azure.json.JsonWriter;
import java.io.IOException;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

/**
 * An action that the users of a business artifact can run. The populated sub-field (`downloadable`,
 * `startWorkflow`, `startProcess`, `createBusinessArtifact`) is dictated by `type`.
 */
@Fluent
public final class BusinessArtifactDefinitionActionDefinition implements JsonSerializable<BusinessArtifactDefinitionActionDefinition> {

    /*
     * The id property.
     */
    @Generated
    private UUID id;

    /*
     * Type of a Business Artifact action.
     */
    @Generated
    private BusinessArtifactActionType type;

    /*
     * The code property.
     */
    @Generated
    private String code;

    /*
     * The name property.
     */
    @Generated
    private String name;

    /*
     * The requireConfirmation property.
     */
    @Generated
    private Boolean requireConfirmation;

    /*
     * The confirmationDescription property.
     */
    @Generated
    private String confirmationDescription;

    /*
     * How an action runs: INDIVIDUAL on one business artifact, BATCH on several at once, and GENERIC on none.
     */
    @Generated
    private BusinessArtifactDefinitionActionExecutionType executionType;

    /*
     * How a BATCH action runs: PER_ARTIFACT, once for each business artifact, or BULK, once for all.
     */
    @Generated
    private BusinessArtifactDefinitionActionBatchExecutionMode batchExecutionMode;

    /*
     * A jq expression over the business artifact that says when the action is available.
     */
    @Generated
    private String availabilityExpression;

    /*
     * The icon property.
     */
    @Generated
    private String icon;

    /*
     * The roles that can run it.
     */
    @Generated
    private List<String> roles;

    /*
     * The workflow that an action of type DOWNLOADABLE or START_WORKFLOW starts, and the form of its input.
     */
    @Generated
    private BusinessArtifactDefinitionActionDefinitionWorkflow downloadable;

    /*
     * The workflow that an action of type DOWNLOADABLE or START_WORKFLOW starts, and the form of its input.
     */
    @Generated
    private BusinessArtifactDefinitionActionDefinitionWorkflow startWorkflow;

    /*
     * The startProcess property.
     */
    @Generated
    private BusinessArtifactDefinitionActionDefinitionStartProcess startProcess;

    /*
     * The createBusinessArtifact property.
     */
    @Generated
    private BusinessArtifactDefinitionActionDefinitionCreateBusinessArtifact createBusinessArtifact;

    /**
     * Creates an instance of BusinessArtifactDefinitionActionDefinition class.
     */
    @Generated
    public BusinessArtifactDefinitionActionDefinition() {}

    /**
     * Get the id property: The id property.
     *
     * @return the id value.
     */
    @Generated
    public UUID getId() {
        return this.id;
    }

    /**
     * Set the id property: The id property.
     *
     * @param id the id value to set.
     * @return the BusinessArtifactDefinitionActionDefinition object itself.
     */
    @Generated
    public BusinessArtifactDefinitionActionDefinition setId(UUID id) {
        this.id = id;
        return this;
    }

    /**
     * Get the type property: Type of a Business Artifact action.
     *
     * @return the type value.
     */
    @Generated
    public BusinessArtifactActionType getType() {
        return this.type;
    }

    /**
     * Set the type property: Type of a Business Artifact action.
     *
     * @param type the type value to set.
     * @return the BusinessArtifactDefinitionActionDefinition object itself.
     */
    @Generated
    public BusinessArtifactDefinitionActionDefinition setType(BusinessArtifactActionType type) {
        this.type = type;
        return this;
    }

    /**
     * Get the code property: The code property.
     *
     * @return the code value.
     */
    @Generated
    public String getCode() {
        return this.code;
    }

    /**
     * Set the code property: The code property.
     *
     * @param code the code value to set.
     * @return the BusinessArtifactDefinitionActionDefinition object itself.
     */
    @Generated
    public BusinessArtifactDefinitionActionDefinition setCode(String code) {
        this.code = code;
        return this;
    }

    /**
     * Get the name property: The name property.
     *
     * @return the name value.
     */
    @Generated
    public String getName() {
        return this.name;
    }

    /**
     * Set the name property: The name property.
     *
     * @param name the name value to set.
     * @return the BusinessArtifactDefinitionActionDefinition object itself.
     */
    @Generated
    public BusinessArtifactDefinitionActionDefinition setName(String name) {
        this.name = name;
        return this;
    }

    /**
     * Get the requireConfirmation property: The requireConfirmation property.
     *
     * @return the requireConfirmation value.
     */
    @Generated
    public Boolean isRequireConfirmation() {
        return this.requireConfirmation;
    }

    /**
     * Set the requireConfirmation property: The requireConfirmation property.
     *
     * @param requireConfirmation the requireConfirmation value to set.
     * @return the BusinessArtifactDefinitionActionDefinition object itself.
     */
    @Generated
    public BusinessArtifactDefinitionActionDefinition setRequireConfirmation(Boolean requireConfirmation) {
        this.requireConfirmation = requireConfirmation;
        return this;
    }

    /**
     * Get the confirmationDescription property: The confirmationDescription property.
     *
     * @return the confirmationDescription value.
     */
    @Generated
    public String getConfirmationDescription() {
        return this.confirmationDescription;
    }

    /**
     * Set the confirmationDescription property: The confirmationDescription property.
     *
     * @param confirmationDescription the confirmationDescription value to set.
     * @return the BusinessArtifactDefinitionActionDefinition object itself.
     */
    @Generated
    public BusinessArtifactDefinitionActionDefinition setConfirmationDescription(String confirmationDescription) {
        this.confirmationDescription = confirmationDescription;
        return this;
    }

    /**
     * Get the executionType property: How an action runs: INDIVIDUAL on one business artifact, BATCH on several at
     * once, and GENERIC on none.
     *
     * @return the executionType value.
     */
    @Generated
    public BusinessArtifactDefinitionActionExecutionType getExecutionType() {
        return this.executionType;
    }

    /**
     * Set the executionType property: How an action runs: INDIVIDUAL on one business artifact, BATCH on several at
     * once, and GENERIC on none.
     *
     * @param executionType the executionType value to set.
     * @return the BusinessArtifactDefinitionActionDefinition object itself.
     */
    @Generated
    public BusinessArtifactDefinitionActionDefinition setExecutionType(BusinessArtifactDefinitionActionExecutionType executionType) {
        this.executionType = executionType;
        return this;
    }

    /**
     * Get the batchExecutionMode property: How a BATCH action runs: PER_ARTIFACT, once for each business artifact, or
     * BULK, once for all.
     *
     * @return the batchExecutionMode value.
     */
    @Generated
    public BusinessArtifactDefinitionActionBatchExecutionMode getBatchExecutionMode() {
        return this.batchExecutionMode;
    }

    /**
     * Set the batchExecutionMode property: How a BATCH action runs: PER_ARTIFACT, once for each business artifact, or
     * BULK, once for all.
     *
     * @param batchExecutionMode the batchExecutionMode value to set.
     * @return the BusinessArtifactDefinitionActionDefinition object itself.
     */
    @Generated
    public BusinessArtifactDefinitionActionDefinition setBatchExecutionMode(
        BusinessArtifactDefinitionActionBatchExecutionMode batchExecutionMode
    ) {
        this.batchExecutionMode = batchExecutionMode;
        return this;
    }

    /**
     * Get the availabilityExpression property: A jq expression over the business artifact that says when the action is
     * available.
     *
     * @return the availabilityExpression value.
     */
    @Generated
    public String getAvailabilityExpression() {
        return this.availabilityExpression;
    }

    /**
     * Set the availabilityExpression property: A jq expression over the business artifact that says when the action is
     * available.
     *
     * @param availabilityExpression the availabilityExpression value to set.
     * @return the BusinessArtifactDefinitionActionDefinition object itself.
     */
    @Generated
    public BusinessArtifactDefinitionActionDefinition setAvailabilityExpression(String availabilityExpression) {
        this.availabilityExpression = availabilityExpression;
        return this;
    }

    /**
     * Get the icon property: The icon property.
     *
     * @return the icon value.
     */
    @Generated
    public String getIcon() {
        return this.icon;
    }

    /**
     * Set the icon property: The icon property.
     *
     * @param icon the icon value to set.
     * @return the BusinessArtifactDefinitionActionDefinition object itself.
     */
    @Generated
    public BusinessArtifactDefinitionActionDefinition setIcon(String icon) {
        this.icon = icon;
        return this;
    }

    /**
     * Get the roles property: The roles that can run it.
     *
     * @return the roles value.
     */
    @Generated
    public List<String> getRoles() {
        return this.roles;
    }

    /**
     * Set the roles property: The roles that can run it.
     *
     * @param roles the roles value to set.
     * @return the BusinessArtifactDefinitionActionDefinition object itself.
     */
    @Generated
    public BusinessArtifactDefinitionActionDefinition setRoles(List<String> roles) {
        this.roles = roles;
        return this;
    }

    /**
     * Get the downloadable property: The workflow that an action of type DOWNLOADABLE or START_WORKFLOW starts, and the
     * form of its input.
     *
     * @return the downloadable value.
     */
    @Generated
    public BusinessArtifactDefinitionActionDefinitionWorkflow getDownloadable() {
        return this.downloadable;
    }

    /**
     * Set the downloadable property: The workflow that an action of type DOWNLOADABLE or START_WORKFLOW starts, and the
     * form of its input.
     *
     * @param downloadable the downloadable value to set.
     * @return the BusinessArtifactDefinitionActionDefinition object itself.
     */
    @Generated
    public BusinessArtifactDefinitionActionDefinition setDownloadable(BusinessArtifactDefinitionActionDefinitionWorkflow downloadable) {
        this.downloadable = downloadable;
        return this;
    }

    /**
     * Get the startWorkflow property: The workflow that an action of type DOWNLOADABLE or START_WORKFLOW starts, and
     * the form of its input.
     *
     * @return the startWorkflow value.
     */
    @Generated
    public BusinessArtifactDefinitionActionDefinitionWorkflow getStartWorkflow() {
        return this.startWorkflow;
    }

    /**
     * Set the startWorkflow property: The workflow that an action of type DOWNLOADABLE or START_WORKFLOW starts, and
     * the form of its input.
     *
     * @param startWorkflow the startWorkflow value to set.
     * @return the BusinessArtifactDefinitionActionDefinition object itself.
     */
    @Generated
    public BusinessArtifactDefinitionActionDefinition setStartWorkflow(BusinessArtifactDefinitionActionDefinitionWorkflow startWorkflow) {
        this.startWorkflow = startWorkflow;
        return this;
    }

    /**
     * Get the startProcess property: The startProcess property.
     *
     * @return the startProcess value.
     */
    @Generated
    public BusinessArtifactDefinitionActionDefinitionStartProcess getStartProcess() {
        return this.startProcess;
    }

    /**
     * Set the startProcess property: The startProcess property.
     *
     * @param startProcess the startProcess value to set.
     * @return the BusinessArtifactDefinitionActionDefinition object itself.
     */
    @Generated
    public BusinessArtifactDefinitionActionDefinition setStartProcess(BusinessArtifactDefinitionActionDefinitionStartProcess startProcess) {
        this.startProcess = startProcess;
        return this;
    }

    /**
     * Get the createBusinessArtifact property: The createBusinessArtifact property.
     *
     * @return the createBusinessArtifact value.
     */
    @Generated
    public BusinessArtifactDefinitionActionDefinitionCreateBusinessArtifact getCreateBusinessArtifact() {
        return this.createBusinessArtifact;
    }

    /**
     * Set the createBusinessArtifact property: The createBusinessArtifact property.
     *
     * @param createBusinessArtifact the createBusinessArtifact value to set.
     * @return the BusinessArtifactDefinitionActionDefinition object itself.
     */
    @Generated
    public BusinessArtifactDefinitionActionDefinition setCreateBusinessArtifact(
        BusinessArtifactDefinitionActionDefinitionCreateBusinessArtifact createBusinessArtifact
    ) {
        this.createBusinessArtifact = createBusinessArtifact;
        return this;
    }

    /**
     * {@inheritDoc}
     */
    @Generated
    @Override
    public JsonWriter toJson(JsonWriter jsonWriter) throws IOException {
        jsonWriter.writeStartObject();
        jsonWriter.writeStringField("id", Objects.toString(this.id, null));
        jsonWriter.writeStringField("type", this.type == null ? null : this.type.toString());
        jsonWriter.writeStringField("code", this.code);
        jsonWriter.writeStringField("name", this.name);
        jsonWriter.writeStringField("executionType", this.executionType == null ? null : this.executionType.toString());
        jsonWriter.writeStringField("batchExecutionMode", this.batchExecutionMode == null ? null : this.batchExecutionMode.toString());
        jsonWriter.writeArrayField("roles", this.roles, (writer, element) -> writer.writeString(element));
        jsonWriter.writeBooleanField("requireConfirmation", this.requireConfirmation);
        jsonWriter.writeStringField("confirmationDescription", this.confirmationDescription);
        jsonWriter.writeStringField("availabilityExpression", this.availabilityExpression);
        jsonWriter.writeStringField("icon", this.icon);
        jsonWriter.writeJsonField("downloadable", this.downloadable);
        jsonWriter.writeJsonField("startWorkflow", this.startWorkflow);
        jsonWriter.writeJsonField("startProcess", this.startProcess);
        jsonWriter.writeJsonField("createBusinessArtifact", this.createBusinessArtifact);
        return jsonWriter.writeEndObject();
    }

    /**
     * Reads an instance of BusinessArtifactDefinitionActionDefinition from the JsonReader.
     *
     * @param jsonReader The JsonReader being read.
     * @return An instance of BusinessArtifactDefinitionActionDefinition if the JsonReader was pointing to an instance
     * of it, or null if it was pointing to JSON null.
     * @throws IllegalStateException If the deserialized JSON object was missing any required properties.
     * @throws IOException If an error occurs while reading the BusinessArtifactDefinitionActionDefinition.
     */
    @Generated
    public static BusinessArtifactDefinitionActionDefinition fromJson(JsonReader jsonReader) throws IOException {
        return jsonReader.readObject(reader -> {
            BusinessArtifactDefinitionActionDefinition deserializedBusinessArtifactDefinitionActionDefinition =
                new BusinessArtifactDefinitionActionDefinition();
            while (reader.nextToken() != JsonToken.END_OBJECT) {
                String fieldName = reader.getFieldName();
                reader.nextToken();

                if ("id".equals(fieldName)) {
                    deserializedBusinessArtifactDefinitionActionDefinition.id = reader.getNullable(nonNullReader ->
                        UUID.fromString(nonNullReader.getString())
                    );
                } else if ("type".equals(fieldName)) {
                    deserializedBusinessArtifactDefinitionActionDefinition.type = BusinessArtifactActionType.fromString(reader.getString());
                } else if ("code".equals(fieldName)) {
                    deserializedBusinessArtifactDefinitionActionDefinition.code = reader.getString();
                } else if ("name".equals(fieldName)) {
                    deserializedBusinessArtifactDefinitionActionDefinition.name = reader.getString();
                } else if ("executionType".equals(fieldName)) {
                    deserializedBusinessArtifactDefinitionActionDefinition.executionType =
                        BusinessArtifactDefinitionActionExecutionType.fromString(reader.getString());
                } else if ("batchExecutionMode".equals(fieldName)) {
                    deserializedBusinessArtifactDefinitionActionDefinition.batchExecutionMode =
                        BusinessArtifactDefinitionActionBatchExecutionMode.fromString(reader.getString());
                } else if ("roles".equals(fieldName)) {
                    List<String> roles = reader.readArray(reader1 -> reader1.getString());
                    deserializedBusinessArtifactDefinitionActionDefinition.roles = roles;
                } else if ("requireConfirmation".equals(fieldName)) {
                    deserializedBusinessArtifactDefinitionActionDefinition.requireConfirmation = reader.getNullable(JsonReader::getBoolean);
                } else if ("confirmationDescription".equals(fieldName)) {
                    deserializedBusinessArtifactDefinitionActionDefinition.confirmationDescription = reader.getString();
                } else if ("availabilityExpression".equals(fieldName)) {
                    deserializedBusinessArtifactDefinitionActionDefinition.availabilityExpression = reader.getString();
                } else if ("icon".equals(fieldName)) {
                    deserializedBusinessArtifactDefinitionActionDefinition.icon = reader.getString();
                } else if ("downloadable".equals(fieldName)) {
                    deserializedBusinessArtifactDefinitionActionDefinition.downloadable =
                        BusinessArtifactDefinitionActionDefinitionWorkflow.fromJson(reader);
                } else if ("startWorkflow".equals(fieldName)) {
                    deserializedBusinessArtifactDefinitionActionDefinition.startWorkflow =
                        BusinessArtifactDefinitionActionDefinitionWorkflow.fromJson(reader);
                } else if ("startProcess".equals(fieldName)) {
                    deserializedBusinessArtifactDefinitionActionDefinition.startProcess =
                        BusinessArtifactDefinitionActionDefinitionStartProcess.fromJson(reader);
                } else if ("createBusinessArtifact".equals(fieldName)) {
                    deserializedBusinessArtifactDefinitionActionDefinition.createBusinessArtifact =
                        BusinessArtifactDefinitionActionDefinitionCreateBusinessArtifact.fromJson(reader);
                } else {
                    reader.skipChildren();
                }
            }

            return deserializedBusinessArtifactDefinitionActionDefinition;
        });
    }
}
