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
 * A Temporal activity of a worker of the organization.
 */
@Fluent
public final class ProcessItemDefinitionHook implements JsonSerializable<ProcessItemDefinitionHook> {

    /*
     * The name of the activity, of 1 to 255 characters.
     */
    @Generated
    private String activityName;

    /*
     * The task queue that the worker polls, of 1 to 255 characters. The ones that KuFlow uses are not allowed.
     */
    @Generated
    private String activityTaskQueue;

    /**
     * Creates an instance of ProcessItemDefinitionHook class.
     */
    @Generated
    public ProcessItemDefinitionHook() {}

    /**
     * Get the activityName property: The name of the activity, of 1 to 255 characters.
     *
     * @return the activityName value.
     */
    @Generated
    public String getActivityName() {
        return this.activityName;
    }

    /**
     * Set the activityName property: The name of the activity, of 1 to 255 characters.
     *
     * @param activityName the activityName value to set.
     * @return the ProcessItemDefinitionHook object itself.
     */
    @Generated
    public ProcessItemDefinitionHook setActivityName(String activityName) {
        this.activityName = activityName;
        return this;
    }

    /**
     * Get the activityTaskQueue property: The task queue that the worker polls, of 1 to 255 characters. The ones that
     * KuFlow uses are not allowed.
     *
     * @return the activityTaskQueue value.
     */
    @Generated
    public String getActivityTaskQueue() {
        return this.activityTaskQueue;
    }

    /**
     * Set the activityTaskQueue property: The task queue that the worker polls, of 1 to 255 characters. The ones that
     * KuFlow uses are not allowed.
     *
     * @param activityTaskQueue the activityTaskQueue value to set.
     * @return the ProcessItemDefinitionHook object itself.
     */
    @Generated
    public ProcessItemDefinitionHook setActivityTaskQueue(String activityTaskQueue) {
        this.activityTaskQueue = activityTaskQueue;
        return this;
    }

    /**
     * {@inheritDoc}
     */
    @Generated
    @Override
    public JsonWriter toJson(JsonWriter jsonWriter) throws IOException {
        jsonWriter.writeStartObject();
        jsonWriter.writeStringField("activityName", this.activityName);
        jsonWriter.writeStringField("activityTaskQueue", this.activityTaskQueue);
        return jsonWriter.writeEndObject();
    }

    /**
     * Reads an instance of ProcessItemDefinitionHook from the JsonReader.
     *
     * @param jsonReader The JsonReader being read.
     * @return An instance of ProcessItemDefinitionHook if the JsonReader was pointing to an instance of it, or null if
     * it was pointing to JSON null.
     * @throws IllegalStateException If the deserialized JSON object was missing any required properties.
     * @throws IOException If an error occurs while reading the ProcessItemDefinitionHook.
     */
    @Generated
    public static ProcessItemDefinitionHook fromJson(JsonReader jsonReader) throws IOException {
        return jsonReader.readObject(reader -> {
            ProcessItemDefinitionHook deserializedProcessItemDefinitionHook = new ProcessItemDefinitionHook();
            while (reader.nextToken() != JsonToken.END_OBJECT) {
                String fieldName = reader.getFieldName();
                reader.nextToken();

                if ("activityName".equals(fieldName)) {
                    deserializedProcessItemDefinitionHook.activityName = reader.getString();
                } else if ("activityTaskQueue".equals(fieldName)) {
                    deserializedProcessItemDefinitionHook.activityTaskQueue = reader.getString();
                } else {
                    reader.skipChildren();
                }
            }

            return deserializedProcessItemDefinitionHook;
        });
    }
}
