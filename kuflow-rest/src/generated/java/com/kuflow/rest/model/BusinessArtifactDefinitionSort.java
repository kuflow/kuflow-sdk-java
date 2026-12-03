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
 * How its business artifacts are sorted by default.
 */
@Fluent
public final class BusinessArtifactDefinitionSort implements JsonSerializable<BusinessArtifactDefinitionSort> {

    /*
     * What they are sorted by: createdDate, lastModifiedDate, or value.<code> for a field of its form.
     */
    @Generated
    private String code;

    /*
     * The direction property.
     */
    @Generated
    private BusinessArtifactDefinitionSortDirection direction;

    /**
     * Creates an instance of BusinessArtifactDefinitionSort class.
     */
    @Generated
    public BusinessArtifactDefinitionSort() {}

    /**
     * Get the code property: What they are sorted by: createdDate, lastModifiedDate, or value.&lt;code&gt; for a field
     * of its form.
     *
     * @return the code value.
     */
    @Generated
    public String getCode() {
        return this.code;
    }

    /**
     * Set the code property: What they are sorted by: createdDate, lastModifiedDate, or value.&lt;code&gt; for a field
     * of its form.
     *
     * @param code the code value to set.
     * @return the BusinessArtifactDefinitionSort object itself.
     */
    @Generated
    public BusinessArtifactDefinitionSort setCode(String code) {
        this.code = code;
        return this;
    }

    /**
     * Get the direction property: The direction property.
     *
     * @return the direction value.
     */
    @Generated
    public BusinessArtifactDefinitionSortDirection getDirection() {
        return this.direction;
    }

    /**
     * Set the direction property: The direction property.
     *
     * @param direction the direction value to set.
     * @return the BusinessArtifactDefinitionSort object itself.
     */
    @Generated
    public BusinessArtifactDefinitionSort setDirection(BusinessArtifactDefinitionSortDirection direction) {
        this.direction = direction;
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
        jsonWriter.writeStringField("direction", this.direction == null ? null : this.direction.toString());
        return jsonWriter.writeEndObject();
    }

    /**
     * Reads an instance of BusinessArtifactDefinitionSort from the JsonReader.
     *
     * @param jsonReader The JsonReader being read.
     * @return An instance of BusinessArtifactDefinitionSort if the JsonReader was pointing to an instance of it, or
     * null if it was pointing to JSON null.
     * @throws IllegalStateException If the deserialized JSON object was missing any required properties.
     * @throws IOException If an error occurs while reading the BusinessArtifactDefinitionSort.
     */
    @Generated
    public static BusinessArtifactDefinitionSort fromJson(JsonReader jsonReader) throws IOException {
        return jsonReader.readObject(reader -> {
            BusinessArtifactDefinitionSort deserializedBusinessArtifactDefinitionSort = new BusinessArtifactDefinitionSort();
            while (reader.nextToken() != JsonToken.END_OBJECT) {
                String fieldName = reader.getFieldName();
                reader.nextToken();

                if ("code".equals(fieldName)) {
                    deserializedBusinessArtifactDefinitionSort.code = reader.getString();
                } else if ("direction".equals(fieldName)) {
                    deserializedBusinessArtifactDefinitionSort.direction = BusinessArtifactDefinitionSortDirection.fromString(
                        reader.getString()
                    );
                } else {
                    reader.skipChildren();
                }
            }

            return deserializedBusinessArtifactDefinitionSort;
        });
    }
}
