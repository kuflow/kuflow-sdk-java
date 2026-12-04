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
import java.util.Objects;
import java.util.UUID;

/**
 * The BusinessArtifactDefinitionActionDefinitionStartProcess model.
 */
@Fluent
public final class BusinessArtifactDefinitionActionDefinitionStartProcess
    implements JsonSerializable<BusinessArtifactDefinitionActionDefinitionStartProcess>
{

    /*
     * The Process Definition of the process that the action starts.
     */
    @Generated
    private UUID processDefinitionId;

    /*
     * Its code, while it exists.
     */
    @Generated
    private String processDefinitionCode;

    /*
     * A jq expression over the business artifact that gives the metadata of the process.
     */
    @Generated
    private String metadataExpression;

    /**
     * Creates an instance of BusinessArtifactDefinitionActionDefinitionStartProcess class.
     */
    @Generated
    public BusinessArtifactDefinitionActionDefinitionStartProcess() {}

    /**
     * Get the processDefinitionId property: The Process Definition of the process that the action starts.
     *
     * @return the processDefinitionId value.
     */
    @Generated
    public UUID getProcessDefinitionId() {
        return this.processDefinitionId;
    }

    /**
     * Set the processDefinitionId property: The Process Definition of the process that the action starts.
     *
     * @param processDefinitionId the processDefinitionId value to set.
     * @return the BusinessArtifactDefinitionActionDefinitionStartProcess object itself.
     */
    @Generated
    public BusinessArtifactDefinitionActionDefinitionStartProcess setProcessDefinitionId(UUID processDefinitionId) {
        this.processDefinitionId = processDefinitionId;
        return this;
    }

    /**
     * Get the processDefinitionCode property: Its code, while it exists.
     *
     * @return the processDefinitionCode value.
     */
    @Generated
    public String getProcessDefinitionCode() {
        return this.processDefinitionCode;
    }

    /**
     * Set the processDefinitionCode property: Its code, while it exists.
     *
     * @param processDefinitionCode the processDefinitionCode value to set.
     * @return the BusinessArtifactDefinitionActionDefinitionStartProcess object itself.
     */
    @Generated
    public BusinessArtifactDefinitionActionDefinitionStartProcess setProcessDefinitionCode(String processDefinitionCode) {
        this.processDefinitionCode = processDefinitionCode;
        return this;
    }

    /**
     * Get the metadataExpression property: A jq expression over the business artifact that gives the metadata of the
     * process.
     *
     * @return the metadataExpression value.
     */
    @Generated
    public String getMetadataExpression() {
        return this.metadataExpression;
    }

    /**
     * Set the metadataExpression property: A jq expression over the business artifact that gives the metadata of the
     * process.
     *
     * @param metadataExpression the metadataExpression value to set.
     * @return the BusinessArtifactDefinitionActionDefinitionStartProcess object itself.
     */
    @Generated
    public BusinessArtifactDefinitionActionDefinitionStartProcess setMetadataExpression(String metadataExpression) {
        this.metadataExpression = metadataExpression;
        return this;
    }

    /**
     * {@inheritDoc}
     */
    @Generated
    @Override
    public JsonWriter toJson(JsonWriter jsonWriter) throws IOException {
        jsonWriter.writeStartObject();
        jsonWriter.writeStringField("processDefinitionId", Objects.toString(this.processDefinitionId, null));
        jsonWriter.writeStringField("processDefinitionCode", this.processDefinitionCode);
        jsonWriter.writeStringField("metadataExpression", this.metadataExpression);
        return jsonWriter.writeEndObject();
    }

    /**
     * Reads an instance of BusinessArtifactDefinitionActionDefinitionStartProcess from the JsonReader.
     *
     * @param jsonReader The JsonReader being read.
     * @return An instance of BusinessArtifactDefinitionActionDefinitionStartProcess if the JsonReader was pointing to
     * an instance of it, or null if it was pointing to JSON null.
     * @throws IllegalStateException If the deserialized JSON object was missing any required properties.
     * @throws IOException If an error occurs while reading the BusinessArtifactDefinitionActionDefinitionStartProcess.
     */
    @Generated
    public static BusinessArtifactDefinitionActionDefinitionStartProcess fromJson(JsonReader jsonReader) throws IOException {
        return jsonReader.readObject(reader -> {
            BusinessArtifactDefinitionActionDefinitionStartProcess deserializedBusinessArtifactDefinitionActionDefinitionStartProcess =
                new BusinessArtifactDefinitionActionDefinitionStartProcess();
            while (reader.nextToken() != JsonToken.END_OBJECT) {
                String fieldName = reader.getFieldName();
                reader.nextToken();

                if ("processDefinitionId".equals(fieldName)) {
                    deserializedBusinessArtifactDefinitionActionDefinitionStartProcess.processDefinitionId = reader.getNullable(
                        nonNullReader -> UUID.fromString(nonNullReader.getString())
                    );
                } else if ("processDefinitionCode".equals(fieldName)) {
                    deserializedBusinessArtifactDefinitionActionDefinitionStartProcess.processDefinitionCode = reader.getString();
                } else if ("metadataExpression".equals(fieldName)) {
                    deserializedBusinessArtifactDefinitionActionDefinitionStartProcess.metadataExpression = reader.getString();
                } else {
                    reader.skipChildren();
                }
            }

            return deserializedBusinessArtifactDefinitionActionDefinitionStartProcess;
        });
    }
}
