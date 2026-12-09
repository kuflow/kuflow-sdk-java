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

import static java.util.Collections.unmodifiableList;

import com.kuflow.rest.model.DeletedQueryParam;
import com.kuflow.rest.util.SearchCriteriaUtils;
import com.kuflow.temporal.common.model.AbstractModel;
import java.util.LinkedList;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

public class BusinessArtifactFindRequest extends AbstractModel {

    /**
     * The number of records returned within a single API call.
     */
    private Integer size;

    /**
     * The page number of the current page in the returned records, 0 is the first page.
     */
    private Integer page;

    /**
     * Sorting criteria in the format: property{,asc|desc}. Example: createdAt,desc
     * <p>Default sort order is ascending. Multiple sort criteria are supported.
     * <p>Please refer to the method description for supported properties.
     */
    private final List<String> sorts = new LinkedList<>();

    /**
     * Filter by tenantId.
     */
    private final List<UUID> tenantIds = new LinkedList<>();

    /**
     * Filter by application codes. With {@code businessArtifactDefinitionCodes}, only the definitions of those applications
     * match: a code is only unique in its application.
     */
    private final List<String> applicationCodes = new LinkedList<>();

    /**
     * Filter by an array of business artifact definition ids.
     */
    private final List<UUID> businessArtifactDefinitionIds = new LinkedList<>();

    /**
     * Filter by an array of business artifact definition codes.
     */
    private final List<String> businessArtifactDefinitionCodes = new LinkedList<>();

    /**
     * Filter by indexed field values.
     */
    private final List<String> values = new LinkedList<>();

    /**
     * Soft-deleted Business Artifacts filtering mode; when {@code null}, {@link DeletedQueryParam#EXCLUDE} applies. With
     * {@link DeletedQueryParam#INCLUDE} or {@link DeletedQueryParam#ONLY}, deleted Business Artifacts are returned with their
     * {@code deletedAt} and {@code deletedBy} fields set. They are only returned when the request identifies exactly one
     * Business Artifact Definition (by exactly one {@code businessArtifactDefinitionId}, or by exactly one
     * {@code businessArtifactDefinitionCode} together with exactly one {@code tenantId} and exactly one
     * {@code applicationCode}, as a code is only unique in its application) and the credentials can archive or supervise
     * its Business Artifacts; otherwise they are silently left out.
     */
    private DeletedQueryParam deleted;

    public Integer getSize() {
        return this.size;
    }

    public BusinessArtifactFindRequest setSize(Integer size) {
        this.size = size;

        return this;
    }

    public Integer getPage() {
        return this.page;
    }

    public BusinessArtifactFindRequest setPage(Integer page) {
        this.page = page;

        return this;
    }

    public List<String> getSorts() {
        return unmodifiableList(this.sorts);
    }

    public BusinessArtifactFindRequest setSorts(List<String> sorts) {
        this.sorts.clear();
        if (sorts != null) {
            this.sorts.addAll(sorts);
        }

        return this;
    }

    public BusinessArtifactFindRequest setSort(String sort) {
        Objects.requireNonNull(sort, "'sort' is required");

        return this.setSorts(List.of(sort));
    }

    public BusinessArtifactFindRequest addSort(String sort) {
        Objects.requireNonNull(sort, "'sort' is required");
        if (!this.sorts.contains(sort)) {
            this.sorts.add(sort);
        }

        return this;
    }

    public BusinessArtifactFindRequest removeSort(String sort) {
        Objects.requireNonNull(sort, "'sort' is required");
        this.sorts.remove(sort);

        return this;
    }

    public List<UUID> getTenantIds() {
        return unmodifiableList(this.tenantIds);
    }

    public BusinessArtifactFindRequest setTenantIds(List<UUID> tenantIds) {
        this.tenantIds.clear();
        if (tenantIds != null) {
            this.tenantIds.addAll(tenantIds);
        }

        return this;
    }

    public BusinessArtifactFindRequest setTenantId(UUID tenantId) {
        Objects.requireNonNull(tenantId, "'tenantId' is required");

        return this.setTenantIds(List.of(tenantId));
    }

    public BusinessArtifactFindRequest addTenantId(UUID tenantId) {
        Objects.requireNonNull(tenantId, "'tenantId' is required");
        if (!this.tenantIds.contains(tenantId)) {
            this.tenantIds.add(tenantId);
        }

        return this;
    }

    public BusinessArtifactFindRequest removeTenantId(UUID tenantId) {
        Objects.requireNonNull(tenantId, "'tenantId' is required");
        this.tenantIds.remove(tenantId);

        return this;
    }

    public List<String> getApplicationCodes() {
        return unmodifiableList(this.applicationCodes);
    }

    public BusinessArtifactFindRequest setApplicationCodes(List<String> applicationCodes) {
        this.applicationCodes.clear();
        if (applicationCodes != null) {
            this.applicationCodes.addAll(applicationCodes);
        }

        return this;
    }

    public BusinessArtifactFindRequest setApplicationCode(String applicationCode) {
        Objects.requireNonNull(applicationCode, "'applicationCode' is required");

        return this.setApplicationCodes(List.of(applicationCode));
    }

    public BusinessArtifactFindRequest addApplicationCode(String applicationCode) {
        Objects.requireNonNull(applicationCode, "'applicationCode' is required");
        if (!this.applicationCodes.contains(applicationCode)) {
            this.applicationCodes.add(applicationCode);
        }

        return this;
    }

    public BusinessArtifactFindRequest removeApplicationCode(String applicationCode) {
        Objects.requireNonNull(applicationCode, "'applicationCode' is required");
        this.applicationCodes.remove(applicationCode);

        return this;
    }

