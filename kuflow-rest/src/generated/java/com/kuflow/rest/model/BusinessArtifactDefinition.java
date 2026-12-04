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
 * A business artifact definition of an Application: the form of the value of its business artifacts, the
 * actions that their users can run, and how they are listed by default.
 */
@Fluent
public final class BusinessArtifactDefinition implements JsonSerializable<BusinessArtifactDefinition> {

    /*
     * The id property.
     */
    @Generated
    private UUID id;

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
     * The description property.
     */
    @Generated
    private String description;

    /*
     * The icon property.
     */
    @Generated
    private String icon;

    /*
     * A form, with its parts as JSON.
     */
    @Generated
    private BusinessArtifactDefinitionJsonDefinition valueDefinition;

    /*
     * The actionDefinitions property.
     */
    @Generated
    private List<BusinessArtifactDefinitionActionDefinition> actionDefinitions;

    /*
     * The criteria that its business artifacts are listed with by default.
     */
    @Generated
    private List<BusinessArtifactDefinitionFilterCriterion> defaultFilter;

    /*
     * How its business artifacts are sorted by default.
     */
    @Generated
    private BusinessArtifactDefinitionSort defaultSort;

    /*
     * The rbacEntries property.
     */
    @Generated
    private List<ApplicationRbacEntry> rbacEntries;

