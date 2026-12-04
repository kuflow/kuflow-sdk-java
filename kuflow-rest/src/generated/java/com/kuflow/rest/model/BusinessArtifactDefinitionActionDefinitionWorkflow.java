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

/**
 * The workflow that an action of type DOWNLOADABLE or START_WORKFLOW starts, and the form of its input.
 */
@Fluent
public final class BusinessArtifactDefinitionActionDefinitionWorkflow
    implements JsonSerializable<BusinessArtifactDefinitionActionDefinitionWorkflow>
{

    /*
     * The taskQueue property.
     */
    @Generated
    private String taskQueue;

    /*
     * The workflowType property.
     */
    @Generated
    private String workflowType;

    /*
     * A form, with its parts as JSON.
     */
    @Generated
    private BusinessArtifactDefinitionJsonDefinition inputDefinition;

    /**
     * Creates an instance of BusinessArtifactDefinitionActionDefinitionWorkflow class.
     */
    @Generated
    public BusinessArtifactDefinitionActionDefinitionWorkflow() {}

    /**
     * Get the taskQueue property: The taskQueue property.
     *
     * @return the taskQueue value.
     */
    @Generated
    public String getTaskQueue() {
        return this.taskQueue;
    }

    /**
     * Set the taskQueue property: The taskQueue property.
     *
     * @param taskQueue the taskQueue value to set.
     * @return the BusinessArtifactDefinitionActionDefinitionWorkflow object itself.
     */
    @Generated
    public BusinessArtifactDefinitionActionDefinitionWorkflow setTaskQueue(String taskQueue) {
        this.taskQueue = taskQueue;
        return this;
    }

    /**
     * Get the workflowType property: The workflowType property.
     *
     * @return the workflowType value.
     */
    @Generated
    public String getWorkflowType() {
        return this.workflowType;
    }

    /**
     * Set the workflowType property: The workflowType property.
     *
     * @param workflowType the workflowType value to set.
     * @return the BusinessArtifactDefinitionActionDefinitionWorkflow object itself.
     */
    @Generated
    public BusinessArtifactDefinitionActionDefinitionWorkflow setWorkflowType(String workflowType) {
        this.workflowType = workflowType;
        return this;
    }

    /**
     * Get the inputDefinition property: A form, with its parts as JSON.
     *
     * @return the inputDefinition value.
     */
    @Generated
    public BusinessArtifactDefinitionJsonDefinition getInputDefinition() {
        return this.inputDefinition;
    }

    /**
     * Set the inputDefinition property: A form, with its parts as JSON.
     *
     * @param inputDefinition the inputDefinition value to set.
     * @return the BusinessArtifactDefinitionActionDefinitionWorkflow object itself.
     */
    @Generated
    public BusinessArtifactDefinitionActionDefinitionWorkflow setInputDefinition(BusinessArtifactDefinitionJsonDefinition inputDefinition) {
        this.inputDefinition = inputDefinition;
        return this;
    }

    /**
     * {@inheritDoc}
     */
    @Generated
    @Override
    public JsonWriter toJson(JsonWriter jsonWriter) throws IOException {
        jsonWriter.writeStartObject();
        jsonWriter.writeStringField("taskQueue", this.taskQueue);
        jsonWriter.writeStringField("workflowType", this.workflowType);
        jsonWriter.writeJsonField("inputDefinition", this.inputDefinition);
        return jsonWriter.writeEndObject();
    }

    /**
     * Reads an instance of BusinessArtifactDefinitionActionDefinitionWorkflow from the JsonReader.
     *
     * @param jsonReader The JsonReader being read.
     * @return An instance of BusinessArtifactDefinitionActionDefinitionWorkflow if the JsonReader was pointing to an
     * instance of it, or null if it was pointing to JSON null.
     * @throws IOException If an error occurs while reading the BusinessArtifactDefinitionActionDefinitionWorkflow.
     */
    @Generated
    public static BusinessArtifactDefinitionActionDefinitionWorkflow fromJson(JsonReader jsonReader) throws IOException {
        return jsonReader.readObject(reader -> {
            BusinessArtifactDefinitionActionDefinitionWorkflow deserializedBusinessArtifactDefinitionActionDefinitionWorkflow =
                new BusinessArtifactDefinitionActionDefinitionWorkflow();
            while (reader.nextToken() != JsonToken.END_OBJECT) {
                String fieldName = reader.getFieldName();
                reader.nextToken();

                if ("taskQueue".equals(fieldName)) {
                    deserializedBusinessArtifactDefinitionActionDefinitionWorkflow.taskQueue = reader.getString();
                } else if ("workflowType".equals(fieldName)) {
                    deserializedBusinessArtifactDefinitionActionDefinitionWorkflow.workflowType = reader.getString();
                } else if ("inputDefinition".equals(fieldName)) {
                    deserializedBusinessArtifactDefinitionActionDefinitionWorkflow.inputDefinition =
                        BusinessArtifactDefinitionJsonDefinition.fromJson(reader);
                } else {
                    reader.skipChildren();
                }
            }

            return deserializedBusinessArtifactDefinitionActionDefinitionWorkflow;
        });
    }
}
