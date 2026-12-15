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

package com.kuflow.temporal.activity.hook;

import com.kuflow.common.Experimental;
import com.kuflow.temporal.activity.hook.model.ProcessItemTaskHookPreCompleteRequest;
import com.kuflow.temporal.activity.hook.model.ProcessItemTaskHookPreCompleteResponse;
import io.temporal.activity.ActivityInterface;
import io.temporal.activity.ActivityMethod;

/**
 * The hooks that KuFlow calls on a worker, one method per hook. Their activity types are {@code KuFlow_Hook_} plus the
 * capitalized method name, the names to set on the definitions together with the task queue the worker polls.
 *
 * <p>One implementation serves every task that names its activity on that task queue: the request tells which task
 * definition it is. A worker that needs other names declares its own activity interface with these models.
 */
@Experimental
@ActivityInterface(namePrefix = "KuFlow_Hook_")
public interface HookActivities {
    /**
     * The pre-complete hook of a task, {@code KuFlow_Hook_ProcessItemTaskPreComplete}: called when the task is completed,
     * before it is, whoever completes it.
     *
     * @param request the task, its process and task definitions, who completes it and its data
     * @return whether the task is completed, as it is or with other data, and the messages for its log or its errors
     */
    @ActivityMethod
    ProcessItemTaskHookPreCompleteResponse processItemTaskPreComplete(ProcessItemTaskHookPreCompleteRequest request);
}