    /**
     * Creates an instance of BusinessArtifactDefinition class.
     */
    @Generated
    public BusinessArtifactDefinition() {}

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
     * @return the BusinessArtifactDefinition object itself.
     */
    @Generated
    public BusinessArtifactDefinition setId(UUID id) {
        this.id = id;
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
     * @return the BusinessArtifactDefinition object itself.
     */
    @Generated
    public BusinessArtifactDefinition setCode(String code) {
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
     * @return the BusinessArtifactDefinition object itself.
     */
    @Generated
    public BusinessArtifactDefinition setName(String name) {
        this.name = name;
        return this;
    }

    /**
     * Get the description property: The description property.
     *
     * @return the description value.
     */
    @Generated
    public String getDescription() {
        return this.description;
    }

    /**
     * Set the description property: The description property.
     *
     * @param description the description value to set.
     * @return the BusinessArtifactDefinition object itself.
     */
    @Generated
    public BusinessArtifactDefinition setDescription(String description) {
        this.description = description;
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
     * @return the BusinessArtifactDefinition object itself.
     */
    @Generated
    public BusinessArtifactDefinition setIcon(String icon) {
        this.icon = icon;
        return this;
    }

    /**
     * Get the valueDefinition property: A form, with its parts as JSON.
     *
     * @return the valueDefinition value.
     */
    @Generated
    public BusinessArtifactDefinitionJsonDefinition getValueDefinition() {
        return this.valueDefinition;
    }

    /**
     * Set the valueDefinition property: A form, with its parts as JSON.
     *
     * @param valueDefinition the valueDefinition value to set.
     * @return the BusinessArtifactDefinition object itself.
     */
    @Generated
    public BusinessArtifactDefinition setValueDefinition(BusinessArtifactDefinitionJsonDefinition valueDefinition) {
        this.valueDefinition = valueDefinition;
        return this;
    }

    /**
     * Get the actionDefinitions property: The actionDefinitions property.
     *
     * @return the actionDefinitions value.
     */
    @Generated
    public List<BusinessArtifactDefinitionActionDefinition> getActionDefinitions() {
        return this.actionDefinitions;
    }

    /**
     * Set the actionDefinitions property: The actionDefinitions property.
     *
     * @param actionDefinitions the actionDefinitions value to set.
     * @return the BusinessArtifactDefinition object itself.
     */
    @Generated
    public BusinessArtifactDefinition setActionDefinitions(List<BusinessArtifactDefinitionActionDefinition> actionDefinitions) {
        this.actionDefinitions = actionDefinitions;
        return this;
    }

    /**
     * Get the defaultFilter property: The criteria that its business artifacts are listed with by default.
     *
     * @return the defaultFilter value.
     */
    @Generated
    public List<BusinessArtifactDefinitionFilterCriterion> getDefaultFilter() {
        return this.defaultFilter;
    }

    /**
     * Set the defaultFilter property: The criteria that its business artifacts are listed with by default.
     *
     * @param defaultFilter the defaultFilter value to set.
     * @return the BusinessArtifactDefinition object itself.
     */
    @Generated
    public BusinessArtifactDefinition setDefaultFilter(List<BusinessArtifactDefinitionFilterCriterion> defaultFilter) {
        this.defaultFilter = defaultFilter;
        return this;
    }

    /**
     * Get the defaultSort property: How its business artifacts are sorted by default.
     *
     * @return the defaultSort value.
     */
    @Generated
    public BusinessArtifactDefinitionSort getDefaultSort() {
        return this.defaultSort;
    }

    /**
     * Set the defaultSort property: How its business artifacts are sorted by default.
     *
     * @param defaultSort the defaultSort value to set.
     * @return the BusinessArtifactDefinition object itself.
     */
    @Generated
    public BusinessArtifactDefinition setDefaultSort(BusinessArtifactDefinitionSort defaultSort) {
        this.defaultSort = defaultSort;
        return this;
    }

    /**
     * Get the rbacEntries property: The rbacEntries property.
     *
     * @return the rbacEntries value.
     */
    @Generated
    public List<ApplicationRbacEntry> getRbacEntries() {
        return this.rbacEntries;
    }

    /**
     * Set the rbacEntries property: The rbacEntries property.
     *
     * @param rbacEntries the rbacEntries value to set.
     * @return the BusinessArtifactDefinition object itself.
     */
    @Generated
    public BusinessArtifactDefinition setRbacEntries(List<ApplicationRbacEntry> rbacEntries) {
        this.rbacEntries = rbacEntries;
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
        jsonWriter.writeStringField("code", this.code);
        jsonWriter.writeStringField("name", this.name);
        jsonWriter.writeStringField("description", this.description);
        jsonWriter.writeJsonField("valueDefinition", this.valueDefinition);
        jsonWriter.writeArrayField("actionDefinitions", this.actionDefinitions, (writer, element) -> writer.writeJson(element));
        jsonWriter.writeArrayField("defaultFilter", this.defaultFilter, (writer, element) -> writer.writeJson(element));
        jsonWriter.writeArrayField("rbacEntries", this.rbacEntries, (writer, element) -> writer.writeJson(element));
        jsonWriter.writeStringField("icon", this.icon);
        jsonWriter.writeJsonField("defaultSort", this.defaultSort);
        return jsonWriter.writeEndObject();
    }

    /**
     * Reads an instance of BusinessArtifactDefinition from the JsonReader.
     *
     * @param jsonReader The JsonReader being read.
     * @return An instance of BusinessArtifactDefinition if the JsonReader was pointing to an instance of it, or null if
     * it was pointing to JSON null.
     * @throws IllegalStateException If the deserialized JSON object was missing any required properties.
     * @throws IOException If an error occurs while reading the BusinessArtifactDefinition.
     */
    @Generated
    public static BusinessArtifactDefinition fromJson(JsonReader jsonReader) throws IOException {
        return jsonReader.readObject(reader -> {
            BusinessArtifactDefinition deserializedBusinessArtifactDefinition = new BusinessArtifactDefinition();
            while (reader.nextToken() != JsonToken.END_OBJECT) {
                String fieldName = reader.getFieldName();
                reader.nextToken();

                if ("id".equals(fieldName)) {
                    deserializedBusinessArtifactDefinition.id = reader.getNullable(nonNullReader ->
                        UUID.fromString(nonNullReader.getString())
                    );
                } else if ("code".equals(fieldName)) {
                    deserializedBusinessArtifactDefinition.code = reader.getString();
                } else if ("name".equals(fieldName)) {
                    deserializedBusinessArtifactDefinition.name = reader.getString();
                } else if ("description".equals(fieldName)) {
                    deserializedBusinessArtifactDefinition.description = reader.getString();
                } else if ("valueDefinition".equals(fieldName)) {
                    deserializedBusinessArtifactDefinition.valueDefinition = BusinessArtifactDefinitionJsonDefinition.fromJson(reader);
                } else if ("actionDefinitions".equals(fieldName)) {
                    List<BusinessArtifactDefinitionActionDefinition> actionDefinitions = reader.readArray(reader1 ->
                        BusinessArtifactDefinitionActionDefinition.fromJson(reader1)
                    );
                    deserializedBusinessArtifactDefinition.actionDefinitions = actionDefinitions;
                } else if ("defaultFilter".equals(fieldName)) {
                    List<BusinessArtifactDefinitionFilterCriterion> defaultFilter = reader.readArray(reader1 ->
                        BusinessArtifactDefinitionFilterCriterion.fromJson(reader1)
                    );
                    deserializedBusinessArtifactDefinition.defaultFilter = defaultFilter;
                } else if ("rbacEntries".equals(fieldName)) {
                    List<ApplicationRbacEntry> rbacEntries = reader.readArray(reader1 -> ApplicationRbacEntry.fromJson(reader1));
                    deserializedBusinessArtifactDefinition.rbacEntries = rbacEntries;
                } else if ("icon".equals(fieldName)) {
                    deserializedBusinessArtifactDefinition.icon = reader.getString();
                } else if ("defaultSort".equals(fieldName)) {
                    deserializedBusinessArtifactDefinition.defaultSort = BusinessArtifactDefinitionSort.fromJson(reader);
                } else {
                    reader.skipChildren();
                }
            }

            return deserializedBusinessArtifactDefinition;
        });
    }
}
