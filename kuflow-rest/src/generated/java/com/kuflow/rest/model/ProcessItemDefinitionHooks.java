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
 * Activities of a worker of the organization that a task calls at a given moment, and waits for. Only a task has
 * them. They belong to the task, not to a version of the Process Definition: every version has the same ones, and
 * processes already started call them as they are now. So `updateProcessDefinition` changes them only while the
 * draft is the only version that has the task.
 *
 * `processItemTaskPreComplete` is called when the task is completed, before it is, whoever completes it: a user,
 * an application or a robot. The activity receives:
 * - `processId` and `processItemId`;
 * - `processDefinitionRef` and `processItemDefinitionRef`: the definitions and the versions that the process and
 * the task run, so that a worker can tell apart the forms of the versions still running;
 * - `completedBy`: the principal that completes the task (`id` and `type`: `USER`, `APPLICATION` or `SYSTEM`);
 * - `data`: the data of the task, already valid for its form.
 *
 * It answers:
 * - `result`: `OK` lets the task be completed; `OK_AND_UPDATE` completes it with the `data` of the answer, which
 * has to be valid for the form of the task, read only fields included; `REJECTED` keeps the task as it is, and
 * needs one `ERROR` message at least;
 * - `messages`: each with a `level` (`INFO`, `WARN` or `ERROR`), a `message`, and an optional `path`, the JSON
 * Pointer (RFC 6901) of a field in the data of the task, e.g. `/items/2/amount`; in a key, `~1` stands for `/`
 * and `~0` for `~`. `ERROR` messages only go with `REJECTED`.
 *
 * When the task is completed, the messages are added to its log. An answer that breaks these rules is a failure
 * of the hook: see `completeProcessItemTask`.
 */
@Fluent
public final class ProcessItemDefinitionHooks implements JsonSerializable<ProcessItemDefinitionHooks> {

    /*
     * A Temporal activity of a worker of the organization.
     */
    @Generated
    private ProcessItemDefinitionHook processItemTaskPreComplete;

    /**
     * Creates an instance of ProcessItemDefinitionHooks class.
     */
    @Generated
    public ProcessItemDefinitionHooks() {}

    /**
     * Get the processItemTaskPreComplete property: A Temporal activity of a worker of the organization.
     *
     * @return the processItemTaskPreComplete value.
     */
    @Generated
    public ProcessItemDefinitionHook getProcessItemTaskPreComplete() {
        return this.processItemTaskPreComplete;
    }

    /**
     * Set the processItemTaskPreComplete property: A Temporal activity of a worker of the organization.
     *
     * @param processItemTaskPreComplete the processItemTaskPreComplete value to set.
     * @return the ProcessItemDefinitionHooks object itself.
     */
    @Generated
    public ProcessItemDefinitionHooks setProcessItemTaskPreComplete(ProcessItemDefinitionHook processItemTaskPreComplete) {
        this.processItemTaskPreComplete = processItemTaskPreComplete;
        return this;
    }

    /**
     * {@inheritDoc}
     */
    @Generated
    @Override
    public JsonWriter toJson(JsonWriter jsonWriter) throws IOException {
        jsonWriter.writeStartObject();
        jsonWriter.writeJsonField("processItemTaskPreComplete", this.processItemTaskPreComplete);
        return jsonWriter.writeEndObject();
    }

    /**
     * Reads an instance of ProcessItemDefinitionHooks from the JsonReader.
     *
     * @param jsonReader The JsonReader being read.
     * @return An instance of ProcessItemDefinitionHooks if the JsonReader was pointing to an instance of it, or null if
     * it was pointing to JSON null.
     * @throws IOException If an error occurs while reading the ProcessItemDefinitionHooks.
     */
    @Generated
    public static ProcessItemDefinitionHooks fromJson(JsonReader jsonReader) throws IOException {
        return jsonReader.readObject(reader -> {
            ProcessItemDefinitionHooks deserializedProcessItemDefinitionHooks = new ProcessItemDefinitionHooks();
            while (reader.nextToken() != JsonToken.END_OBJECT) {
                String fieldName = reader.getFieldName();
                reader.nextToken();

                if ("processItemTaskPreComplete".equals(fieldName)) {
                    deserializedProcessItemDefinitionHooks.processItemTaskPreComplete = ProcessItemDefinitionHook.fromJson(reader);
                } else {
                    reader.skipChildren();
                }
            }

            return deserializedProcessItemDefinitionHooks;
        });
    }
}
