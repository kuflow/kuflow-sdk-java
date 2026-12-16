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

/**
 * A message of the pre-complete hook, with the names of the log of a task. An accepted completion keeps them in that
 * log; the errors of a rejected one are handed back to who completes the task.
 */
@Experimental
public class ProcessItemTaskHookMessage {

    private ProcessItemTaskHookMessageLevel level;

    /**
     * The field of the data of the task the message is about, as a JSON pointer; none for the whole task.
     */
    private String path;

    private String message;

    public ProcessItemTaskHookMessageLevel getLevel() {
        return this.level;
    }

    public void setLevel(ProcessItemTaskHookMessageLevel level) {
        this.level = level;
    }

    @Nullable
    public String getPath() {
        return this.path;
    }

    public void setPath(@Nullable String path) {
        this.path = path;
    }

    public String getMessage() {
        return this.message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
