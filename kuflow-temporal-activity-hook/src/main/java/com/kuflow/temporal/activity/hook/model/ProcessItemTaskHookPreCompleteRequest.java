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

package com.kuflow.temporal.activity.hook.model;

import com.kuflow.common.Experimental;
import jakarta.annotation.Nullable;
import jakarta.validation.constraints.NotNull;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;

/**
 * Sent to the pre-complete hook of a task, the activity of the worker called before the task is completed.
 */
@Experimental
public class ProcessItemTaskHookPreCompleteRequest {

    @NotNull
    private UUID processId;

    @NotNull
    private UUID processItemId;

    /**
     * The process definition of the task and the version its process runs.
     */
    @NotNull
    private ProcessDefinitionRef processDefinitionRef;

    /**
     * The task definition and the version the task was created from. The hook is shared by every version, so the version
     * tells apart the forms of the versions still running; the code, the tasks of the process definition that share the
     * same activity.
     */
    @NotNull
    private ProcessItemDefinitionRef processItemDefinitionRef;

    @NotNull
    private ProcessItemTaskHookPrincipal completedBy;

    /**
     * The data of the task, already validated by its form.
     */
    private Map<String, Object> data = new LinkedHashMap<>();

    public UUID getProcessId() {
        return this.processId;
    }

    public void setProcessId(UUID processId) {
        this.processId = processId;
    }

    public UUID getProcessItemId() {
        return this.processItemId;
    }

    public void setProcessItemId(UUID processItemId) {
        this.processItemId = processItemId;
    }

    public ProcessDefinitionRef getProcessDefinitionRef() {
        return this.processDefinitionRef;
    }

    public void setProcessDefinitionRef(ProcessDefinitionRef processDefinitionRef) {
        this.processDefinitionRef = processDefinitionRef;
    }

    public ProcessItemDefinitionRef getProcessItemDefinitionRef() {
        return this.processItemDefinitionRef;
    }

    public void setProcessItemDefinitionRef(ProcessItemDefinitionRef processItemDefinitionRef) {
        this.processItemDefinitionRef = processItemDefinitionRef;
    }

    public ProcessItemTaskHookPrincipal getCompletedBy() {
        return this.completedBy;
    }

    public void setCompletedBy(ProcessItemTaskHookPrincipal completedBy) {
        this.completedBy = completedBy;
    }

    public Map<String, Object> getData() {
        return this.data;
    }

    public void setData(@Nullable Map<String, Object> data) {
        this.data = new LinkedHashMap<>();
        if (data != null) {
            this.data.putAll(data);
        }
    }
}
