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

package com.kuflow.temporal.activity.kuflow.model;

import com.kuflow.rest.model.JsonValue;
import com.kuflow.temporal.common.model.AbstractModel;
import java.util.UUID;

public class BusinessArtifactCreateRequest extends AbstractModel {

    private UUID id;

    private UUID businessArtifactDefinitionId;

    private UUID tenantId;

    private String applicationCode;

    private String businessArtifactDefinitionCode;

    private JsonValue data;

    public UUID getId() {
        return this.id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public UUID getBusinessArtifactDefinitionId() {
        return this.businessArtifactDefinitionId;
    }

    public void setBusinessArtifactDefinitionId(UUID businessArtifactDefinitionId) {
        this.businessArtifactDefinitionId = businessArtifactDefinitionId;
    }

    public UUID getTenantId() {
        return this.tenantId;
    }

    public void setTenantId(UUID tenantId) {
        this.tenantId = tenantId;
    }

    /**
     * The code of the application of the business artifact definition: required with {@code businessArtifactDefinitionCode},
     * as a code is only unique in its application.
     */
    public String getApplicationCode() {
        return this.applicationCode;
    }

    public void setApplicationCode(String applicationCode) {
        this.applicationCode = applicationCode;
    }

    public String getBusinessArtifactDefinitionCode() {
        return this.businessArtifactDefinitionCode;
    }

    public void setBusinessArtifactDefinitionCode(String businessArtifactDefinitionCode) {
        this.businessArtifactDefinitionCode = businessArtifactDefinitionCode;
    }

    public JsonValue getData() {
        return this.data;
    }

    public void setData(JsonValue data) {
        this.data = data;
    }
}