    public List<UUID> getBusinessArtifactDefinitionIds() {
        return unmodifiableList(this.businessArtifactDefinitionIds);
    }

    public BusinessArtifactFindRequest setBusinessArtifactDefinitionIds(List<UUID> businessArtifactDefinitionIds) {
        this.businessArtifactDefinitionIds.clear();
        if (businessArtifactDefinitionIds != null) {
            this.businessArtifactDefinitionIds.addAll(businessArtifactDefinitionIds);
        }

        return this;
    }

    public BusinessArtifactFindRequest setBusinessArtifactDefinitionId(UUID businessArtifactDefinitionId) {
        Objects.requireNonNull(businessArtifactDefinitionId, "'businessArtifactDefinitionId' is required");

        return this.setBusinessArtifactDefinitionIds(List.of(businessArtifactDefinitionId));
    }

    public BusinessArtifactFindRequest addBusinessArtifactDefinitionId(UUID businessArtifactDefinitionId) {
        Objects.requireNonNull(businessArtifactDefinitionId, "'businessArtifactDefinitionId' is required");
        if (!this.businessArtifactDefinitionIds.contains(businessArtifactDefinitionId)) {
            this.businessArtifactDefinitionIds.add(businessArtifactDefinitionId);
        }

        return this;
    }

    public BusinessArtifactFindRequest removeBusinessArtifactDefinitionId(UUID businessArtifactDefinitionId) {
        Objects.requireNonNull(businessArtifactDefinitionId, "'businessArtifactDefinitionId' is required");
        this.businessArtifactDefinitionIds.remove(businessArtifactDefinitionId);

        return this;
    }

    public List<String> getBusinessArtifactDefinitionCodes() {
        return unmodifiableList(this.businessArtifactDefinitionCodes);
    }

    public BusinessArtifactFindRequest setBusinessArtifactDefinitionCodes(List<String> businessArtifactDefinitionCodes) {
        this.businessArtifactDefinitionCodes.clear();
        if (businessArtifactDefinitionCodes != null) {
            this.businessArtifactDefinitionCodes.addAll(businessArtifactDefinitionCodes);
        }

        return this;
    }

    public BusinessArtifactFindRequest setBusinessArtifactDefinitionCode(String businessArtifactDefinitionCode) {
        Objects.requireNonNull(businessArtifactDefinitionCode, "'businessArtifactDefinitionCode' is required");

        return this.setBusinessArtifactDefinitionCodes(List.of(businessArtifactDefinitionCode));
    }

    public BusinessArtifactFindRequest addBusinessArtifactDefinitionCode(String businessArtifactDefinitionCode) {
        Objects.requireNonNull(businessArtifactDefinitionCode, "'businessArtifactDefinitionCode' is required");
        if (!this.businessArtifactDefinitionCodes.contains(businessArtifactDefinitionCode)) {
            this.businessArtifactDefinitionCodes.add(businessArtifactDefinitionCode);
        }

        return this;
    }

    public BusinessArtifactFindRequest removeBusinessArtifactDefinitionCode(String businessArtifactDefinitionCode) {
        Objects.requireNonNull(businessArtifactDefinitionCode, "'businessArtifactDefinitionCode' is required");
        this.businessArtifactDefinitionCodes.remove(businessArtifactDefinitionCode);

        return this;
    }

    public List<String> getValues() {
        return unmodifiableList(this.values);
    }

    public BusinessArtifactFindRequest setValues(List<String> values) {
        this.values.clear();
        if (values != null) {
            this.values.addAll(values);
        }

        return this;
    }

    public BusinessArtifactFindRequest setValue(String value) {
        Objects.requireNonNull(value, "'value' is required");

        return this.setValues(List.of(value));
    }

    /**
     * Sets a single "code operation value1 value2..." filter expression, built from its parts and safely
     * encoded so that a value containing a space (or any character requiring percent-encoding) still
     * round-trips correctly. See {@link SearchCriteriaUtils#encodeFilterExpression} for details on the
     * encoding.
     *
     * @param code the field code to filter/sort by
     * @param operation the operation code, e.g. "eq", "le", "ge", "between", "contains", "in"
     * @param values one or more values for the operation
     */
    public BusinessArtifactFindRequest setValue(String code, String operation, String... values) {
        String encoded = SearchCriteriaUtils.encodeFilterExpression(code, operation, values);

        return this.setValue(encoded);
    }

    public BusinessArtifactFindRequest addValue(String value) {
        Objects.requireNonNull(value, "'value' is required");
        if (!this.values.contains(value)) {
            this.values.add(value);
        }

        return this;
    }

    /**
     * Adds a single "code operation value1 value2..." filter expression, built from its parts and safely
     * encoded so that a value containing a space (or any character requiring percent-encoding) still
     * round-trips correctly. See {@link SearchCriteriaUtils#encodeFilterExpression} for details on the
     * encoding.
     *
     * @param code the field code to filter/sort by
     * @param operation the operation code, e.g. "eq", "le", "ge", "between", "contains", "in"
     * @param values one or more values for the operation
     */
    public BusinessArtifactFindRequest addValue(String code, String operation, String... values) {
        String encoded = SearchCriteriaUtils.encodeFilterExpression(code, operation, values);

        return this.addValue(encoded);
    }

    public BusinessArtifactFindRequest removeValue(String value) {
        Objects.requireNonNull(value, "'value' is required");
        this.values.remove(value);

        return this;
    }

    public DeletedQueryParam getDeleted() {
        return this.deleted;
    }

    public BusinessArtifactFindRequest setDeleted(DeletedQueryParam deleted) {
        this.deleted = deleted;

        return this;
    }
}
