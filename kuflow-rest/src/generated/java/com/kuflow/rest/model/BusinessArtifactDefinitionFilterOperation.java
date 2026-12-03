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

import com.azure.core.annotation.Generated;
import com.azure.core.util.ExpandableStringEnum;
import java.util.Collection;

/**
 * Defines values for BusinessArtifactDefinitionFilterOperation.
 */
public final class BusinessArtifactDefinitionFilterOperation extends ExpandableStringEnum<BusinessArtifactDefinitionFilterOperation> {

    /**
     * Static value EQUAL for BusinessArtifactDefinitionFilterOperation.
     */
    @Generated
    public static final BusinessArtifactDefinitionFilterOperation EQUAL = fromString("EQUAL");

    /**
     * Static value LESS_THAN_OR_EQUAL_TO for BusinessArtifactDefinitionFilterOperation.
     */
    @Generated
    public static final BusinessArtifactDefinitionFilterOperation LESS_THAN_OR_EQUAL_TO = fromString("LESS_THAN_OR_EQUAL_TO");

    /**
     * Static value GREATER_THAN_OR_EQUAL_TO for BusinessArtifactDefinitionFilterOperation.
     */
    @Generated
    public static final BusinessArtifactDefinitionFilterOperation GREATER_THAN_OR_EQUAL_TO = fromString("GREATER_THAN_OR_EQUAL_TO");

    /**
     * Static value BETWEEN for BusinessArtifactDefinitionFilterOperation.
     */
    @Generated
    public static final BusinessArtifactDefinitionFilterOperation BETWEEN = fromString("BETWEEN");

    /**
     * Static value CONTAINS for BusinessArtifactDefinitionFilterOperation.
     */
    @Generated
    public static final BusinessArtifactDefinitionFilterOperation CONTAINS = fromString("CONTAINS");

    /**
     * Static value IN for BusinessArtifactDefinitionFilterOperation.
     */
    @Generated
    public static final BusinessArtifactDefinitionFilterOperation IN = fromString("IN");

    /**
     * Creates a new instance of BusinessArtifactDefinitionFilterOperation value.
     *
     * @deprecated Use the {@link #fromString(String)} factory method.
     */
    @Generated
    @Deprecated
    public BusinessArtifactDefinitionFilterOperation() {}

    /**
     * Creates or finds a BusinessArtifactDefinitionFilterOperation from its string representation.
     *
     * @param name a name to look for.
     * @return the corresponding BusinessArtifactDefinitionFilterOperation.
     */
    @Generated
    public static BusinessArtifactDefinitionFilterOperation fromString(String name) {
        return fromString(name, BusinessArtifactDefinitionFilterOperation.class);
    }

    /**
     * Gets known BusinessArtifactDefinitionFilterOperation values.
     *
     * @return known BusinessArtifactDefinitionFilterOperation values.
     */
    @Generated
    public static Collection<BusinessArtifactDefinitionFilterOperation> values() {
        return values(BusinessArtifactDefinitionFilterOperation.class);
    }
}
