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

import static org.assertj.core.api.Assertions.assertThat;

import java.time.Instant;
import java.util.Optional;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class KuFlowFileTest {

    @Test
    @DisplayName("GIVEN now function WHEN is called THEN seconds from 1070 are returned")
    public void givenSomeKuflowFileValuesWhenParseValueThenSpecificPartsAreReturned() {
        Optional<KuFlowFile> parsedOpt;
        KuFlowFile parsedFile;

        // Parse ok
        parsedOpt = KuFlowFile.from(
            "kuflow-file:uri=ku:dummy/xxx-ssss-yyyy;type=application/pdf;size=11111;name=dummy.pdf;original-name=myname.doc;"
        );
        parsedFile = parsedOpt.orElseThrow();

        // Empty test
        parsedOpt = KuFlowFile.from("");
        assertThat(parsedOpt).isEmpty();

        // Missing mandatory metadata test
        parsedOpt = KuFlowFile.from("kuflow-file:type=application/pdf;size=ABC;name=dummy.pdf;");
        assertThat(parsedOpt).isEmpty();

        // Mandatory metadata test
        parsedOpt = KuFlowFile.from("kuflow-file:uri=ku:dummy/xxx-ssss-yyyy;type=application/pdf;size=11111;name=dummy.pdf;");
        parsedFile = parsedOpt.orElseThrow();
        assertThat(parsedFile.getUri()).isEqualTo("ku:dummy/xxx-ssss-yyyy");
        assertThat(parsedFile.getType()).isEqualTo("application/pdf");
        assertThat(parsedFile.getSize()).isEqualTo(11111);
        assertThat(parsedFile.getName()).isEqualTo("dummy.pdf");

        // Optional metadata test
        parsedOpt = KuFlowFile.from(
            "kuflow-file:uri=ku:dummy/xxx-ssss-yyyy;type=application/pdf;size=11111;name=dummy.pdf;original-name=scanner.pdf;"
        );
        parsedFile = parsedOpt.orElseThrow();
        assertThat(parsedFile.getOriginalName().get()).isEqualTo("scanner.pdf");

        // Spaces encoding
        parsedOpt = KuFlowFile.from(
            "kuflow-file:uri=ku:dummy/xxx-ssss-yyyy;type=application/pdf;size=11111;name=dummy.pdf;original-name=with%20spaces.doc;"
        );
        parsedFile = parsedOpt.orElseThrow();
        assertThat(parsedFile.getOriginalName().get()).isEqualTo("with spaces.doc");

        // Malformed test: missing =
        parsedOpt = KuFlowFile.from("kuflow-file:uri=ku:dummy/xxx-ssss-yyyy;typeapplication/pdf;size=11111;name=dummy.pdf;");
        assertThat(parsedOpt).isEmpty();

        // Malformed test: missing last semicolon
        parsedOpt = KuFlowFile.from("kuflow-file:uri=ku:dummy/xxx-ssss-yyyy;typeapplication/pdf;size=11111;name=dummy.pdf");
        assertThat(parsedOpt).isEmpty();

        // Invalid size expression test
        parsedOpt = KuFlowFile.from("kuflow-file:uri=ku:dummy/xxx-ssss-yyyy;type=application/pdf;size=ABC;name=dummy.pdf;");
        assertThat(parsedOpt).isEmpty();

        // Unordered test
        parsedOpt = KuFlowFile.from("kuflow-file:name=dummy.pdf;type=application/pdf;size=11111;uri=ku:dummy/xxx-ssss-yyyy;");
        parsedFile = parsedOpt.orElseThrow();
        assertThat(parsedFile.getUri()).isEqualTo("ku:dummy/xxx-ssss-yyyy");
        assertThat(parsedFile.getType()).isEqualTo("application/pdf");
        assertThat(parsedFile.getSize()).isEqualTo(11111);
        assertThat(parsedFile.getName()).isEqualTo("dummy.pdf");

        // With unknows parts
        parsedOpt = KuFlowFile.from(
            "kuflow-file:uri=ku:dummy/xxx-ssss-yyyy;type=application/pdf;size=11111;name=dummy.pdf;unknown-key1=unknown-value1;unknown-key2=unknown-value2;"
        );
        parsedFile = parsedOpt.orElseThrow();
        assertThat(parsedFile.getUri()).isEqualTo("ku:dummy/xxx-ssss-yyyy");
        assertThat(parsedFile.getType()).isEqualTo("application/pdf");
        assertThat(parsedFile.getSize()).isEqualTo(11111);
        assertThat(parsedFile.getName()).isEqualTo("dummy.pdf");
        assertThat(parsedFile.getUnknownMetadataItem("unknown-key1")).isEqualTo("unknown-value1");
        assertThat(parsedFile.getUnknownMetadataItem("unknown-key2")).isEqualTo("unknown-value2");
    }

    @Test
    @DisplayName("GIVEN a reference without deleted-at WHEN parse value THEN deleted at is empty")
    public void givenAReferenceWithoutDeletedAtWhenParseValueThenDeletedAtIsEmpty() {
        KuFlowFile parsedFile = KuFlowFile.from(
            "kuflow-file:uri=ku:dummy/xxx-ssss-yyyy;type=application/pdf;size=11111;name=dummy.pdf;"
        ).orElseThrow();

        assertThat(parsedFile.getDeletedAt()).isEmpty();
    }

    @Test
    @DisplayName("GIVEN a reference with deleted-at WHEN parse value THEN deleted at is returned and it is not an unknown metadata")
    public void givenAReferenceWithDeletedAtWhenParseValueThenDeletedAtIsReturnedAndItIsNotAnUnknownMetadata() {
        KuFlowFile parsedFile = KuFlowFile.from(
            "kuflow-file:uri=ku:dummy/xxx-ssss-yyyy;type=application/pdf;size=11111;name=dummy.pdf;deleted-at=2026-12-01T10:00:00Z;"
        ).orElseThrow();

        assertThat(parsedFile.getUri()).isEqualTo("ku:dummy/xxx-ssss-yyyy");
        assertThat(parsedFile.getDeletedAt()).contains(Instant.parse("2026-12-01T10:00:00Z"));
        assertThat(parsedFile.getUnknownMetadata()).isEmpty();
    }

    @Test
    @DisplayName("GIVEN a reference with an URL encoded deleted-at WHEN parse value THEN deleted at is decoded")
    public void givenAReferenceWithAnUrlEncodedDeletedAtWhenParseValueThenDeletedAtIsDecoded() {
        KuFlowFile parsedFile = KuFlowFile.from(
            "kuflow-file:uri=ku:dummy/xxx-ssss-yyyy;type=application/pdf;size=11111;name=dummy.pdf;deleted-at=2026-12-01T10%3A00%3A00.123Z;"
        ).orElseThrow();

        assertThat(parsedFile.getDeletedAt()).contains(Instant.parse("2026-12-01T10:00:00.123Z"));
    }

    @Test
    @DisplayName("GIVEN a reference with deleted-at and unknown keys WHEN parse value THEN unknown keys are kept")
    public void givenAReferenceWithDeletedAtAndUnknownKeysWhenParseValueThenUnknownKeysAreKept() {
        KuFlowFile parsedFile = KuFlowFile.from(
            "kuflow-file:uri=ku:dummy/xxx-ssss-yyyy;type=application/pdf;size=11111;name=dummy.pdf;deleted-at=2026-12-01T10%3A00%3A00Z;unknown-key=unknown-value;"
        ).orElseThrow();

        assertThat(parsedFile.getDeletedAt()).contains(Instant.parse("2026-12-01T10:00:00Z"));
        assertThat(parsedFile.getUnknownMetadataItem("unknown-key")).isEqualTo("unknown-value");
    }

    @Test
    @DisplayName("GIVEN a reference with an invalid deleted-at WHEN parse value THEN the reference is parsed and deleted at is empty")
    public void givenAReferenceWithAnInvalidDeletedAtWhenParseValueThenTheReferenceIsParsedAndDeletedAtIsEmpty() {
        KuFlowFile parsedFile = KuFlowFile.from(
            "kuflow-file:uri=ku:dummy/xxx-ssss-yyyy;type=application/pdf;size=11111;name=dummy.pdf;deleted-at=yesterday;"
        ).orElseThrow();

        assertThat(parsedFile.getName()).isEqualTo("dummy.pdf");
        assertThat(parsedFile.getDeletedAt()).isEmpty();
    }

    @Test
    @DisplayName("GIVEN a reference with deleted-at WHEN parse its string value THEN the same reference is returned")
    public void givenAReferenceWithDeletedAtWhenParseItsStringValueThenTheSameReferenceIsReturned() {
        String source =
            "kuflow-file:uri=ku:dummy/xxx-ssss-yyyy;type=application/pdf;size=11111;name=with%20spaces.pdf;deleted-at=2026-12-01T10%3A00%3A00Z;";
        KuFlowFile parsedFile = KuFlowFile.from(source).orElseThrow();

        KuFlowFile reparsedFile = KuFlowFile.from(parsedFile.toString()).orElseThrow();

        assertThat(parsedFile.toString()).isEqualTo(source);
        assertThat(reparsedFile).isEqualTo(parsedFile);
        assertThat(reparsedFile.getName()).isEqualTo("with spaces.pdf");
        assertThat(reparsedFile.getDeletedAt()).isEqualTo(parsedFile.getDeletedAt());
    }
}
