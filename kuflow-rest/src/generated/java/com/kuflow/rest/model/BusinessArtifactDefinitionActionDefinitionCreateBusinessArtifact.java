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
 * The BusinessArtifactDefinitionActionDefinitionCreateBusinessArtifact model.
 */
@Fluent
public final class BusinessArtifactDefinitionActionDefinitionCreateBusinessArtifact
    implements JsonSerializable<BusinessArtifactDefinitionActionDefinitionCreateBusinessArtifact>
{

    /*
     * The code of the business artifact definition, of the same Application, that the action creates.
     */
    @Generated
    private String businessArtifactDefinitionCode;

    /*
     * A jq expression over the business artifact that gives the value of the one that it creates.
     */
    @Generated
    private String dataExpression;

    /**
     * Creates an instance of BusinessArtifactDefinitionActionDefinitionCreateBusinessArtifact class.
     */
    @Generated
    public BusinessArtifactDefinitionActionDefinitionCreateBusinessArtifact() {}

    /**
     * Get the businessArtifactDefinitionCode property: The code of the business artifact definition, of the same
     * Application, that the action creates.
     *
     * @return the businessArtifactDefinitionCode value.
     */
    @Generated
    public String getBusinessArtifactDefinitionCode() {
        return this.businessArtifactDefinitionCode;
    }

    /**
     * Set the businessArtifactDefinitionCode property: The code of the business artifact definition, of the same
     * Application, that the action creates.
     *
     * @param businessArtifactDefinitionCode the businessArtifactDefinitionCode value to set.
     * @return the BusinessArtifactDefinitionActionDefinitionCreateBusinessArtifact object itself.
     */
    @Generated
    public BusinessArtifactDefinitionActionDefinitionCreateBusinessArtifact setBusinessArtifactDefinitionCode(
        String businessArtifactDefinitionCode
    ) {
        this.businessArtifactDefinitionCode = businessArtifactDefinitionCode;
        return this;
    }

    /**
     * Get the dataExpression property: A jq expression over the business artifact that gives the value of the one that
     * it creates.
     *
     * @return the dataExpression value.
     */
    @Generated
    public String getDataExpression() {
        return this.dataExpression;
    }

    /**
     * Set the dataExpression property: A jq expression over the business artifact that gives the value of the one that
     * it creates.
     *
     * @param dataExpression the dataExpression value to set.
     * @return the BusinessArtifactDefinitionActionDefinitionCreateBusinessArtifact object itself.
     */
    @Generated
    public BusinessArtifactDefinitionActionDefinitionCreateBusinessArtifact setDataExpression(String dataExpression) {
        this.dataExpression = dataExpression;
        return this;
    }

    /**
     * {@inheritDoc}
     */
    @Generated
    @Override
    public JsonWriter toJson(JsonWriter jsonWriter) throws IOException {
        jsonWriter.writeStartObject();
        jsonWriter.writeStringField("businessArtifactDefinitionCode", this.businessArtifactDefinitionCode);
        jsonWriter.writeStringField("dataExpression", this.dataExpression);
        return jsonWriter.writeEndObject();
    }

    /**
     * Reads an instance of BusinessArtifactDefinitionActionDefinitionCreateBusinessArtifact from the JsonReader.
     *
     * @param jsonReader The JsonReader being read.
     * @return An instance of BusinessArtifactDefinitionActionDefinitionCreateBusinessArtifact if the JsonReader was
     * pointing to an instance of it, or null if it was pointing to JSON null.
     * @throws IllegalStateException If the deserialized JSON object was missing any required properties.
     * @throws IOException If an error occurs while reading the
     * BusinessArtifactDefinitionActionDefinitionCreateBusinessArtifact.
     */
    @Generated
    public static BusinessArtifactDefinitionActionDefinitionCreateBusinessArtifact fromJson(JsonReader jsonReader) throws IOException {
        return jsonReader.readObject(reader -> {
            BusinessArtifactDefinitionActionDefinitionCreateBusinessArtifact deserializedBusinessArtifactDefinitionActionDefinitionCreateBusinessArtifact =
                new BusinessArtifactDefinitionActionDefinitionCreateBusinessArtifact();
            while (reader.nextToken() != JsonToken.END_OBJECT) {
                String fieldName = reader.getFieldName();
                reader.nextToken();

                if ("businessArtifactDefinitionCode".equals(fieldName)) {
                    deserializedBusinessArtifactDefinitionActionDefinitionCreateBusinessArtifact.businessArtifactDefinitionCode =
                        reader.getString();
                } else if ("dataExpression".equals(fieldName)) {
                    deserializedBusinessArtifactDefinitionActionDefinitionCreateBusinessArtifact.dataExpression = reader.getString();
                } else {
                    reader.skipChildren();
                }
            }

            return deserializedBusinessArtifactDefinitionActionDefinitionCreateBusinessArtifact;
        });
    }
}
