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
 * Defines values for BusinessArtifactDefinitionSortDirection.
 */
public final class BusinessArtifactDefinitionSortDirection extends ExpandableStringEnum<BusinessArtifactDefinitionSortDirection> {

    /**
     * Static value ASC for BusinessArtifactDefinitionSortDirection.
     */
    @Generated
    public static final BusinessArtifactDefinitionSortDirection ASC = fromString("ASC");

    /**
     * Static value DESC for BusinessArtifactDefinitionSortDirection.
     */
    @Generated
    public static final BusinessArtifactDefinitionSortDirection DESC = fromString("DESC");

    /**
     * Creates a new instance of BusinessArtifactDefinitionSortDirection value.
     *
     * @deprecated Use the {@link #fromString(String)} factory method.
     */
    @Generated
    @Deprecated
    public BusinessArtifactDefinitionSortDirection() {}

    /**
     * Creates or finds a BusinessArtifactDefinitionSortDirection from its string representation.
     *
     * @param name a name to look for.
     * @return the corresponding BusinessArtifactDefinitionSortDirection.
     */
    @Generated
    public static BusinessArtifactDefinitionSortDirection fromString(String name) {
        return fromString(name, BusinessArtifactDefinitionSortDirection.class);
    }

    /**
     * Gets known BusinessArtifactDefinitionSortDirection values.
     *
     * @return known BusinessArtifactDefinitionSortDirection values.
     */
    @Generated
    public static Collection<BusinessArtifactDefinitionSortDirection> values() {
        return values(BusinessArtifactDefinitionSortDirection.class);
    }
}
