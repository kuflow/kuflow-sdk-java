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
import com.azure.core.util.CoreUtils;
import com.azure.json.JsonReader;
import com.azure.json.JsonToken;
import com.azure.json.JsonWriter;
import java.io.IOException;
import java.time.OffsetDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

/**
 * A whole Application: the business artifact definitions that it groups, live and in their order, and the
 * permissions of each one and of the Application. Its parts refer to each other by code: a business artifact
 * definition that an action creates.
 */
@Fluent
public final class Application extends AbstractAudited {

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
     * Whether the Application is confidential: its business artifacts are encrypted with its own key.
     */
    @Generated
    private Boolean encrypted;

    /*
     * The tenantId property.
     */
    @Generated
    private UUID tenantId;

    /*
     * A hash of the whole Application. Any change in it gives another one, including a change in its
     * permissions or in one of its business artifact definitions.
     */
    @Generated
    private String revision;

    /*
     * The rbacEntries property.
     */
    @Generated
    private List<ApplicationRbacEntry> rbacEntries;

    /*
     * Its live business artifact definitions, in their order.
     */
    @Generated
    private List<BusinessArtifactDefinition> businessArtifactDefinitions;

    /**
     * Creates an instance of Application class.
     */
    @Generated
    public Application() {}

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
     * @return the Application object itself.
     */
    @Generated
    public Application setId(UUID id) {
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
     * @return the Application object itself.
     */
    @Generated
    public Application setCode(String code) {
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
     * @return the Application object itself.
     */
    @Generated
    public Application setName(String name) {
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
     * @return the Application object itself.
     */
    @Generated
    public Application setDescription(String description) {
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
     * @return the Application object itself.
     */
    @Generated
    public Application setIcon(String icon) {
        this.icon = icon;
        return this;
    }

    /**
     * Get the encrypted property: Whether the Application is confidential: its business artifacts are encrypted with
     * its own key.
     *
     * @return the encrypted value.
     */
    @Generated
    public Boolean isEncrypted() {
        return this.encrypted;
    }

    /**
     * Set the encrypted property: Whether the Application is confidential: its business artifacts are encrypted with
     * its own key.
     *
     * @param encrypted the encrypted value to set.
     * @return the Application object itself.
     */
    @Generated
    public Application setEncrypted(Boolean encrypted) {
        this.encrypted = encrypted;
        return this;
    }

    /**
     * Get the tenantId property: The tenantId property.
     *
     * @return the tenantId value.
     */
    @Generated
    public UUID getTenantId() {
        return this.tenantId;
    }

    /**
     * Set the tenantId property: The tenantId property.
     *
     * @param tenantId the tenantId value to set.
     * @return the Application object itself.
     */
    @Generated
    public Application setTenantId(UUID tenantId) {
        this.tenantId = tenantId;
        return this;
    }

    /**
     * Get the revision property: A hash of the whole Application. Any change in it gives another one, including a
     * change in its
     * permissions or in one of its business artifact definitions.
     *
     * @return the revision value.
     */
    @Generated
    public String getRevision() {
        return this.revision;
    }

    /**
     * Set the revision property: A hash of the whole Application. Any change in it gives another one, including a
     * change in its
     * permissions or in one of its business artifact definitions.
     *
     * @param revision the revision value to set.
     * @return the Application object itself.
     */
    @Generated
    public Application setRevision(String revision) {
        this.revision = revision;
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
     * @return the Application object itself.
     */
    @Generated
    public Application setRbacEntries(List<ApplicationRbacEntry> rbacEntries) {
        this.rbacEntries = rbacEntries;
        return this;
    }

    /**
     * Get the businessArtifactDefinitions property: Its live business artifact definitions, in their order.
     *
     * @return the businessArtifactDefinitions value.
     */
    @Generated
    public List<BusinessArtifactDefinition> getBusinessArtifactDefinitions() {
        return this.businessArtifactDefinitions;
    }

    /**
     * Set the businessArtifactDefinitions property: Its live business artifact definitions, in their order.
     *
     * @param businessArtifactDefinitions the businessArtifactDefinitions value to set.
     * @return the Application object itself.
     */
    @Generated
    public Application setBusinessArtifactDefinitions(List<BusinessArtifactDefinition> businessArtifactDefinitions) {
        this.businessArtifactDefinitions = businessArtifactDefinitions;
        return this;
    }

    /**
     * {@inheritDoc}
     */
    @Generated
    @Override
    public Application setCreatedBy(UUID createdBy) {
        super.setCreatedBy(createdBy);
        return this;
    }

    /**
     * {@inheritDoc}
     */
    @Generated
    @Override
    public Application setCreatedAt(OffsetDateTime createdAt) {
        super.setCreatedAt(createdAt);
        return this;
    }

    /**
     * {@inheritDoc}
     */
    @Generated
    @Override
    public Application setLastModifiedBy(UUID lastModifiedBy) {
        super.setLastModifiedBy(lastModifiedBy);
        return this;
    }

    /**
     * {@inheritDoc}
     */
    @Generated
    @Override
    public Application setLastModifiedAt(OffsetDateTime lastModifiedAt) {
        super.setLastModifiedAt(lastModifiedAt);
        return this;
    }

    /**
     * {@inheritDoc}
     */
    @Generated
    @Override
    public JsonWriter toJson(JsonWriter jsonWriter) throws IOException {
        jsonWriter.writeStartObject();
        jsonWriter.writeStringField("createdBy", Objects.toString(getCreatedBy(), null));
        jsonWriter.writeStringField(
            "createdAt",
            getCreatedAt() == null ? null : DateTimeFormatter.ISO_OFFSET_DATE_TIME.format(getCreatedAt())
        );
        jsonWriter.writeStringField("lastModifiedBy", Objects.toString(getLastModifiedBy(), null));
        jsonWriter.writeStringField(
            "lastModifiedAt",
            getLastModifiedAt() == null ? null : DateTimeFormatter.ISO_OFFSET_DATE_TIME.format(getLastModifiedAt())
        );
        jsonWriter.writeStringField("id", Objects.toString(this.id, null));
        jsonWriter.writeStringField("code", this.code);
        jsonWriter.writeStringField("name", this.name);
        jsonWriter.writeStringField("tenantId", Objects.toString(this.tenantId, null));
        jsonWriter.writeStringField("revision", this.revision);
        jsonWriter.writeArrayField("rbacEntries", this.rbacEntries, (writer, element) -> writer.writeJson(element));
        jsonWriter.writeArrayField("businessArtifactDefinitions", this.businessArtifactDefinitions, (writer, element) ->
            writer.writeJson(element)
        );
        jsonWriter.writeStringField("description", this.description);
        jsonWriter.writeStringField("icon", this.icon);
        jsonWriter.writeBooleanField("encrypted", this.encrypted);
        return jsonWriter.writeEndObject();
    }

    /**
     * Reads an instance of Application from the JsonReader.
     *
     * @param jsonReader The JsonReader being read.
     * @return An instance of Application if the JsonReader was pointing to an instance of it, or null if it was
     * pointing to JSON null.
     * @throws IllegalStateException If the deserialized JSON object was missing any required properties.
     * @throws IOException If an error occurs while reading the Application.
     */
    @Generated
    public static Application fromJson(JsonReader jsonReader) throws IOException {
        return jsonReader.readObject(reader -> {
            Application deserializedApplication = new Application();
            while (reader.nextToken() != JsonToken.END_OBJECT) {
                String fieldName = reader.getFieldName();
                reader.nextToken();

                if ("createdBy".equals(fieldName)) {
                    deserializedApplication.setCreatedBy(reader.getNullable(nonNullReader -> UUID.fromString(nonNullReader.getString())));
                } else if ("createdAt".equals(fieldName)) {
                    deserializedApplication.setCreatedAt(
                        reader.getNullable(nonNullReader -> CoreUtils.parseBestOffsetDateTime(nonNullReader.getString()))
                    );
                } else if ("lastModifiedBy".equals(fieldName)) {
                    deserializedApplication.setLastModifiedBy(
                        reader.getNullable(nonNullReader -> UUID.fromString(nonNullReader.getString()))
                    );
                } else if ("lastModifiedAt".equals(fieldName)) {
                    deserializedApplication.setLastModifiedAt(
                        reader.getNullable(nonNullReader -> CoreUtils.parseBestOffsetDateTime(nonNullReader.getString()))
                    );
                } else if ("id".equals(fieldName)) {
                    deserializedApplication.id = reader.getNullable(nonNullReader -> UUID.fromString(nonNullReader.getString()));
                } else if ("code".equals(fieldName)) {
                    deserializedApplication.code = reader.getString();
                } else if ("name".equals(fieldName)) {
                    deserializedApplication.name = reader.getString();
                } else if ("tenantId".equals(fieldName)) {
                    deserializedApplication.tenantId = reader.getNullable(nonNullReader -> UUID.fromString(nonNullReader.getString()));
                } else if ("revision".equals(fieldName)) {
                    deserializedApplication.revision = reader.getString();
                } else if ("rbacEntries".equals(fieldName)) {
                    List<ApplicationRbacEntry> rbacEntries = reader.readArray(reader1 -> ApplicationRbacEntry.fromJson(reader1));
                    deserializedApplication.rbacEntries = rbacEntries;
                } else if ("businessArtifactDefinitions".equals(fieldName)) {
                    List<BusinessArtifactDefinition> businessArtifactDefinitions = reader.readArray(reader1 ->
                        BusinessArtifactDefinition.fromJson(reader1)
                    );
                    deserializedApplication.businessArtifactDefinitions = businessArtifactDefinitions;
                } else if ("description".equals(fieldName)) {
                    deserializedApplication.description = reader.getString();
                } else if ("icon".equals(fieldName)) {
                    deserializedApplication.icon = reader.getString();
                } else if ("encrypted".equals(fieldName)) {
                    deserializedApplication.encrypted = reader.getNullable(JsonReader::getBoolean);
                } else {
                    reader.skipChildren();
                }
            }

            return deserializedApplication;
        });
    }
}
