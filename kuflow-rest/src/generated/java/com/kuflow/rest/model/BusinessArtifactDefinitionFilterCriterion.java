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

/**
 * The BusinessArtifactDefinitionFilterCriterion model.
 */
@Fluent
public final class BusinessArtifactDefinitionFilterCriterion implements JsonSerializable<BusinessArtifactDefinitionFilterCriterion> {

    /*
     * What it filters by, as the search of business artifacts names it.
     */
    @Generated
    private String code;

    /*
     * The operation property.
     */
    @Generated
    private BusinessArtifactDefinitionFilterOperation operation;

    /*
     * The values property.
     */
    @Generated
    private List<String> values;

    /**
     * Creates an instance of BusinessArtifactDefinitionFilterCriterion class.
     */
    @Generated
    public BusinessArtifactDefinitionFilterCriterion() {}

    /**
     * Get the code property: What it filters by, as the search of business artifacts names it.
     *
     * @return the code value.
     */
    @Generated
    public String getCode() {
        return this.code;
    }

    /**
     * Set the code property: What it filters by, as the search of business artifacts names it.
     *
     * @param code the code value to set.
     * @return the BusinessArtifactDefinitionFilterCriterion object itself.
     */
    @Generated
    public BusinessArtifactDefinitionFilterCriterion setCode(String code) {
        this.code = code;
        return this;
    }

    /**
     * Get the operation property: The operation property.
     *
     * @return the operation value.
     */
    @Generated
    public BusinessArtifactDefinitionFilterOperation getOperation() {
        return this.operation;
    }

    /**
     * Set the operation property: The operation property.
     *
     * @param operation the operation value to set.
     * @return the BusinessArtifactDefinitionFilterCriterion object itself.
     */
    @Generated
    public BusinessArtifactDefinitionFilterCriterion setOperation(BusinessArtifactDefinitionFilterOperation operation) {
        this.operation = operation;
        return this;
    }

    /**
     * Get the values property: The values property.
     *
     * @return the values value.
     */
    @Generated
    public List<String> getValues() {
        return this.values;
    }

    /**
     * Set the values property: The values property.
     *
     * @param values the values value to set.
     * @return the BusinessArtifactDefinitionFilterCriterion object itself.
     */
    @Generated
    public BusinessArtifactDefinitionFilterCriterion setValues(List<String> values) {
        this.values = values;
        return this;
    }

    /**
     * {@inheritDoc}
     */
    @Generated
    @Override
    public JsonWriter toJson(JsonWriter jsonWriter) throws IOException {
        jsonWriter.writeStartObject();
        jsonWriter.writeStringField("code", this.code);
        jsonWriter.writeStringField("operation", this.operation == null ? null : this.operation.toString());
        jsonWriter.writeArrayField("values", this.values, (writer, element) -> writer.writeString(element));
        return jsonWriter.writeEndObject();
    }

    /**
     * Reads an instance of BusinessArtifactDefinitionFilterCriterion from the JsonReader.
     *
     * @param jsonReader The JsonReader being read.
     * @return An instance of BusinessArtifactDefinitionFilterCriterion if the JsonReader was pointing to an instance of
     * it, or null if it was pointing to JSON null.
     * @throws IllegalStateException If the deserialized JSON object was missing any required properties.
     * @throws IOException If an error occurs while reading the BusinessArtifactDefinitionFilterCriterion.
     */
    @Generated
    public static BusinessArtifactDefinitionFilterCriterion fromJson(JsonReader jsonReader) throws IOException {
        return jsonReader.readObject(reader -> {
            BusinessArtifactDefinitionFilterCriterion deserializedBusinessArtifactDefinitionFilterCriterion =
                new BusinessArtifactDefinitionFilterCriterion();
            while (reader.nextToken() != JsonToken.END_OBJECT) {
                String fieldName = reader.getFieldName();
                reader.nextToken();

                if ("code".equals(fieldName)) {
                    deserializedBusinessArtifactDefinitionFilterCriterion.code = reader.getString();
                } else if ("operation".equals(fieldName)) {
                    deserializedBusinessArtifactDefinitionFilterCriterion.operation = BusinessArtifactDefinitionFilterOperation.fromString(
                        reader.getString()
                    );
                } else if ("values".equals(fieldName)) {
                    List<String> values = reader.readArray(reader1 -> reader1.getString());
                    deserializedBusinessArtifactDefinitionFilterCriterion.values = values;
                } else {
                    reader.skipChildren();
                }
            }

            return deserializedBusinessArtifactDefinitionFilterCriterion;
        });
    }
}
