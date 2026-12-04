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

package com.kuflow.rest.operation;

import static com.github.tomakehurst.wiremock.client.WireMock.absent;
import static com.github.tomakehurst.wiremock.client.WireMock.equalTo;
import static com.github.tomakehurst.wiremock.client.WireMock.get;
import static com.github.tomakehurst.wiremock.client.WireMock.givenThat;
import static com.github.tomakehurst.wiremock.client.WireMock.havingExactly;
import static com.github.tomakehurst.wiremock.client.WireMock.matchingJsonPath;
import static com.github.tomakehurst.wiremock.client.WireMock.ok;
import static com.github.tomakehurst.wiremock.client.WireMock.put;
import static com.github.tomakehurst.wiremock.client.WireMock.urlPathEqualTo;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.tuple;

import com.kuflow.rest.model.Application;
import com.kuflow.rest.model.ApplicationFindOptions;
import com.kuflow.rest.model.ApplicationPage;
import com.kuflow.rest.model.ApplicationPageItem;
import com.kuflow.rest.model.ApplicationRbacEntry;
import com.kuflow.rest.model.ApplicationRbacPrincipalType;
import com.kuflow.rest.model.BusinessArtifactActionType;
import com.kuflow.rest.model.BusinessArtifactDefinition;
import com.kuflow.rest.model.BusinessArtifactDefinitionActionBatchExecutionMode;
import com.kuflow.rest.model.BusinessArtifactDefinitionActionDefinition;
import com.kuflow.rest.model.BusinessArtifactDefinitionActionExecutionType;
import com.kuflow.rest.model.BusinessArtifactDefinitionFilterOperation;
import com.kuflow.rest.model.BusinessArtifactDefinitionFormType;
import com.kuflow.rest.model.BusinessArtifactDefinitionJsonDefinition;
import com.kuflow.rest.model.BusinessArtifactDefinitionSortDirection;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class ApplicationOperationTest extends AbstractOperationTest {

    private static final UUID APPLICATION_ID = UUID.fromString("6c2d8e4f-1a3b-4c5d-8e9f-0a1b2c3d4e01");

    private static final UUID TENANT_ID = UUID.fromString("00a9f1d4-3698-45a4-951c-66a468846aad");

    @Test
    @DisplayName("GIVEN an authenticated user WHEN find applications THEN authentication header is added and the page is parsed")
    public void givenAnAuthenticatedUserWhenFindApplicationsThenAuthenticationHeaderIsAddedAndThePageIsParsed() {
        givenThat(
            get("/v2024-06-14/applications")
                .withHeader("Authorization", equalTo("Bearer Q0xJRU5UX0lEOkNMSUVOVF9TRUNSRVQ="))
                .willReturn(ok().withHeader("Content-Type", "application/json").withBodyFile("applications-api.list.ok.json"))
        );

        ApplicationPage page = this.kuFlowRestClient.getApplicationOperations().findApplications();

        assertThat(page.getMetadata().getTotalElements()).isEqualTo(2);
        assertThat(page.getContent())
            .extracting(ApplicationPageItem::getCode, ApplicationPageItem::getName, ApplicationPageItem::getTenantId)
            .containsExactly(tuple("billing", "Billing", TENANT_ID), tuple("purchasing", "Purchasing", TENANT_ID));
    }

    @Test
    @DisplayName("GIVEN an authenticated user WHEN find applications using query params multivalued THEN the query parameters are send")
    public void givenAnAuthenticatedUserWhenFindApplicationsUsingQueryParamsMultivaluedThenTheQueryParametersAreSend() {
        UUID tenantId1 = UUID.randomUUID();
        UUID tenantId2 = UUID.randomUUID();

        givenThat(
            get(urlPathEqualTo("/v2024-06-14/applications"))
                .withQueryParam("size", equalTo("30"))
                .withQueryParam("page", equalTo("2"))
                .withQueryParam("sort", havingExactly("name,asc", "code,desc"))
                .withQueryParam("tenantId", havingExactly(tenantId1.toString(), tenantId2.toString()))
                .withQueryParam("applicationCode", havingExactly("billing", "purchasing"))
                .willReturn(ok().withHeader("Content-Type", "application/json").withBodyFile("applications-api.list.ok.json"))
        );

        ApplicationFindOptions options = new ApplicationFindOptions()
            .setSize(30)
            .setPage(2)
            .addSort("name,asc")
            .addSort("code,desc")
            .addTenantId(tenantId1)
            .addTenantId(tenantId2)
            .addApplicationCode("billing")
            .addApplicationCode("purchasing");

        ApplicationPage page = this.kuFlowRestClient.getApplicationOperations().findApplications(options);

        assertThat(page.getContent()).hasSize(2);
    }

    @Test
    @DisplayName(
        "GIVEN an authenticated user WHEN retrieve an application THEN its definitions come in their order, with their forms as JSON and each action with its part"
    )
    public void givenAnAuthenticatedUserWhenRetrieveAnApplicationThenItsDefinitionsComeInTheirOrderWithTheirFormsAsJsonAndEachActionWithItsPart() {
        givenThat(
            get("/v2024-06-14/applications/" + APPLICATION_ID).willReturn(
                ok().withHeader("Content-Type", "application/json").withBodyFile("applications-api.retrieve.ok.json")
            )
        );

        Application application = this.kuFlowRestClient.getApplicationOperations().retrieveApplication(APPLICATION_ID);

        assertThat(application.getId()).isEqualTo(APPLICATION_ID);
        assertThat(application.getCode()).isEqualTo("billing");
        assertThat(application.getTenantId()).isEqualTo(TENANT_ID);
        assertThat(application.isEncrypted()).isFalse();
        assertThat(application.getRevision()).hasSize(64);
        assertThat(application.getRbacEntries())
            .extracting(ApplicationRbacEntry::getRole, ApplicationRbacEntry::getPrincipalType, ApplicationRbacEntry::getGroupCode)
            .containsExactly(
                tuple("APPLICATION_ADMINISTRATOR", ApplicationRbacPrincipalType.GROUP, "OWNERS"),
                tuple("APPLICATION_ACCESS", ApplicationRbacPrincipalType.TENANT_USER, null)
            );
        assertThat(application.getRbacEntries().get(1).getTenantUserEmail()).isEqualTo("accounting@example.com");
        assertThat(application.getBusinessArtifactDefinitions())
            .extracting(BusinessArtifactDefinition::getCode)
            .containsExactly("invoice", "credit_note");

        BusinessArtifactDefinition invoice = application.getBusinessArtifactDefinitions().get(0);
        assertThat(invoice.getValueDefinition().getType()).isEqualTo(BusinessArtifactDefinitionFormType.FORMIO);
        assertThat((List<?>) invoice.getValueDefinition().getSchema().get("components"))
            .singleElement()
            .isInstanceOf(Map.class);
        assertThat(invoice.getValueDefinition().getSampleData()).containsEntry("amount", 120);
        assertThat(invoice.getValueDefinition().getTemplate()).isEqualTo("{{amount}}");
        assertThat(invoice.getDefaultFilter())
            .singleElement()
            .satisfies(it -> {
                assertThat(it.getCode()).isEqualTo("amount");
                assertThat(it.getOperation()).isEqualTo(BusinessArtifactDefinitionFilterOperation.GREATER_THAN_OR_EQUAL_TO);
                assertThat(it.getValues()).containsExactly("100");
            });
        assertThat(invoice.getDefaultSort().getCode()).isEqualTo("createdDate");
        assertThat(invoice.getDefaultSort().getDirection()).isEqualTo(BusinessArtifactDefinitionSortDirection.DESC);
        assertThat(invoice.getRbacEntries())
            .singleElement()
            .satisfies(it -> {
                assertThat(it.getPrincipalType()).isEqualTo(ApplicationRbacPrincipalType.EXPRESSION);
                assertThat(it.getExpression()).isEqualTo(".value.owner");
            });

        assertThat(invoice.getActionDefinitions())
            .extracting(BusinessArtifactDefinitionActionDefinition::getType)
            .containsExactly(
                BusinessArtifactActionType.DOWNLOADABLE,
                BusinessArtifactActionType.START_PROCESS,
                BusinessArtifactActionType.CREATE_BUSINESS_ARTIFACT
            );
        BusinessArtifactDefinitionActionDefinition download = invoice.getActionDefinitions().get(0);
        assertThat(download.getExecutionType()).isEqualTo(BusinessArtifactDefinitionActionExecutionType.INDIVIDUAL);
        assertThat(download.getRoles()).containsExactly("BUSINESS_ARTIFACT_READER");
        assertThat(download.getDownloadable().getTaskQueue()).isEqualTo("billing-queue");
        assertThat(download.getDownloadable().getWorkflowType()).isEqualTo("InvoicePdfWorkflow");
        assertThat(download.getStartProcess()).isNull();
        BusinessArtifactDefinitionActionDefinition approve = invoice.getActionDefinitions().get(1);
        assertThat(approve.isRequireConfirmation()).isTrue();
        assertThat(approve.getBatchExecutionMode()).isEqualTo(BusinessArtifactDefinitionActionBatchExecutionMode.BULK);
        assertThat(approve.getStartProcess().getProcessDefinitionId()).isEqualTo(UUID.fromString("5a0f6a3e-5a1b-4c4e-9a59-1e0b7c3a1d01"));
        assertThat(approve.getStartProcess().getProcessDefinitionCode()).isEqualTo("EXPENSES");
        // The definition that an action creates comes by its code
        assertThat(invoice.getActionDefinitions().get(2).getCreateBusinessArtifact().getBusinessArtifactDefinitionCode()).isEqualTo(
            "credit_note"
        );

        BusinessArtifactDefinition creditNote = application.getBusinessArtifactDefinitions().get(1);
        assertThat(creditNote.getValueDefinition().getType()).isEqualTo(BusinessArtifactDefinitionFormType.JSON_FORMS);
        assertThat(creditNote.getValueDefinition().getUiSchema()).containsEntry("type", "VerticalLayout");
        assertThat(creditNote.getDefaultSort()).isNull();
        assertThat(creditNote.getActionDefinitions()).isEmpty();
    }

    @Test
    @DisplayName(
        "GIVEN an application that was read WHEN update it with dryRun and a new definition THEN the whole application and dryRun are sent and it comes as it would be"
    )
    public void givenAnApplicationThatWasReadWhenUpdateItWithDryRunAndANewDefinitionThenTheWholeApplicationAndDryRunAreSentAndItComesAsItWouldBe() {
        Application application = this.retrieveApplication();
        UUID receiptId = UUID.fromString("7d3e9f50-2b4c-4d6e-9f0a-1b2c3d4e5f03");
        application.getBusinessArtifactDefinitions().get(0).setName("Invoices");
        List<BusinessArtifactDefinition> definitions = new ArrayList<>(application.getBusinessArtifactDefinitions());
        definitions.add(
            new BusinessArtifactDefinition()
                .setId(receiptId)
                .setCode("receipt")
                .setName("Receipt")
                .setDescription("A receipt of a payment")
                .setValueDefinition(
                    new BusinessArtifactDefinitionJsonDefinition()
                        .setType(BusinessArtifactDefinitionFormType.FORMIO)
                        .setSchema(Map.of("components", List.of(Map.of("key", "paidAt", "type", "datetime", "label", "Paid at"))))
                )
                .setActionDefinitions(List.of())
                .setDefaultFilter(List.of())
                .setRbacEntries(List.of())
        );
        application.setBusinessArtifactDefinitions(definitions);
        givenThat(
            put(urlPathEqualTo("/v2024-06-14/applications/" + APPLICATION_ID))
                .withQueryParam("dryRun", equalTo("true"))
                .withRequestBody(matchingJsonPath("$.revision", equalTo(application.getRevision())))
                .withRequestBody(matchingJsonPath("$.businessArtifactDefinitions[0].name", equalTo("Invoices")))
                .withRequestBody(
                    matchingJsonPath("$.businessArtifactDefinitions[0].valueDefinition.schema.components[0].key", equalTo("amount"))
                )
                .withRequestBody(
                    matchingJsonPath(
                        "$.businessArtifactDefinitions[0].actionDefinitions[2].createBusinessArtifact.businessArtifactDefinitionCode",
                        equalTo("credit_note")
                    )
                )
                .withRequestBody(matchingJsonPath("$.businessArtifactDefinitions[2].id", equalTo(receiptId.toString())))
                .withRequestBody(matchingJsonPath("$.businessArtifactDefinitions[2].rbacEntries.length()", equalTo("0")))
                .willReturn(ok().withHeader("Content-Type", "application/json").withBodyFile("applications-api.update.ok.json"))
        );

        Application result = this.kuFlowRestClient.getApplicationOperations().updateApplication(APPLICATION_ID, application, true);

        assertThat(result.getRevision()).hasSize(64).isNotEqualTo(application.getRevision());
        assertThat(result.getBusinessArtifactDefinitions())
            .extracting(BusinessArtifactDefinition::getId, BusinessArtifactDefinition::getName)
            .endsWith(tuple(receiptId, "Receipt"))
            .first()
            .isEqualTo(tuple(application.getBusinessArtifactDefinitions().get(0).getId(), "Invoices"));
    }

    @Test
    @DisplayName("GIVEN an application that was read WHEN update it THEN no dryRun is sent and it comes with its new revision")
    public void givenAnApplicationThatWasReadWhenUpdateItThenNoDryRunIsSentAndItComesWithItsNewRevision() {
        Application application = this.retrieveApplication();
        givenThat(
            put(urlPathEqualTo("/v2024-06-14/applications/" + APPLICATION_ID))
                .withQueryParam("dryRun", absent())
                .withRequestBody(matchingJsonPath("$.revision", equalTo(application.getRevision())))
                .willReturn(ok().withHeader("Content-Type", "application/json").withBodyFile("applications-api.update.ok.json"))
        );

        Application result = this.kuFlowRestClient.getApplicationOperations().updateApplication(APPLICATION_ID, application);

        assertThat(result.getRevision()).hasSize(64).isNotEqualTo(application.getRevision());
    }

    private Application retrieveApplication() {
        givenThat(
            get("/v2024-06-14/applications/" + APPLICATION_ID).willReturn(
                ok().withHeader("Content-Type", "application/json").withBodyFile("applications-api.retrieve.ok.json")
            )
        );

        return this.kuFlowRestClient.getApplicationOperations().retrieveApplication(APPLICATION_ID);
    }
}
