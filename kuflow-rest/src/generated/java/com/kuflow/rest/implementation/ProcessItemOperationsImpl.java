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

package com.kuflow.rest.implementation;

import com.azure.core.annotation.BodyParam;
import com.azure.core.annotation.ExpectedResponses;
import com.azure.core.annotation.Get;
import com.azure.core.annotation.HeaderParam;
import com.azure.core.annotation.Host;
import com.azure.core.annotation.HostParam;
import com.azure.core.annotation.Patch;
import com.azure.core.annotation.PathParam;
import com.azure.core.annotation.Post;
import com.azure.core.annotation.Put;
import com.azure.core.annotation.QueryParam;
import com.azure.core.annotation.ReturnType;
import com.azure.core.annotation.ServiceInterface;
import com.azure.core.annotation.ServiceMethod;
import com.azure.core.annotation.UnexpectedResponseExceptionType;
import com.azure.core.http.rest.Response;
import com.azure.core.http.rest.RestProxy;
import com.azure.core.util.BinaryData;
import com.azure.core.util.Context;
import com.azure.core.util.FluxUtil;
import com.kuflow.rest.model.DefaultErrorException;
import com.kuflow.rest.model.DeletedQueryParam;
import com.kuflow.rest.model.JsonPatchOperation;
import com.kuflow.rest.model.ProcessItem;
import com.kuflow.rest.model.ProcessItemAiAssistance;
import com.kuflow.rest.model.ProcessItemAiAssistanceGenerateParams;
import com.kuflow.rest.model.ProcessItemCreateParams;
import com.kuflow.rest.model.ProcessItemPage;
import com.kuflow.rest.model.ProcessItemTaskAppendLogParams;
import com.kuflow.rest.model.ProcessItemTaskAssignParams;
import com.kuflow.rest.model.ProcessItemTaskContextDataUpdateParams;
import com.kuflow.rest.model.ProcessItemTaskDataUpdateParams;
import com.kuflow.rest.model.ProcessItemTaskState;
import com.kuflow.rest.model.ProcessItemType;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import java.util.stream.Collectors;
import reactor.core.publisher.Mono;

/**
 * An instance of this class provides access to all the operations defined in ProcessItemOperations.
 */
public final class ProcessItemOperationsImpl {

    /**
     * The proxy service used to perform REST calls.
     */
    private final ProcessItemOperationsService service;

    /**
     * The service client containing this operation class.
     */
    private final KuFlowClientImpl client;

    /**
     * Initializes an instance of ProcessItemOperationsImpl.
     *
     * @param client the instance of the service client containing this operation class.
     */
    ProcessItemOperationsImpl(KuFlowClientImpl client) {
        this.service = RestProxy.create(ProcessItemOperationsService.class, client.getHttpPipeline(), client.getSerializerAdapter());
        this.client = client;
    }

    /**
     * The interface defining all the services for KuFlowClientProcessItemOperations to be used by the proxy service to
     * perform REST calls.
     */
    @Host("{$host}")
    @ServiceInterface(name = "KuFlowClientProcessItemOperations")
    public interface ProcessItemOperationsService {
        @Get("/process-items")
        @ExpectedResponses({ 200 })
        @UnexpectedResponseExceptionType(DefaultErrorException.class)
        Mono<Response<ProcessItemPage>> findProcessItems(
            @HostParam("$host") String host,
            @QueryParam("size") Integer size,
            @QueryParam("page") Integer page,
            @QueryParam(value = "sort", multipleQueryParams = true) List<String> sort,
            @QueryParam(value = "processId", multipleQueryParams = true) List<String> processId,
            @QueryParam(value = "type", multipleQueryParams = true) List<String> type,
            @QueryParam(value = "taskState", multipleQueryParams = true) List<String> taskState,
            @QueryParam(value = "processItemDefinitionCode", multipleQueryParams = true) List<String> processItemDefinitionCode,
            @QueryParam(value = "processDefinitionId", multipleQueryParams = true) List<String> processDefinitionId,
            @QueryParam(value = "processDefinitionCode", multipleQueryParams = true) List<String> processDefinitionCode,
            @QueryParam(value = "tenantId", multipleQueryParams = true) List<String> tenantId,
            @QueryParam("deleted") DeletedQueryParam deleted,
            @HeaderParam("Accept") String accept,
            Context context
        );

        @Get("/process-items")
        @ExpectedResponses({ 200 })
        @UnexpectedResponseExceptionType(DefaultErrorException.class)
        Response<ProcessItemPage> findProcessItemsSync(
            @HostParam("$host") String host,
            @QueryParam("size") Integer size,
            @QueryParam("page") Integer page,
            @QueryParam(value = "sort", multipleQueryParams = true) List<String> sort,
            @QueryParam(value = "processId", multipleQueryParams = true) List<String> processId,
            @QueryParam(value = "type", multipleQueryParams = true) List<String> type,
            @QueryParam(value = "taskState", multipleQueryParams = true) List<String> taskState,
            @QueryParam(value = "processItemDefinitionCode", multipleQueryParams = true) List<String> processItemDefinitionCode,
            @QueryParam(value = "processDefinitionId", multipleQueryParams = true) List<String> processDefinitionId,
            @QueryParam(value = "processDefinitionCode", multipleQueryParams = true) List<String> processDefinitionCode,
            @QueryParam(value = "tenantId", multipleQueryParams = true) List<String> tenantId,
            @QueryParam("deleted") DeletedQueryParam deleted,
            @HeaderParam("Accept") String accept,
            Context context
        );

        @Post("/process-items")
        @ExpectedResponses({ 200, 201 })
        @UnexpectedResponseExceptionType(DefaultErrorException.class)
        Mono<Response<ProcessItem>> createProcessItem(
            @HostParam("$host") String host,
            @BodyParam("application/json") ProcessItemCreateParams processItemCreateParams,
            @HeaderParam("Accept") String accept,
            Context context
        );

        @Post("/process-items")
        @ExpectedResponses({ 200, 201 })
        @UnexpectedResponseExceptionType(DefaultErrorException.class)
        Response<ProcessItem> createProcessItemSync(
            @HostParam("$host") String host,
            @BodyParam("application/json") ProcessItemCreateParams processItemCreateParams,
            @HeaderParam("Accept") String accept,
            Context context
        );

        @Get("/process-items/{id}")
        @ExpectedResponses({ 200 })
        @UnexpectedResponseExceptionType(DefaultErrorException.class)
        Mono<Response<ProcessItem>> retrieveProcessItem(
            @HostParam("$host") String host,
            @PathParam("id") UUID id,
            @HeaderParam("Accept") String accept,
            Context context
        );

        @Get("/process-items/{id}")
        @ExpectedResponses({ 200 })
        @UnexpectedResponseExceptionType(DefaultErrorException.class)
        Response<ProcessItem> retrieveProcessItemSync(
            @HostParam("$host") String host,
            @PathParam("id") UUID id,
            @HeaderParam("Accept") String accept,
            Context context
        );

        @Get("/process-items/{id}/~actions/ai-assistance")
        @ExpectedResponses({ 200 })
        @UnexpectedResponseExceptionType(DefaultErrorException.class)
        Mono<Response<ProcessItemAiAssistance>> retrieveProcessItemAiAssistance(
            @HostParam("$host") String host,
            @PathParam("id") UUID id,
            @HeaderParam("Accept") String accept,
            Context context
        );

        @Get("/process-items/{id}/~actions/ai-assistance")
        @ExpectedResponses({ 200 })
        @UnexpectedResponseExceptionType(DefaultErrorException.class)
        Response<ProcessItemAiAssistance> retrieveProcessItemAiAssistanceSync(
            @HostParam("$host") String host,
            @PathParam("id") UUID id,
            @HeaderParam("Accept") String accept,
            Context context
        );

        @Post("/process-items/{id}/~actions/ai-assistance")
        @ExpectedResponses({ 200, 202 })
        @UnexpectedResponseExceptionType(DefaultErrorException.class)
        Mono<Response<ProcessItemAiAssistance>> generateProcessItemAiAssistance(
            @HostParam("$host") String host,
            @PathParam("id") UUID id,
            @BodyParam("application/json") ProcessItemAiAssistanceGenerateParams processItemAiAssistanceGenerateParams,
            @HeaderParam("Accept") String accept,
            Context context
        );

        @Post("/process-items/{id}/~actions/ai-assistance")
        @ExpectedResponses({ 200, 202 })
        @UnexpectedResponseExceptionType(DefaultErrorException.class)
        Response<ProcessItemAiAssistance> generateProcessItemAiAssistanceSync(
            @HostParam("$host") String host,
            @PathParam("id") UUID id,
            @BodyParam("application/json") ProcessItemAiAssistanceGenerateParams processItemAiAssistanceGenerateParams,
            @HeaderParam("Accept") String accept,
            Context context
        );

        @Post("/process-items/{id}/task/~actions/claim")
        @ExpectedResponses({ 200 })
        @UnexpectedResponseExceptionType(DefaultErrorException.class)
        Mono<Response<ProcessItem>> claimProcessItemTask(
            @HostParam("$host") String host,
            @PathParam("id") UUID id,
            @HeaderParam("Accept") String accept,
            Context context
        );

        @Post("/process-items/{id}/task/~actions/claim")
        @ExpectedResponses({ 200 })
        @UnexpectedResponseExceptionType(DefaultErrorException.class)
        Response<ProcessItem> claimProcessItemTaskSync(
            @HostParam("$host") String host,
            @PathParam("id") UUID id,
            @HeaderParam("Accept") String accept,
            Context context
        );

        @Post("/process-items/{id}/task/~actions/assign")
        @ExpectedResponses({ 200 })
        @UnexpectedResponseExceptionType(DefaultErrorException.class)
        Mono<Response<ProcessItem>> assignProcessItemTask(
            @HostParam("$host") String host,
            @PathParam("id") UUID id,
            @BodyParam("application/json") ProcessItemTaskAssignParams processItemTaskAssignParams,
            @HeaderParam("Accept") String accept,
            Context context
        );

        @Post("/process-items/{id}/task/~actions/assign")
        @ExpectedResponses({ 200 })
        @UnexpectedResponseExceptionType(DefaultErrorException.class)
        Response<ProcessItem> assignProcessItemTaskSync(
            @HostParam("$host") String host,
            @PathParam("id") UUID id,
            @BodyParam("application/json") ProcessItemTaskAssignParams processItemTaskAssignParams,
            @HeaderParam("Accept") String accept,
            Context context
        );

        @Post("/process-items/{id}/task/~actions/complete")
        @ExpectedResponses({ 200 })
        @UnexpectedResponseExceptionType(DefaultErrorException.class)
        Mono<Response<ProcessItem>> completeProcessItemTask(
            @HostParam("$host") String host,
            @PathParam("id") UUID id,
            @HeaderParam("Accept") String accept,
            Context context
        );

        @Post("/process-items/{id}/task/~actions/complete")
        @ExpectedResponses({ 200 })
        @UnexpectedResponseExceptionType(DefaultErrorException.class)
        Response<ProcessItem> completeProcessItemTaskSync(
            @HostParam("$host") String host,
            @PathParam("id") UUID id,
            @HeaderParam("Accept") String accept,
            Context context
        );

        @Post("/process-items/{id}/task/~actions/append-log")
        @ExpectedResponses({ 200 })
        @UnexpectedResponseExceptionType(DefaultErrorException.class)
        Mono<Response<ProcessItem>> appendProcessItemTaskLog(
            @HostParam("$host") String host,
            @PathParam("id") UUID id,
            @BodyParam("application/json") ProcessItemTaskAppendLogParams processItemTaskAppendLogParams,
            @HeaderParam("Accept") String accept,
            Context context
        );

        @Post("/process-items/{id}/task/~actions/append-log")
        @ExpectedResponses({ 200 })
        @UnexpectedResponseExceptionType(DefaultErrorException.class)
        Response<ProcessItem> appendProcessItemTaskLogSync(
            @HostParam("$host") String host,
            @PathParam("id") UUID id,
            @BodyParam("application/json") ProcessItemTaskAppendLogParams processItemTaskAppendLogParams,
            @HeaderParam("Accept") String accept,
            Context context
        );

        @Put("/process-items/{id}/task/data")
        @ExpectedResponses({ 200 })
        @UnexpectedResponseExceptionType(DefaultErrorException.class)
        Mono<Response<ProcessItem>> updateProcessItemTaskData(
            @HostParam("$host") String host,
            @PathParam("id") UUID id,
            @BodyParam("application/json") ProcessItemTaskDataUpdateParams processItemTaskDataUpdateParams,
            @HeaderParam("Accept") String accept,
            Context context
        );

        @Put("/process-items/{id}/task/data")
        @ExpectedResponses({ 200 })
        @UnexpectedResponseExceptionType(DefaultErrorException.class)
        Response<ProcessItem> updateProcessItemTaskDataSync(
            @HostParam("$host") String host,
            @PathParam("id") UUID id,
            @BodyParam("application/json") ProcessItemTaskDataUpdateParams processItemTaskDataUpdateParams,
            @HeaderParam("Accept") String accept,
            Context context
        );

        @Patch("/process-items/{id}/task/data")
        @ExpectedResponses({ 200 })
        @UnexpectedResponseExceptionType(DefaultErrorException.class)
        Mono<Response<ProcessItem>> patchProcessItemTaskData(
            @HostParam("$host") String host,
            @PathParam("id") UUID id,
            @BodyParam("application/json-patch+json") List<JsonPatchOperation> jsonPatch,
            @HeaderParam("Accept") String accept,
            Context context
        );

        @Patch("/process-items/{id}/task/data")
        @ExpectedResponses({ 200 })
        @UnexpectedResponseExceptionType(DefaultErrorException.class)
        Response<ProcessItem> patchProcessItemTaskDataSync(
            @HostParam("$host") String host,
            @PathParam("id") UUID id,
            @BodyParam("application/json-patch+json") List<JsonPatchOperation> jsonPatch,
            @HeaderParam("Accept") String accept,
            Context context
        );

        @Put("/process-items/{id}/task/context-data")
        @ExpectedResponses({ 200 })
        @UnexpectedResponseExceptionType(DefaultErrorException.class)
        Mono<Response<ProcessItem>> updateProcessItemTaskContextData(
            @HostParam("$host") String host,
            @PathParam("id") UUID id,
            @BodyParam("application/json") ProcessItemTaskContextDataUpdateParams processItemTaskContextDataUpdateParams,
            @HeaderParam("Accept") String accept,
            Context context
        );

        @Put("/process-items/{id}/task/context-data")
        @ExpectedResponses({ 200 })
        @UnexpectedResponseExceptionType(DefaultErrorException.class)
        Response<ProcessItem> updateProcessItemTaskContextDataSync(
            @HostParam("$host") String host,
            @PathParam("id") UUID id,
            @BodyParam("application/json") ProcessItemTaskContextDataUpdateParams processItemTaskContextDataUpdateParams,
            @HeaderParam("Accept") String accept,
            Context context
        );

        @Get("/process-items/{id}/task/data/~actions/download-webforms-as-document")
        @ExpectedResponses({ 200 })
        @UnexpectedResponseExceptionType(DefaultErrorException.class)
        Mono<Response<BinaryData>> downloadProcessItemTaskDataWebformsAsDocument(
            @HostParam("$host") String host,
            @PathParam("id") UUID id,
            @QueryParam("propertyPath") String propertyPath,
            @HeaderParam("Accept") String accept,
            Context context
        );

        @Get("/process-items/{id}/task/data/~actions/download-webforms-as-document")
        @ExpectedResponses({ 200 })
        @UnexpectedResponseExceptionType(DefaultErrorException.class)
        Response<BinaryData> downloadProcessItemTaskDataWebformsAsDocumentSync(
            @HostParam("$host") String host,
            @PathParam("id") UUID id,
            @QueryParam("propertyPath") String propertyPath,
            @HeaderParam("Accept") String accept,
            Context context
        );
    }

    /**
     * Find all accessible Process Items
     *
     * List all Process Items that have been created and the credentials has access.
     *
     * Available sort query values: createdAt, lastModifiedAt.
     *
     * @param size The number of records returned within a single API call.
     * @param page The page number of the current page in the returned records, 0 is the first page.
     * @param sort Sorting criteria in the format: property{,asc|desc}. Example: createdAt,desc
     *
     * Default sort order is ascending. Multiple sort criteria are supported.
     *
     * Please refer to the method description for supported properties.
     * @param processId Filter by an array of process ids.
     * @param type Filter by an array of type.
     * @param taskState Filter by an array of task states.
     * @param processItemDefinitionCode Filter by an array of task definition codes.
     * @param processDefinitionId Filter by process definition ids.
     * @param processDefinitionCode Filter by process definition codes.
     * @param tenantId Filter by tenantId.
     * @param deleted Deleted Process Items filtering mode; when omitted, `EXCLUDE` applies. The Process Items of a
     * deleted
     * Process are deleted with it. With `INCLUDE` or `ONLY`, deleted Process Items are returned with their
     * `deletedAt` and `deletedBy` fields set. They are only returned when the request identifies exactly one
     * Process Definition — by exactly one `processDefinitionId`, or by exactly one `processDefinitionCode`
     * together with exactly one `tenantId` (codes are unique per tenant) — and the credentials can delete any
     * Process of that definition; otherwise they are silently left out.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the response body along with {@link Response} on successful completion of {@link Mono}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Mono<Response<ProcessItemPage>> findProcessItemsWithResponseAsync(
        Integer size,
        Integer page,
        List<String> sort,
        List<UUID> processId,
        List<ProcessItemType> type,
        List<ProcessItemTaskState> taskState,
        List<String> processItemDefinitionCode,
        List<UUID> processDefinitionId,
        List<String> processDefinitionCode,
        List<UUID> tenantId,
        DeletedQueryParam deleted
    ) {
        return FluxUtil.withContext(context ->
            findProcessItemsWithResponseAsync(
                size,
                page,
                sort,
                processId,
                type,
                taskState,
                processItemDefinitionCode,
                processDefinitionId,
                processDefinitionCode,
                tenantId,
                deleted,
                context
            )
        );
    }

    /**
     * Find all accessible Process Items
     *
     * List all Process Items that have been created and the credentials has access.
     *
     * Available sort query values: createdAt, lastModifiedAt.
     *
     * @param size The number of records returned within a single API call.
     * @param page The page number of the current page in the returned records, 0 is the first page.
     * @param sort Sorting criteria in the format: property{,asc|desc}. Example: createdAt,desc
     *
     * Default sort order is ascending. Multiple sort criteria are supported.
     *
     * Please refer to the method description for supported properties.
     * @param processId Filter by an array of process ids.
     * @param type Filter by an array of type.
     * @param taskState Filter by an array of task states.
     * @param processItemDefinitionCode Filter by an array of task definition codes.
     * @param processDefinitionId Filter by process definition ids.
     * @param processDefinitionCode Filter by process definition codes.
     * @param tenantId Filter by tenantId.
     * @param deleted Deleted Process Items filtering mode; when omitted, `EXCLUDE` applies. The Process Items of a
     * deleted
     * Process are deleted with it. With `INCLUDE` or `ONLY`, deleted Process Items are returned with their
     * `deletedAt` and `deletedBy` fields set. They are only returned when the request identifies exactly one
     * Process Definition — by exactly one `processDefinitionId`, or by exactly one `processDefinitionCode`
     * together with exactly one `tenantId` (codes are unique per tenant) — and the credentials can delete any
     * Process of that definition; otherwise they are silently left out.
     * @param context The context to associate with this operation.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the response body along with {@link Response} on successful completion of {@link Mono}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Mono<Response<ProcessItemPage>> findProcessItemsWithResponseAsync(
        Integer size,
        Integer page,
        List<String> sort,
        List<UUID> processId,
        List<ProcessItemType> type,
        List<ProcessItemTaskState> taskState,
        List<String> processItemDefinitionCode,
        List<UUID> processDefinitionId,
        List<String> processDefinitionCode,
        List<UUID> tenantId,
        DeletedQueryParam deleted,
        Context context
    ) {
        final String accept = "application/json";
        List<String> sortConverted =
            sort == null
                ? new ArrayList<>()
                : sort
                      .stream()
                      .map(item -> Objects.toString(item, ""))
                      .collect(Collectors.toList());
        List<String> processIdConverted =
            processId == null
                ? new ArrayList<>()
                : processId
                      .stream()
                      .map(item -> Objects.toString(item, ""))
                      .collect(Collectors.toList());
        List<String> typeConverted =
            type == null
                ? new ArrayList<>()
                : type
                      .stream()
                      .map(item -> Objects.toString(item, ""))
                      .collect(Collectors.toList());
        List<String> taskStateConverted =
            taskState == null
                ? new ArrayList<>()
                : taskState
                      .stream()
                      .map(item -> Objects.toString(item, ""))
                      .collect(Collectors.toList());
        List<String> processItemDefinitionCodeConverted =
            processItemDefinitionCode == null
                ? new ArrayList<>()
                : processItemDefinitionCode
                      .stream()
                      .map(item -> Objects.toString(item, ""))
                      .collect(Collectors.toList());
        List<String> processDefinitionIdConverted =
            processDefinitionId == null
                ? new ArrayList<>()
                : processDefinitionId
                      .stream()
                      .map(item -> Objects.toString(item, ""))
                      .collect(Collectors.toList());
        List<String> processDefinitionCodeConverted =
            processDefinitionCode == null
                ? new ArrayList<>()
                : processDefinitionCode
                      .stream()
                      .map(item -> Objects.toString(item, ""))
                      .collect(Collectors.toList());
        List<String> tenantIdConverted =
            tenantId == null
                ? new ArrayList<>()
                : tenantId
                      .stream()
                      .map(item -> Objects.toString(item, ""))
                      .collect(Collectors.toList());
        return service.findProcessItems(
            this.client.getHost(),
            size,
            page,
            sortConverted,
            processIdConverted,
            typeConverted,
            taskStateConverted,
            processItemDefinitionCodeConverted,
            processDefinitionIdConverted,
            processDefinitionCodeConverted,
            tenantIdConverted,
            deleted,
            accept,
            context
        );
    }

    /**
     * Find all accessible Process Items
     *
     * List all Process Items that have been created and the credentials has access.
     *
     * Available sort query values: createdAt, lastModifiedAt.
     *
     * @param size The number of records returned within a single API call.
     * @param page The page number of the current page in the returned records, 0 is the first page.
     * @param sort Sorting criteria in the format: property{,asc|desc}. Example: createdAt,desc
     *
     * Default sort order is ascending. Multiple sort criteria are supported.
     *
     * Please refer to the method description for supported properties.
     * @param processId Filter by an array of process ids.
     * @param type Filter by an array of type.
     * @param taskState Filter by an array of task states.
     * @param processItemDefinitionCode Filter by an array of task definition codes.
     * @param processDefinitionId Filter by process definition ids.
     * @param processDefinitionCode Filter by process definition codes.
     * @param tenantId Filter by tenantId.
     * @param deleted Deleted Process Items filtering mode; when omitted, `EXCLUDE` applies. The Process Items of a
     * deleted
     * Process are deleted with it. With `INCLUDE` or `ONLY`, deleted Process Items are returned with their
     * `deletedAt` and `deletedBy` fields set. They are only returned when the request identifies exactly one
     * Process Definition — by exactly one `processDefinitionId`, or by exactly one `processDefinitionCode`
     * together with exactly one `tenantId` (codes are unique per tenant) — and the credentials can delete any
     * Process of that definition; otherwise they are silently left out.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the response body on successful completion of {@link Mono}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Mono<ProcessItemPage> findProcessItemsAsync(
        Integer size,
        Integer page,
        List<String> sort,
        List<UUID> processId,
        List<ProcessItemType> type,
        List<ProcessItemTaskState> taskState,
        List<String> processItemDefinitionCode,
        List<UUID> processDefinitionId,
        List<String> processDefinitionCode,
        List<UUID> tenantId,
        DeletedQueryParam deleted
    ) {
        return findProcessItemsWithResponseAsync(
            size,
            page,
            sort,
            processId,
            type,
            taskState,
            processItemDefinitionCode,
            processDefinitionId,
            processDefinitionCode,
            tenantId,
            deleted
        ).flatMap(res -> Mono.justOrEmpty(res.getValue()));
    }

    /**
     * Find all accessible Process Items
     *
     * List all Process Items that have been created and the credentials has access.
     *
     * Available sort query values: createdAt, lastModifiedAt.
     *
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the response body on successful completion of {@link Mono}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Mono<ProcessItemPage> findProcessItemsAsync() {
        final Integer size = null;
        final Integer page = null;
        final List<String> sort = null;
        final List<UUID> processId = null;
        final List<ProcessItemType> type = null;
        final List<ProcessItemTaskState> taskState = null;
        final List<String> processItemDefinitionCode = null;
        final List<UUID> processDefinitionId = null;
        final List<String> processDefinitionCode = null;
        final List<UUID> tenantId = null;
        final DeletedQueryParam deleted = null;
        return findProcessItemsWithResponseAsync(
            size,
            page,
            sort,
            processId,
            type,
            taskState,
            processItemDefinitionCode,
            processDefinitionId,
            processDefinitionCode,
            tenantId,
            deleted
        ).flatMap(res -> Mono.justOrEmpty(res.getValue()));
    }

    /**
     * Find all accessible Process Items
     *
     * List all Process Items that have been created and the credentials has access.
     *
     * Available sort query values: createdAt, lastModifiedAt.
     *
     * @param size The number of records returned within a single API call.
     * @param page The page number of the current page in the returned records, 0 is the first page.
     * @param sort Sorting criteria in the format: property{,asc|desc}. Example: createdAt,desc
     *
     * Default sort order is ascending. Multiple sort criteria are supported.
     *
     * Please refer to the method description for supported properties.
     * @param processId Filter by an array of process ids.
     * @param type Filter by an array of type.
     * @param taskState Filter by an array of task states.
     * @param processItemDefinitionCode Filter by an array of task definition codes.
     * @param processDefinitionId Filter by process definition ids.
     * @param processDefinitionCode Filter by process definition codes.
     * @param tenantId Filter by tenantId.
     * @param deleted Deleted Process Items filtering mode; when omitted, `EXCLUDE` applies. The Process Items of a
     * deleted
     * Process are deleted with it. With `INCLUDE` or `ONLY`, deleted Process Items are returned with their
     * `deletedAt` and `deletedBy` fields set. They are only returned when the request identifies exactly one
     * Process Definition — by exactly one `processDefinitionId`, or by exactly one `processDefinitionCode`
     * together with exactly one `tenantId` (codes are unique per tenant) — and the credentials can delete any
     * Process of that definition; otherwise they are silently left out.
     * @param context The context to associate with this operation.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the response body on successful completion of {@link Mono}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Mono<ProcessItemPage> findProcessItemsAsync(
        Integer size,
        Integer page,
        List<String> sort,
        List<UUID> processId,
        List<ProcessItemType> type,
        List<ProcessItemTaskState> taskState,
        List<String> processItemDefinitionCode,
        List<UUID> processDefinitionId,
        List<String> processDefinitionCode,
        List<UUID> tenantId,
        DeletedQueryParam deleted,
        Context context
    ) {
        return findProcessItemsWithResponseAsync(
            size,
            page,
            sort,
            processId,
            type,
            taskState,
            processItemDefinitionCode,
            processDefinitionId,
            processDefinitionCode,
            tenantId,
            deleted,
            context
        ).flatMap(res -> Mono.justOrEmpty(res.getValue()));
    }

    /**
     * Find all accessible Process Items
     *
     * List all Process Items that have been created and the credentials has access.
     *
     * Available sort query values: createdAt, lastModifiedAt.
     *
     * @param size The number of records returned within a single API call.
     * @param page The page number of the current page in the returned records, 0 is the first page.
     * @param sort Sorting criteria in the format: property{,asc|desc}. Example: createdAt,desc
     *
     * Default sort order is ascending. Multiple sort criteria are supported.
     *
     * Please refer to the method description for supported properties.
     * @param processId Filter by an array of process ids.
     * @param type Filter by an array of type.
     * @param taskState Filter by an array of task states.
     * @param processItemDefinitionCode Filter by an array of task definition codes.
     * @param processDefinitionId Filter by process definition ids.
     * @param processDefinitionCode Filter by process definition codes.
     * @param tenantId Filter by tenantId.
     * @param deleted Deleted Process Items filtering mode; when omitted, `EXCLUDE` applies. The Process Items of a
     * deleted
     * Process are deleted with it. With `INCLUDE` or `ONLY`, deleted Process Items are returned with their
     * `deletedAt` and `deletedBy` fields set. They are only returned when the request identifies exactly one
     * Process Definition — by exactly one `processDefinitionId`, or by exactly one `processDefinitionCode`
     * together with exactly one `tenantId` (codes are unique per tenant) — and the credentials can delete any
     * Process of that definition; otherwise they are silently left out.
     * @param context The context to associate with this operation.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the response body along with {@link Response}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Response<ProcessItemPage> findProcessItemsWithResponse(
        Integer size,
        Integer page,
        List<String> sort,
        List<UUID> processId,
        List<ProcessItemType> type,
        List<ProcessItemTaskState> taskState,
        List<String> processItemDefinitionCode,
        List<UUID> processDefinitionId,
        List<String> processDefinitionCode,
        List<UUID> tenantId,
        DeletedQueryParam deleted,
        Context context
    ) {
        final String accept = "application/json";
        List<String> sortConverted =
            sort == null
                ? new ArrayList<>()
                : sort
                      .stream()
                      .map(item -> Objects.toString(item, ""))
                      .collect(Collectors.toList());
        List<String> processIdConverted =
            processId == null
                ? new ArrayList<>()
                : processId
                      .stream()
                      .map(item -> Objects.toString(item, ""))
                      .collect(Collectors.toList());
        List<String> typeConverted =
            type == null
                ? new ArrayList<>()
                : type
                      .stream()
                      .map(item -> Objects.toString(item, ""))
                      .collect(Collectors.toList());
        List<String> taskStateConverted =
            taskState == null
                ? new ArrayList<>()
                : taskState
                      .stream()
                      .map(item -> Objects.toString(item, ""))
                      .collect(Collectors.toList());
        List<String> processItemDefinitionCodeConverted =
            processItemDefinitionCode == null
                ? new ArrayList<>()
                : processItemDefinitionCode
                      .stream()
                      .map(item -> Objects.toString(item, ""))
                      .collect(Collectors.toList());
        List<String> processDefinitionIdConverted =
            processDefinitionId == null
                ? new ArrayList<>()
                : processDefinitionId
                      .stream()
                      .map(item -> Objects.toString(item, ""))
                      .collect(Collectors.toList());
        List<String> processDefinitionCodeConverted =
            processDefinitionCode == null
                ? new ArrayList<>()
                : processDefinitionCode
                      .stream()
                      .map(item -> Objects.toString(item, ""))
                      .collect(Collectors.toList());
        List<String> tenantIdConverted =
            tenantId == null
                ? new ArrayList<>()
                : tenantId
                      .stream()
                      .map(item -> Objects.toString(item, ""))
                      .collect(Collectors.toList());
        return service.findProcessItemsSync(
            this.client.getHost(),
            size,
            page,
            sortConverted,
            processIdConverted,
            typeConverted,
            taskStateConverted,
            processItemDefinitionCodeConverted,
            processDefinitionIdConverted,
            processDefinitionCodeConverted,
            tenantIdConverted,
            deleted,
            accept,
            context
        );
    }

    /**
     * Find all accessible Process Items
     *
     * List all Process Items that have been created and the credentials has access.
     *
     * Available sort query values: createdAt, lastModifiedAt.
     *
     * @param size The number of records returned within a single API call.
     * @param page The page number of the current page in the returned records, 0 is the first page.
     * @param sort Sorting criteria in the format: property{,asc|desc}. Example: createdAt,desc
     *
     * Default sort order is ascending. Multiple sort criteria are supported.
     *
     * Please refer to the method description for supported properties.
     * @param processId Filter by an array of process ids.
     * @param type Filter by an array of type.
     * @param taskState Filter by an array of task states.
     * @param processItemDefinitionCode Filter by an array of task definition codes.
     * @param processDefinitionId Filter by process definition ids.
     * @param processDefinitionCode Filter by process definition codes.
     * @param tenantId Filter by tenantId.
     * @param deleted Deleted Process Items filtering mode; when omitted, `EXCLUDE` applies. The Process Items of a
     * deleted
     * Process are deleted with it. With `INCLUDE` or `ONLY`, deleted Process Items are returned with their
     * `deletedAt` and `deletedBy` fields set. They are only returned when the request identifies exactly one
     * Process Definition — by exactly one `processDefinitionId`, or by exactly one `processDefinitionCode`
     * together with exactly one `tenantId` (codes are unique per tenant) — and the credentials can delete any
     * Process of that definition; otherwise they are silently left out.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the response.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public ProcessItemPage findProcessItems(
        Integer size,
        Integer page,
        List<String> sort,
        List<UUID> processId,
        List<ProcessItemType> type,
        List<ProcessItemTaskState> taskState,
        List<String> processItemDefinitionCode,
        List<UUID> processDefinitionId,
        List<String> processDefinitionCode,
        List<UUID> tenantId,
        DeletedQueryParam deleted
    ) {
        return findProcessItemsWithResponse(
            size,
            page,
            sort,
            processId,
            type,
            taskState,
            processItemDefinitionCode,
            processDefinitionId,
            processDefinitionCode,
            tenantId,
            deleted,
            Context.NONE
        ).getValue();
    }

    /**
     * Find all accessible Process Items
     *
     * List all Process Items that have been created and the credentials has access.
     *
     * Available sort query values: createdAt, lastModifiedAt.
     *
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the response.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public ProcessItemPage findProcessItems() {
        final Integer size = null;
        final Integer page = null;
        final List<String> sort = null;
        final List<UUID> processId = null;
        final List<ProcessItemType> type = null;
        final List<ProcessItemTaskState> taskState = null;
        final List<String> processItemDefinitionCode = null;
        final List<UUID> processDefinitionId = null;
        final List<String> processDefinitionCode = null;
        final List<UUID> tenantId = null;
        final DeletedQueryParam deleted = null;
        return findProcessItemsWithResponse(
            size,
            page,
            sort,
            processId,
            type,
            taskState,
            processItemDefinitionCode,
            processDefinitionId,
            processDefinitionCode,
            tenantId,
            deleted,
            Context.NONE
        ).getValue();
    }

    /**
     * Create a new Process Item in the selected Process
     *
     * Create a Process Item and optionally fill its value.
     *
     * To create a `TASK` or a `MESSAGE` inside a thread, set `processItemThreadId` to the id of a Process Item of
     * type `THREAD` that belongs to the same Process.
     *
     * If you want to add document type elements, you can pass a reference to an existing document type element
     * indicating its 'uri'. This will copy that document into the element. In case you want to add a new document,
     * please use the corresponding API method.
     *
     * If you want the method to be idempotent, please specify the `id` field in the request body.
     *
     * @param processItemCreateParams Process Item to be created.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the response body along with {@link Response} on successful completion of {@link Mono}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Mono<Response<ProcessItem>> createProcessItemWithResponseAsync(ProcessItemCreateParams processItemCreateParams) {
        return FluxUtil.withContext(context -> createProcessItemWithResponseAsync(processItemCreateParams, context));
    }

    /**
     * Create a new Process Item in the selected Process
     *
     * Create a Process Item and optionally fill its value.
     *
     * To create a `TASK` or a `MESSAGE` inside a thread, set `processItemThreadId` to the id of a Process Item of
     * type `THREAD` that belongs to the same Process.
     *
     * If you want to add document type elements, you can pass a reference to an existing document type element
     * indicating its 'uri'. This will copy that document into the element. In case you want to add a new document,
     * please use the corresponding API method.
     *
     * If you want the method to be idempotent, please specify the `id` field in the request body.
     *
     * @param processItemCreateParams Process Item to be created.
     * @param context The context to associate with this operation.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the response body along with {@link Response} on successful completion of {@link Mono}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Mono<Response<ProcessItem>> createProcessItemWithResponseAsync(
        ProcessItemCreateParams processItemCreateParams,
        Context context
    ) {
        final String accept = "application/json";
        return service.createProcessItem(this.client.getHost(), processItemCreateParams, accept, context);
    }

    /**
     * Create a new Process Item in the selected Process
     *
     * Create a Process Item and optionally fill its value.
     *
     * To create a `TASK` or a `MESSAGE` inside a thread, set `processItemThreadId` to the id of a Process Item of
     * type `THREAD` that belongs to the same Process.
     *
     * If you want to add document type elements, you can pass a reference to an existing document type element
     * indicating its 'uri'. This will copy that document into the element. In case you want to add a new document,
     * please use the corresponding API method.
     *
     * If you want the method to be idempotent, please specify the `id` field in the request body.
     *
     * @param processItemCreateParams Process Item to be created.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the response body on successful completion of {@link Mono}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Mono<ProcessItem> createProcessItemAsync(ProcessItemCreateParams processItemCreateParams) {
        return createProcessItemWithResponseAsync(processItemCreateParams).flatMap(res -> Mono.justOrEmpty(res.getValue()));
    }

    /**
     * Create a new Process Item in the selected Process
     *
     * Create a Process Item and optionally fill its value.
     *
     * To create a `TASK` or a `MESSAGE` inside a thread, set `processItemThreadId` to the id of a Process Item of
     * type `THREAD` that belongs to the same Process.
     *
     * If you want to add document type elements, you can pass a reference to an existing document type element
     * indicating its 'uri'. This will copy that document into the element. In case you want to add a new document,
     * please use the corresponding API method.
     *
     * If you want the method to be idempotent, please specify the `id` field in the request body.
     *
     * @param processItemCreateParams Process Item to be created.
     * @param context The context to associate with this operation.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the response body on successful completion of {@link Mono}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Mono<ProcessItem> createProcessItemAsync(ProcessItemCreateParams processItemCreateParams, Context context) {
        return createProcessItemWithResponseAsync(processItemCreateParams, context).flatMap(res -> Mono.justOrEmpty(res.getValue()));
    }

    /**
     * Create a new Process Item in the selected Process
     *
     * Create a Process Item and optionally fill its value.
     *
     * To create a `TASK` or a `MESSAGE` inside a thread, set `processItemThreadId` to the id of a Process Item of
     * type `THREAD` that belongs to the same Process.
     *
     * If you want to add document type elements, you can pass a reference to an existing document type element
     * indicating its 'uri'. This will copy that document into the element. In case you want to add a new document,
     * please use the corresponding API method.
     *
     * If you want the method to be idempotent, please specify the `id` field in the request body.
     *
     * @param processItemCreateParams Process Item to be created.
     * @param context The context to associate with this operation.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the response body along with {@link Response}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Response<ProcessItem> createProcessItemWithResponse(ProcessItemCreateParams processItemCreateParams, Context context) {
        final String accept = "application/json";
        return service.createProcessItemSync(this.client.getHost(), processItemCreateParams, accept, context);
    }

    /**
     * Create a new Process Item in the selected Process
     *
     * Create a Process Item and optionally fill its value.
     *
     * To create a `TASK` or a `MESSAGE` inside a thread, set `processItemThreadId` to the id of a Process Item of
     * type `THREAD` that belongs to the same Process.
     *
     * If you want to add document type elements, you can pass a reference to an existing document type element
     * indicating its 'uri'. This will copy that document into the element. In case you want to add a new document,
     * please use the corresponding API method.
     *
     * If you want the method to be idempotent, please specify the `id` field in the request body.
     *
     * @param processItemCreateParams Process Item to be created.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the response.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public ProcessItem createProcessItem(ProcessItemCreateParams processItemCreateParams) {
        return createProcessItemWithResponse(processItemCreateParams, Context.NONE).getValue();
    }

    /**
     * Get a process item given it ID
     *
     * Allow to get a process item by ID. A deleted Process Item (the ones of a deleted Process) is returned too,
     * with its `deletedAt` and `deletedBy` fields set.
     *
     * @param id The resource ID.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the response body along with {@link Response} on successful completion of {@link Mono}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Mono<Response<ProcessItem>> retrieveProcessItemWithResponseAsync(UUID id) {
        return FluxUtil.withContext(context -> retrieveProcessItemWithResponseAsync(id, context));
    }

    /**
     * Get a process item given it ID
     *
     * Allow to get a process item by ID. A deleted Process Item (the ones of a deleted Process) is returned too,
     * with its `deletedAt` and `deletedBy` fields set.
     *
     * @param id The resource ID.
     * @param context The context to associate with this operation.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the response body along with {@link Response} on successful completion of {@link Mono}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Mono<Response<ProcessItem>> retrieveProcessItemWithResponseAsync(UUID id, Context context) {
        final String accept = "application/json";
        return service.retrieveProcessItem(this.client.getHost(), id, accept, context);
    }

    /**
     * Get a process item given it ID
     *
     * Allow to get a process item by ID. A deleted Process Item (the ones of a deleted Process) is returned too,
     * with its `deletedAt` and `deletedBy` fields set.
     *
     * @param id The resource ID.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the response body on successful completion of {@link Mono}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Mono<ProcessItem> retrieveProcessItemAsync(UUID id) {
        return retrieveProcessItemWithResponseAsync(id).flatMap(res -> Mono.justOrEmpty(res.getValue()));
    }

    /**
     * Get a process item given it ID
     *
     * Allow to get a process item by ID. A deleted Process Item (the ones of a deleted Process) is returned too,
     * with its `deletedAt` and `deletedBy` fields set.
     *
     * @param id The resource ID.
     * @param context The context to associate with this operation.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the response body on successful completion of {@link Mono}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Mono<ProcessItem> retrieveProcessItemAsync(UUID id, Context context) {
        return retrieveProcessItemWithResponseAsync(id, context).flatMap(res -> Mono.justOrEmpty(res.getValue()));
    }

    /**
     * Get a process item given it ID
     *
     * Allow to get a process item by ID. A deleted Process Item (the ones of a deleted Process) is returned too,
     * with its `deletedAt` and `deletedBy` fields set.
     *
     * @param id The resource ID.
     * @param context The context to associate with this operation.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the response body along with {@link Response}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Response<ProcessItem> retrieveProcessItemWithResponse(UUID id, Context context) {
        final String accept = "application/json";
        return service.retrieveProcessItemSync(this.client.getHost(), id, accept, context);
    }

    /**
     * Get a process item given it ID
     *
     * Allow to get a process item by ID. A deleted Process Item (the ones of a deleted Process) is returned too,
     * with its `deletedAt` and `deletedBy` fields set.
     *
     * @param id The resource ID.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the response.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public ProcessItem retrieveProcessItem(UUID id) {
        return retrieveProcessItemWithResponse(id, Context.NONE).getValue();
    }

    /**
     * Get the current AI assistance run status for a process item
     *
     * Return the status of the latest AI assistance run for the given process item.
     *
     * Poll this endpoint after triggering `generateProcessItemAiAssistance` to determine when
     * the run has finished. Returns 404 when no run has ever been triggered for the process item.
     *
     * @param id The resource ID.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return status of the latest AI assistance run for a process item along with {@link Response} on successful
     * completion of {@link Mono}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Mono<Response<ProcessItemAiAssistance>> retrieveProcessItemAiAssistanceWithResponseAsync(UUID id) {
        return FluxUtil.withContext(context -> retrieveProcessItemAiAssistanceWithResponseAsync(id, context));
    }

    /**
     * Get the current AI assistance run status for a process item
     *
     * Return the status of the latest AI assistance run for the given process item.
     *
     * Poll this endpoint after triggering `generateProcessItemAiAssistance` to determine when
     * the run has finished. Returns 404 when no run has ever been triggered for the process item.
     *
     * @param id The resource ID.
     * @param context The context to associate with this operation.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return status of the latest AI assistance run for a process item along with {@link Response} on successful
     * completion of {@link Mono}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Mono<Response<ProcessItemAiAssistance>> retrieveProcessItemAiAssistanceWithResponseAsync(UUID id, Context context) {
        final String accept = "application/json";
        return service.retrieveProcessItemAiAssistance(this.client.getHost(), id, accept, context);
    }

    /**
     * Get the current AI assistance run status for a process item
     *
     * Return the status of the latest AI assistance run for the given process item.
     *
     * Poll this endpoint after triggering `generateProcessItemAiAssistance` to determine when
     * the run has finished. Returns 404 when no run has ever been triggered for the process item.
     *
     * @param id The resource ID.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return status of the latest AI assistance run for a process item on successful completion of {@link Mono}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Mono<ProcessItemAiAssistance> retrieveProcessItemAiAssistanceAsync(UUID id) {
        return retrieveProcessItemAiAssistanceWithResponseAsync(id).flatMap(res -> Mono.justOrEmpty(res.getValue()));
    }

    /**
     * Get the current AI assistance run status for a process item
     *
     * Return the status of the latest AI assistance run for the given process item.
     *
     * Poll this endpoint after triggering `generateProcessItemAiAssistance` to determine when
     * the run has finished. Returns 404 when no run has ever been triggered for the process item.
     *
     * @param id The resource ID.
     * @param context The context to associate with this operation.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return status of the latest AI assistance run for a process item on successful completion of {@link Mono}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Mono<ProcessItemAiAssistance> retrieveProcessItemAiAssistanceAsync(UUID id, Context context) {
        return retrieveProcessItemAiAssistanceWithResponseAsync(id, context).flatMap(res -> Mono.justOrEmpty(res.getValue()));
    }

    /**
     * Get the current AI assistance run status for a process item
     *
     * Return the status of the latest AI assistance run for the given process item.
     *
     * Poll this endpoint after triggering `generateProcessItemAiAssistance` to determine when
     * the run has finished. Returns 404 when no run has ever been triggered for the process item.
     *
     * @param id The resource ID.
     * @param context The context to associate with this operation.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return status of the latest AI assistance run for a process item along with {@link Response}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Response<ProcessItemAiAssistance> retrieveProcessItemAiAssistanceWithResponse(UUID id, Context context) {
        final String accept = "application/json";
        return service.retrieveProcessItemAiAssistanceSync(this.client.getHost(), id, accept, context);
    }

    /**
     * Get the current AI assistance run status for a process item
     *
     * Return the status of the latest AI assistance run for the given process item.
     *
     * Poll this endpoint after triggering `generateProcessItemAiAssistance` to determine when
     * the run has finished. Returns 404 when no run has ever been triggered for the process item.
     *
     * @param id The resource ID.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return status of the latest AI assistance run for a process item.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public ProcessItemAiAssistance retrieveProcessItemAiAssistance(UUID id) {
        return retrieveProcessItemAiAssistanceWithResponse(id, Context.NONE).getValue();
    }

    /**
     * Trigger or poll AI assistance for a process item
     *
     * Trigger an asynchronous AI assistance run for a process item and return its current state, identified
     * by a client-supplied `requestId` (UUID). The `requestId` makes the call idempotent and lets a
     * client launch successive AI assistance attempts on the same process item — one at a time.
     *
     * Behavior given the latest persisted run (if any) for the process item:
     *
     * - No prior run → schedules a new run and returns the initial PENDING state (202).
     * - The stored `requestId` matches the incoming one → returns the current state of that run
     * without scheduling a new one (200). Use this to poll your own attempt.
     * - The stored `requestId` differs and the run is in a final state (COMPLETED or FAILED) →
     * schedules a new run on the same record, replacing the previous result (202).
     * - The stored `requestId` differs and the run is still PENDING → rejected with 409, since
     * another AI assistance attempt is already in progress on this process item.
     *
     * The AI prompt configuration comes from the process item definition.
     *
     * @param id The resource ID.
     * @param processItemAiAssistanceGenerateParams Params identifying this AI assistance attempt.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return status of the latest AI assistance run for a process item along with {@link Response} on successful
     * completion of {@link Mono}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Mono<Response<ProcessItemAiAssistance>> generateProcessItemAiAssistanceWithResponseAsync(
        UUID id,
        ProcessItemAiAssistanceGenerateParams processItemAiAssistanceGenerateParams
    ) {
        return FluxUtil.withContext(context ->
            generateProcessItemAiAssistanceWithResponseAsync(id, processItemAiAssistanceGenerateParams, context)
        );
    }

    /**
     * Trigger or poll AI assistance for a process item
     *
     * Trigger an asynchronous AI assistance run for a process item and return its current state, identified
     * by a client-supplied `requestId` (UUID). The `requestId` makes the call idempotent and lets a
     * client launch successive AI assistance attempts on the same process item — one at a time.
     *
     * Behavior given the latest persisted run (if any) for the process item:
     *
     * - No prior run → schedules a new run and returns the initial PENDING state (202).
     * - The stored `requestId` matches the incoming one → returns the current state of that run
     * without scheduling a new one (200). Use this to poll your own attempt.
     * - The stored `requestId` differs and the run is in a final state (COMPLETED or FAILED) →
     * schedules a new run on the same record, replacing the previous result (202).
     * - The stored `requestId` differs and the run is still PENDING → rejected with 409, since
     * another AI assistance attempt is already in progress on this process item.
     *
     * The AI prompt configuration comes from the process item definition.
     *
     * @param id The resource ID.
     * @param processItemAiAssistanceGenerateParams Params identifying this AI assistance attempt.
     * @param context The context to associate with this operation.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return status of the latest AI assistance run for a process item along with {@link Response} on successful
     * completion of {@link Mono}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Mono<Response<ProcessItemAiAssistance>> generateProcessItemAiAssistanceWithResponseAsync(
        UUID id,
        ProcessItemAiAssistanceGenerateParams processItemAiAssistanceGenerateParams,
        Context context
    ) {
        final String accept = "application/json";
        return service.generateProcessItemAiAssistance(this.client.getHost(), id, processItemAiAssistanceGenerateParams, accept, context);
    }

    /**
     * Trigger or poll AI assistance for a process item
     *
     * Trigger an asynchronous AI assistance run for a process item and return its current state, identified
     * by a client-supplied `requestId` (UUID). The `requestId` makes the call idempotent and lets a
     * client launch successive AI assistance attempts on the same process item — one at a time.
     *
     * Behavior given the latest persisted run (if any) for the process item:
     *
     * - No prior run → schedules a new run and returns the initial PENDING state (202).
     * - The stored `requestId` matches the incoming one → returns the current state of that run
     * without scheduling a new one (200). Use this to poll your own attempt.
     * - The stored `requestId` differs and the run is in a final state (COMPLETED or FAILED) →
     * schedules a new run on the same record, replacing the previous result (202).
     * - The stored `requestId` differs and the run is still PENDING → rejected with 409, since
     * another AI assistance attempt is already in progress on this process item.
     *
     * The AI prompt configuration comes from the process item definition.
     *
     * @param id The resource ID.
     * @param processItemAiAssistanceGenerateParams Params identifying this AI assistance attempt.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return status of the latest AI assistance run for a process item on successful completion of {@link Mono}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Mono<ProcessItemAiAssistance> generateProcessItemAiAssistanceAsync(
        UUID id,
        ProcessItemAiAssistanceGenerateParams processItemAiAssistanceGenerateParams
    ) {
        return generateProcessItemAiAssistanceWithResponseAsync(id, processItemAiAssistanceGenerateParams).flatMap(res ->
            Mono.justOrEmpty(res.getValue())
        );
    }

    /**
     * Trigger or poll AI assistance for a process item
     *
     * Trigger an asynchronous AI assistance run for a process item and return its current state, identified
     * by a client-supplied `requestId` (UUID). The `requestId` makes the call idempotent and lets a
     * client launch successive AI assistance attempts on the same process item — one at a time.
     *
     * Behavior given the latest persisted run (if any) for the process item:
     *
     * - No prior run → schedules a new run and returns the initial PENDING state (202).
     * - The stored `requestId` matches the incoming one → returns the current state of that run
     * without scheduling a new one (200). Use this to poll your own attempt.
     * - The stored `requestId` differs and the run is in a final state (COMPLETED or FAILED) →
     * schedules a new run on the same record, replacing the previous result (202).
     * - The stored `requestId` differs and the run is still PENDING → rejected with 409, since
     * another AI assistance attempt is already in progress on this process item.
     *
     * The AI prompt configuration comes from the process item definition.
     *
     * @param id The resource ID.
     * @param processItemAiAssistanceGenerateParams Params identifying this AI assistance attempt.
     * @param context The context to associate with this operation.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return status of the latest AI assistance run for a process item on successful completion of {@link Mono}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Mono<ProcessItemAiAssistance> generateProcessItemAiAssistanceAsync(
        UUID id,
        ProcessItemAiAssistanceGenerateParams processItemAiAssistanceGenerateParams,
        Context context
    ) {
        return generateProcessItemAiAssistanceWithResponseAsync(id, processItemAiAssistanceGenerateParams, context).flatMap(res ->
            Mono.justOrEmpty(res.getValue())
        );
    }

    /**
     * Trigger or poll AI assistance for a process item
     *
     * Trigger an asynchronous AI assistance run for a process item and return its current state, identified
     * by a client-supplied `requestId` (UUID). The `requestId` makes the call idempotent and lets a
     * client launch successive AI assistance attempts on the same process item — one at a time.
     *
     * Behavior given the latest persisted run (if any) for the process item:
     *
     * - No prior run → schedules a new run and returns the initial PENDING state (202).
     * - The stored `requestId` matches the incoming one → returns the current state of that run
     * without scheduling a new one (200). Use this to poll your own attempt.
     * - The stored `requestId` differs and the run is in a final state (COMPLETED or FAILED) →
     * schedules a new run on the same record, replacing the previous result (202).
     * - The stored `requestId` differs and the run is still PENDING → rejected with 409, since
     * another AI assistance attempt is already in progress on this process item.
     *
     * The AI prompt configuration comes from the process item definition.
     *
     * @param id The resource ID.
     * @param processItemAiAssistanceGenerateParams Params identifying this AI assistance attempt.
     * @param context The context to associate with this operation.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return status of the latest AI assistance run for a process item along with {@link Response}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Response<ProcessItemAiAssistance> generateProcessItemAiAssistanceWithResponse(
        UUID id,
        ProcessItemAiAssistanceGenerateParams processItemAiAssistanceGenerateParams,
        Context context
    ) {
        final String accept = "application/json";
        return service.generateProcessItemAiAssistanceSync(
            this.client.getHost(),
            id,
            processItemAiAssistanceGenerateParams,
            accept,
            context
        );
    }

    /**
     * Trigger or poll AI assistance for a process item
     *
     * Trigger an asynchronous AI assistance run for a process item and return its current state, identified
     * by a client-supplied `requestId` (UUID). The `requestId` makes the call idempotent and lets a
     * client launch successive AI assistance attempts on the same process item — one at a time.
     *
     * Behavior given the latest persisted run (if any) for the process item:
     *
     * - No prior run → schedules a new run and returns the initial PENDING state (202).
     * - The stored `requestId` matches the incoming one → returns the current state of that run
     * without scheduling a new one (200). Use this to poll your own attempt.
     * - The stored `requestId` differs and the run is in a final state (COMPLETED or FAILED) →
     * schedules a new run on the same record, replacing the previous result (202).
     * - The stored `requestId` differs and the run is still PENDING → rejected with 409, since
     * another AI assistance attempt is already in progress on this process item.
     *
     * The AI prompt configuration comes from the process item definition.
     *
     * @param id The resource ID.
     * @param processItemAiAssistanceGenerateParams Params identifying this AI assistance attempt.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return status of the latest AI assistance run for a process item.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public ProcessItemAiAssistance generateProcessItemAiAssistance(
        UUID id,
        ProcessItemAiAssistanceGenerateParams processItemAiAssistanceGenerateParams
    ) {
        return generateProcessItemAiAssistanceWithResponse(id, processItemAiAssistanceGenerateParams, Context.NONE).getValue();
    }

    /**
     * Claim a process item task
     *
     * Allow to claim a task.
     *
     * @param id The resource ID.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the response body along with {@link Response} on successful completion of {@link Mono}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Mono<Response<ProcessItem>> claimProcessItemTaskWithResponseAsync(UUID id) {
        return FluxUtil.withContext(context -> claimProcessItemTaskWithResponseAsync(id, context));
    }

    /**
     * Claim a process item task
     *
     * Allow to claim a task.
     *
     * @param id The resource ID.
     * @param context The context to associate with this operation.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the response body along with {@link Response} on successful completion of {@link Mono}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Mono<Response<ProcessItem>> claimProcessItemTaskWithResponseAsync(UUID id, Context context) {
        final String accept = "application/json";
        return service.claimProcessItemTask(this.client.getHost(), id, accept, context);
    }

    /**
     * Claim a process item task
     *
     * Allow to claim a task.
     *
     * @param id The resource ID.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the response body on successful completion of {@link Mono}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Mono<ProcessItem> claimProcessItemTaskAsync(UUID id) {
        return claimProcessItemTaskWithResponseAsync(id).flatMap(res -> Mono.justOrEmpty(res.getValue()));
    }

    /**
     * Claim a process item task
     *
     * Allow to claim a task.
     *
     * @param id The resource ID.
     * @param context The context to associate with this operation.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the response body on successful completion of {@link Mono}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Mono<ProcessItem> claimProcessItemTaskAsync(UUID id, Context context) {
        return claimProcessItemTaskWithResponseAsync(id, context).flatMap(res -> Mono.justOrEmpty(res.getValue()));
    }

    /**
     * Claim a process item task
     *
     * Allow to claim a task.
     *
     * @param id The resource ID.
     * @param context The context to associate with this operation.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the response body along with {@link Response}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Response<ProcessItem> claimProcessItemTaskWithResponse(UUID id, Context context) {
        final String accept = "application/json";
        return service.claimProcessItemTaskSync(this.client.getHost(), id, accept, context);
    }

    /**
     * Claim a process item task
     *
     * Allow to claim a task.
     *
     * @param id The resource ID.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the response.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public ProcessItem claimProcessItemTask(UUID id) {
        return claimProcessItemTaskWithResponse(id, Context.NONE).getValue();
    }

    /**
     * Assign a process item task
     *
     * Allow to assign a process item task to a user or application. Only one option will be necessary.
     *
     * @param id The resource ID.
     * @param processItemTaskAssignParams Params to change the process item task owner.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the response body along with {@link Response} on successful completion of {@link Mono}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Mono<Response<ProcessItem>> assignProcessItemTaskWithResponseAsync(
        UUID id,
        ProcessItemTaskAssignParams processItemTaskAssignParams
    ) {
        return FluxUtil.withContext(context -> assignProcessItemTaskWithResponseAsync(id, processItemTaskAssignParams, context));
    }

    /**
     * Assign a process item task
     *
     * Allow to assign a process item task to a user or application. Only one option will be necessary.
     *
     * @param id The resource ID.
     * @param processItemTaskAssignParams Params to change the process item task owner.
     * @param context The context to associate with this operation.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the response body along with {@link Response} on successful completion of {@link Mono}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Mono<Response<ProcessItem>> assignProcessItemTaskWithResponseAsync(
        UUID id,
        ProcessItemTaskAssignParams processItemTaskAssignParams,
        Context context
    ) {
        final String accept = "application/json";
        return service.assignProcessItemTask(this.client.getHost(), id, processItemTaskAssignParams, accept, context);
    }

    /**
     * Assign a process item task
     *
     * Allow to assign a process item task to a user or application. Only one option will be necessary.
     *
     * @param id The resource ID.
     * @param processItemTaskAssignParams Params to change the process item task owner.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the response body on successful completion of {@link Mono}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Mono<ProcessItem> assignProcessItemTaskAsync(UUID id, ProcessItemTaskAssignParams processItemTaskAssignParams) {
        return assignProcessItemTaskWithResponseAsync(id, processItemTaskAssignParams).flatMap(res -> Mono.justOrEmpty(res.getValue()));
    }

    /**
     * Assign a process item task
     *
     * Allow to assign a process item task to a user or application. Only one option will be necessary.
     *
     * @param id The resource ID.
     * @param processItemTaskAssignParams Params to change the process item task owner.
     * @param context The context to associate with this operation.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the response body on successful completion of {@link Mono}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Mono<ProcessItem> assignProcessItemTaskAsync(UUID id, ProcessItemTaskAssignParams processItemTaskAssignParams, Context context) {
        return assignProcessItemTaskWithResponseAsync(id, processItemTaskAssignParams, context).flatMap(res ->
            Mono.justOrEmpty(res.getValue())
        );
    }

    /**
     * Assign a process item task
     *
     * Allow to assign a process item task to a user or application. Only one option will be necessary.
     *
     * @param id The resource ID.
     * @param processItemTaskAssignParams Params to change the process item task owner.
     * @param context The context to associate with this operation.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the response body along with {@link Response}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Response<ProcessItem> assignProcessItemTaskWithResponse(
        UUID id,
        ProcessItemTaskAssignParams processItemTaskAssignParams,
        Context context
    ) {
        final String accept = "application/json";
        return service.assignProcessItemTaskSync(this.client.getHost(), id, processItemTaskAssignParams, accept, context);
    }

    /**
     * Assign a process item task
     *
     * Allow to assign a process item task to a user or application. Only one option will be necessary.
     *
     * @param id The resource ID.
     * @param processItemTaskAssignParams Params to change the process item task owner.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the response.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public ProcessItem assignProcessItemTask(UUID id, ProcessItemTaskAssignParams processItemTaskAssignParams) {
        return assignProcessItemTaskWithResponse(id, processItemTaskAssignParams, Context.NONE).getValue();
    }

    /**
     * Complete a process item task
     *
     * Allow to complete a claimed task by the principal.
     *
     * When the task has a pre-complete hook (`ProcessItemDefinitionHooks`), the hook is called first, and the task is
     * left as it was when it does not let it be completed:
     * - A bad request (400) when the hook rejects the completion: one error for each of its `ERROR` messages, with
     * the code `GLOBAL__VALIDATION` and the JSON Pointer of its `path` in the task (`/value/...`) as its location
     * when it has one, and with the code `PROCESS_ITEM__TASK_HOOK_REJECTED` when it has not.
     * - A failed dependency (424) when the hook fails, with one error whose code tells why:
     * `PROCESS_ITEM__TASK_HOOK_NOT_PICKED` (no worker took it in time), `PROCESS_ITEM__TASK_HOOK_TIMEOUT` (it did
     * not end in time), `PROCESS_ITEM__TASK_HOOK_FAILED` (it failed, or its answer breaks the rules of the hook),
     * `PROCESS_ITEM__TASK_HOOK_DATA_INVALID` (the data it answered is not valid for the form of the task) or
     * `PROCESS_ITEM__TASK_HOOK_DATA_NOT_WRITABLE` (the data it answered can not be saved). Do not retry it as it
     * is: the hook may have run.
     *
     * @param id The resource ID.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the response body along with {@link Response} on successful completion of {@link Mono}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Mono<Response<ProcessItem>> completeProcessItemTaskWithResponseAsync(UUID id) {
        return FluxUtil.withContext(context -> completeProcessItemTaskWithResponseAsync(id, context));
    }

    /**
     * Complete a process item task
     *
     * Allow to complete a claimed task by the principal.
     *
     * When the task has a pre-complete hook (`ProcessItemDefinitionHooks`), the hook is called first, and the task is
     * left as it was when it does not let it be completed:
     * - A bad request (400) when the hook rejects the completion: one error for each of its `ERROR` messages, with
     * the code `GLOBAL__VALIDATION` and the JSON Pointer of its `path` in the task (`/value/...`) as its location
     * when it has one, and with the code `PROCESS_ITEM__TASK_HOOK_REJECTED` when it has not.
     * - A failed dependency (424) when the hook fails, with one error whose code tells why:
     * `PROCESS_ITEM__TASK_HOOK_NOT_PICKED` (no worker took it in time), `PROCESS_ITEM__TASK_HOOK_TIMEOUT` (it did
     * not end in time), `PROCESS_ITEM__TASK_HOOK_FAILED` (it failed, or its answer breaks the rules of the hook),
     * `PROCESS_ITEM__TASK_HOOK_DATA_INVALID` (the data it answered is not valid for the form of the task) or
     * `PROCESS_ITEM__TASK_HOOK_DATA_NOT_WRITABLE` (the data it answered can not be saved). Do not retry it as it
     * is: the hook may have run.
     *
     * @param id The resource ID.
     * @param context The context to associate with this operation.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the response body along with {@link Response} on successful completion of {@link Mono}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Mono<Response<ProcessItem>> completeProcessItemTaskWithResponseAsync(UUID id, Context context) {
        final String accept = "application/json";
        return service.completeProcessItemTask(this.client.getHost(), id, accept, context);
    }

    /**
     * Complete a process item task
     *
     * Allow to complete a claimed task by the principal.
     *
     * When the task has a pre-complete hook (`ProcessItemDefinitionHooks`), the hook is called first, and the task is
     * left as it was when it does not let it be completed:
     * - A bad request (400) when the hook rejects the completion: one error for each of its `ERROR` messages, with
     * the code `GLOBAL__VALIDATION` and the JSON Pointer of its `path` in the task (`/value/...`) as its location
     * when it has one, and with the code `PROCESS_ITEM__TASK_HOOK_REJECTED` when it has not.
     * - A failed dependency (424) when the hook fails, with one error whose code tells why:
     * `PROCESS_ITEM__TASK_HOOK_NOT_PICKED` (no worker took it in time), `PROCESS_ITEM__TASK_HOOK_TIMEOUT` (it did
     * not end in time), `PROCESS_ITEM__TASK_HOOK_FAILED` (it failed, or its answer breaks the rules of the hook),
     * `PROCESS_ITEM__TASK_HOOK_DATA_INVALID` (the data it answered is not valid for the form of the task) or
     * `PROCESS_ITEM__TASK_HOOK_DATA_NOT_WRITABLE` (the data it answered can not be saved). Do not retry it as it
     * is: the hook may have run.
     *
     * @param id The resource ID.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the response body on successful completion of {@link Mono}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Mono<ProcessItem> completeProcessItemTaskAsync(UUID id) {
        return completeProcessItemTaskWithResponseAsync(id).flatMap(res -> Mono.justOrEmpty(res.getValue()));
    }

    /**
     * Complete a process item task
     *
     * Allow to complete a claimed task by the principal.
     *
     * When the task has a pre-complete hook (`ProcessItemDefinitionHooks`), the hook is called first, and the task is
     * left as it was when it does not let it be completed:
     * - A bad request (400) when the hook rejects the completion: one error for each of its `ERROR` messages, with
     * the code `GLOBAL__VALIDATION` and the JSON Pointer of its `path` in the task (`/value/...`) as its location
     * when it has one, and with the code `PROCESS_ITEM__TASK_HOOK_REJECTED` when it has not.
     * - A failed dependency (424) when the hook fails, with one error whose code tells why:
     * `PROCESS_ITEM__TASK_HOOK_NOT_PICKED` (no worker took it in time), `PROCESS_ITEM__TASK_HOOK_TIMEOUT` (it did
     * not end in time), `PROCESS_ITEM__TASK_HOOK_FAILED` (it failed, or its answer breaks the rules of the hook),
     * `PROCESS_ITEM__TASK_HOOK_DATA_INVALID` (the data it answered is not valid for the form of the task) or
     * `PROCESS_ITEM__TASK_HOOK_DATA_NOT_WRITABLE` (the data it answered can not be saved). Do not retry it as it
     * is: the hook may have run.
     *
     * @param id The resource ID.
     * @param context The context to associate with this operation.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the response body on successful completion of {@link Mono}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Mono<ProcessItem> completeProcessItemTaskAsync(UUID id, Context context) {
        return completeProcessItemTaskWithResponseAsync(id, context).flatMap(res -> Mono.justOrEmpty(res.getValue()));
    }

    /**
     * Complete a process item task
     *
     * Allow to complete a claimed task by the principal.
     *
     * When the task has a pre-complete hook (`ProcessItemDefinitionHooks`), the hook is called first, and the task is
     * left as it was when it does not let it be completed:
     * - A bad request (400) when the hook rejects the completion: one error for each of its `ERROR` messages, with
     * the code `GLOBAL__VALIDATION` and the JSON Pointer of its `path` in the task (`/value/...`) as its location
     * when it has one, and with the code `PROCESS_ITEM__TASK_HOOK_REJECTED` when it has not.
     * - A failed dependency (424) when the hook fails, with one error whose code tells why:
     * `PROCESS_ITEM__TASK_HOOK_NOT_PICKED` (no worker took it in time), `PROCESS_ITEM__TASK_HOOK_TIMEOUT` (it did
     * not end in time), `PROCESS_ITEM__TASK_HOOK_FAILED` (it failed, or its answer breaks the rules of the hook),
     * `PROCESS_ITEM__TASK_HOOK_DATA_INVALID` (the data it answered is not valid for the form of the task) or
     * `PROCESS_ITEM__TASK_HOOK_DATA_NOT_WRITABLE` (the data it answered can not be saved). Do not retry it as it
     * is: the hook may have run.
     *
     * @param id The resource ID.
     * @param context The context to associate with this operation.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the response body along with {@link Response}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Response<ProcessItem> completeProcessItemTaskWithResponse(UUID id, Context context) {
        final String accept = "application/json";
        return service.completeProcessItemTaskSync(this.client.getHost(), id, accept, context);
    }

    /**
     * Complete a process item task
     *
     * Allow to complete a claimed task by the principal.
     *
     * When the task has a pre-complete hook (`ProcessItemDefinitionHooks`), the hook is called first, and the task is
     * left as it was when it does not let it be completed:
     * - A bad request (400) when the hook rejects the completion: one error for each of its `ERROR` messages, with
     * the code `GLOBAL__VALIDATION` and the JSON Pointer of its `path` in the task (`/value/...`) as its location
     * when it has one, and with the code `PROCESS_ITEM__TASK_HOOK_REJECTED` when it has not.
     * - A failed dependency (424) when the hook fails, with one error whose code tells why:
     * `PROCESS_ITEM__TASK_HOOK_NOT_PICKED` (no worker took it in time), `PROCESS_ITEM__TASK_HOOK_TIMEOUT` (it did
     * not end in time), `PROCESS_ITEM__TASK_HOOK_FAILED` (it failed, or its answer breaks the rules of the hook),
     * `PROCESS_ITEM__TASK_HOOK_DATA_INVALID` (the data it answered is not valid for the form of the task) or
     * `PROCESS_ITEM__TASK_HOOK_DATA_NOT_WRITABLE` (the data it answered can not be saved). Do not retry it as it
     * is: the hook may have run.
     *
     * @param id The resource ID.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the response.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public ProcessItem completeProcessItemTask(UUID id) {
        return completeProcessItemTaskWithResponse(id, Context.NONE).getValue();
    }

    /**
     * Append a log to the process item task
     *
     * A log entry is added to the task. If the number of log entries is reached, the oldest log entry is removed.
     *
     * @param id The resource ID.
     * @param processItemTaskAppendLogParams Log to be created.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the response body along with {@link Response} on successful completion of {@link Mono}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Mono<Response<ProcessItem>> appendProcessItemTaskLogWithResponseAsync(
        UUID id,
        ProcessItemTaskAppendLogParams processItemTaskAppendLogParams
    ) {
        return FluxUtil.withContext(context -> appendProcessItemTaskLogWithResponseAsync(id, processItemTaskAppendLogParams, context));
    }

    /**
     * Append a log to the process item task
     *
     * A log entry is added to the task. If the number of log entries is reached, the oldest log entry is removed.
     *
     * @param id The resource ID.
     * @param processItemTaskAppendLogParams Log to be created.
     * @param context The context to associate with this operation.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the response body along with {@link Response} on successful completion of {@link Mono}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Mono<Response<ProcessItem>> appendProcessItemTaskLogWithResponseAsync(
        UUID id,
        ProcessItemTaskAppendLogParams processItemTaskAppendLogParams,
        Context context
    ) {
        final String accept = "application/json";
        return service.appendProcessItemTaskLog(this.client.getHost(), id, processItemTaskAppendLogParams, accept, context);
    }

    /**
     * Append a log to the process item task
     *
     * A log entry is added to the task. If the number of log entries is reached, the oldest log entry is removed.
     *
     * @param id The resource ID.
     * @param processItemTaskAppendLogParams Log to be created.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the response body on successful completion of {@link Mono}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Mono<ProcessItem> appendProcessItemTaskLogAsync(UUID id, ProcessItemTaskAppendLogParams processItemTaskAppendLogParams) {
        return appendProcessItemTaskLogWithResponseAsync(id, processItemTaskAppendLogParams).flatMap(res ->
            Mono.justOrEmpty(res.getValue())
        );
    }

    /**
     * Append a log to the process item task
     *
     * A log entry is added to the task. If the number of log entries is reached, the oldest log entry is removed.
     *
     * @param id The resource ID.
     * @param processItemTaskAppendLogParams Log to be created.
     * @param context The context to associate with this operation.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the response body on successful completion of {@link Mono}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Mono<ProcessItem> appendProcessItemTaskLogAsync(
        UUID id,
        ProcessItemTaskAppendLogParams processItemTaskAppendLogParams,
        Context context
    ) {
        return appendProcessItemTaskLogWithResponseAsync(id, processItemTaskAppendLogParams, context).flatMap(res ->
            Mono.justOrEmpty(res.getValue())
        );
    }

    /**
     * Append a log to the process item task
     *
     * A log entry is added to the task. If the number of log entries is reached, the oldest log entry is removed.
     *
     * @param id The resource ID.
     * @param processItemTaskAppendLogParams Log to be created.
     * @param context The context to associate with this operation.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the response body along with {@link Response}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Response<ProcessItem> appendProcessItemTaskLogWithResponse(
        UUID id,
        ProcessItemTaskAppendLogParams processItemTaskAppendLogParams,
        Context context
    ) {
        final String accept = "application/json";
        return service.appendProcessItemTaskLogSync(this.client.getHost(), id, processItemTaskAppendLogParams, accept, context);
    }

    /**
     * Append a log to the process item task
     *
     * A log entry is added to the task. If the number of log entries is reached, the oldest log entry is removed.
     *
     * @param id The resource ID.
     * @param processItemTaskAppendLogParams Log to be created.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the response.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public ProcessItem appendProcessItemTaskLog(UUID id, ProcessItemTaskAppendLogParams processItemTaskAppendLogParams) {
        return appendProcessItemTaskLogWithResponse(id, processItemTaskAppendLogParams, Context.NONE).getValue();
    }

    /**
     * Save JSON data
     *
     * Allow to save a JSON data validating that the data follow the related schema. If the data is invalid, then
     * the json form is marked as invalid.
     *
     * @param id The resource ID.
     * @param processItemTaskDataUpdateParams Params used to update the JSON value.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the response body along with {@link Response} on successful completion of {@link Mono}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Mono<Response<ProcessItem>> updateProcessItemTaskDataWithResponseAsync(
        UUID id,
        ProcessItemTaskDataUpdateParams processItemTaskDataUpdateParams
    ) {
        return FluxUtil.withContext(context -> updateProcessItemTaskDataWithResponseAsync(id, processItemTaskDataUpdateParams, context));
    }

    /**
     * Save JSON data
     *
     * Allow to save a JSON data validating that the data follow the related schema. If the data is invalid, then
     * the json form is marked as invalid.
     *
     * @param id The resource ID.
     * @param processItemTaskDataUpdateParams Params used to update the JSON value.
     * @param context The context to associate with this operation.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the response body along with {@link Response} on successful completion of {@link Mono}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Mono<Response<ProcessItem>> updateProcessItemTaskDataWithResponseAsync(
        UUID id,
        ProcessItemTaskDataUpdateParams processItemTaskDataUpdateParams,
        Context context
    ) {
        final String accept = "application/json";
        return service.updateProcessItemTaskData(this.client.getHost(), id, processItemTaskDataUpdateParams, accept, context);
    }

    /**
     * Save JSON data
     *
     * Allow to save a JSON data validating that the data follow the related schema. If the data is invalid, then
     * the json form is marked as invalid.
     *
     * @param id The resource ID.
     * @param processItemTaskDataUpdateParams Params used to update the JSON value.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the response body on successful completion of {@link Mono}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Mono<ProcessItem> updateProcessItemTaskDataAsync(UUID id, ProcessItemTaskDataUpdateParams processItemTaskDataUpdateParams) {
        return updateProcessItemTaskDataWithResponseAsync(id, processItemTaskDataUpdateParams).flatMap(res ->
            Mono.justOrEmpty(res.getValue())
        );
    }

    /**
     * Save JSON data
     *
     * Allow to save a JSON data validating that the data follow the related schema. If the data is invalid, then
     * the json form is marked as invalid.
     *
     * @param id The resource ID.
     * @param processItemTaskDataUpdateParams Params used to update the JSON value.
     * @param context The context to associate with this operation.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the response body on successful completion of {@link Mono}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Mono<ProcessItem> updateProcessItemTaskDataAsync(
        UUID id,
        ProcessItemTaskDataUpdateParams processItemTaskDataUpdateParams,
        Context context
    ) {
        return updateProcessItemTaskDataWithResponseAsync(id, processItemTaskDataUpdateParams, context).flatMap(res ->
            Mono.justOrEmpty(res.getValue())
        );
    }

    /**
     * Save JSON data
     *
     * Allow to save a JSON data validating that the data follow the related schema. If the data is invalid, then
     * the json form is marked as invalid.
     *
     * @param id The resource ID.
     * @param processItemTaskDataUpdateParams Params used to update the JSON value.
     * @param context The context to associate with this operation.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the response body along with {@link Response}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Response<ProcessItem> updateProcessItemTaskDataWithResponse(
        UUID id,
        ProcessItemTaskDataUpdateParams processItemTaskDataUpdateParams,
        Context context
    ) {
        final String accept = "application/json";
        return service.updateProcessItemTaskDataSync(this.client.getHost(), id, processItemTaskDataUpdateParams, accept, context);
    }

    /**
     * Save JSON data
     *
     * Allow to save a JSON data validating that the data follow the related schema. If the data is invalid, then
     * the json form is marked as invalid.
     *
     * @param id The resource ID.
     * @param processItemTaskDataUpdateParams Params used to update the JSON value.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the response.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public ProcessItem updateProcessItemTaskData(UUID id, ProcessItemTaskDataUpdateParams processItemTaskDataUpdateParams) {
        return updateProcessItemTaskDataWithResponse(id, processItemTaskDataUpdateParams, Context.NONE).getValue();
    }

    /**
     * Patch JSON data
     *
     * Allow to patch a JSON data validating that the data follow the related schema. If the data is invalid, then
     * the json is marked as invalid.
     *
     * @param id The resource ID.
     * @param jsonPatch Params to save the JSON value.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the response body along with {@link Response} on successful completion of {@link Mono}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Mono<Response<ProcessItem>> patchProcessItemTaskDataWithResponseAsync(UUID id, List<JsonPatchOperation> jsonPatch) {
        return FluxUtil.withContext(context -> patchProcessItemTaskDataWithResponseAsync(id, jsonPatch, context));
    }

    /**
     * Patch JSON data
     *
     * Allow to patch a JSON data validating that the data follow the related schema. If the data is invalid, then
     * the json is marked as invalid.
     *
     * @param id The resource ID.
     * @param jsonPatch Params to save the JSON value.
     * @param context The context to associate with this operation.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the response body along with {@link Response} on successful completion of {@link Mono}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Mono<Response<ProcessItem>> patchProcessItemTaskDataWithResponseAsync(
        UUID id,
        List<JsonPatchOperation> jsonPatch,
        Context context
    ) {
        final String accept = "application/json";
        return service.patchProcessItemTaskData(this.client.getHost(), id, jsonPatch, accept, context);
    }

    /**
     * Patch JSON data
     *
     * Allow to patch a JSON data validating that the data follow the related schema. If the data is invalid, then
     * the json is marked as invalid.
     *
     * @param id The resource ID.
     * @param jsonPatch Params to save the JSON value.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the response body on successful completion of {@link Mono}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Mono<ProcessItem> patchProcessItemTaskDataAsync(UUID id, List<JsonPatchOperation> jsonPatch) {
        return patchProcessItemTaskDataWithResponseAsync(id, jsonPatch).flatMap(res -> Mono.justOrEmpty(res.getValue()));
    }

    /**
     * Patch JSON data
     *
     * Allow to patch a JSON data validating that the data follow the related schema. If the data is invalid, then
     * the json is marked as invalid.
     *
     * @param id The resource ID.
     * @param jsonPatch Params to save the JSON value.
     * @param context The context to associate with this operation.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the response body on successful completion of {@link Mono}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Mono<ProcessItem> patchProcessItemTaskDataAsync(UUID id, List<JsonPatchOperation> jsonPatch, Context context) {
        return patchProcessItemTaskDataWithResponseAsync(id, jsonPatch, context).flatMap(res -> Mono.justOrEmpty(res.getValue()));
    }

    /**
     * Patch JSON data
     *
     * Allow to patch a JSON data validating that the data follow the related schema. If the data is invalid, then
     * the json is marked as invalid.
     *
     * @param id The resource ID.
     * @param jsonPatch Params to save the JSON value.
     * @param context The context to associate with this operation.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the response body along with {@link Response}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Response<ProcessItem> patchProcessItemTaskDataWithResponse(UUID id, List<JsonPatchOperation> jsonPatch, Context context) {
        final String accept = "application/json";
        return service.patchProcessItemTaskDataSync(this.client.getHost(), id, jsonPatch, accept, context);
    }

    /**
     * Patch JSON data
     *
     * Allow to patch a JSON data validating that the data follow the related schema. If the data is invalid, then
     * the json is marked as invalid.
     *
     * @param id The resource ID.
     * @param jsonPatch Params to save the JSON value.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the response.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public ProcessItem patchProcessItemTaskData(UUID id, List<JsonPatchOperation> jsonPatch) {
        return patchProcessItemTaskDataWithResponse(id, jsonPatch, Context.NONE).getValue();
    }

    /**
     * Save JSON context data
     *
     * Allow to save a JSON context data validating that the data follow the related schema. If the data is invalid,
     * then
     * the json form is marked as invalid.
     *
     * @param id The resource ID.
     * @param processItemTaskContextDataUpdateParams Params used to update the JSON context data value.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the response body along with {@link Response} on successful completion of {@link Mono}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Mono<Response<ProcessItem>> updateProcessItemTaskContextDataWithResponseAsync(
        UUID id,
        ProcessItemTaskContextDataUpdateParams processItemTaskContextDataUpdateParams
    ) {
        return FluxUtil.withContext(context ->
            updateProcessItemTaskContextDataWithResponseAsync(id, processItemTaskContextDataUpdateParams, context)
        );
    }

    /**
     * Save JSON context data
     *
     * Allow to save a JSON context data validating that the data follow the related schema. If the data is invalid,
     * then
     * the json form is marked as invalid.
     *
     * @param id The resource ID.
     * @param processItemTaskContextDataUpdateParams Params used to update the JSON context data value.
     * @param context The context to associate with this operation.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the response body along with {@link Response} on successful completion of {@link Mono}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Mono<Response<ProcessItem>> updateProcessItemTaskContextDataWithResponseAsync(
        UUID id,
        ProcessItemTaskContextDataUpdateParams processItemTaskContextDataUpdateParams,
        Context context
    ) {
        final String accept = "application/json";
        return service.updateProcessItemTaskContextData(this.client.getHost(), id, processItemTaskContextDataUpdateParams, accept, context);
    }

    /**
     * Save JSON context data
     *
     * Allow to save a JSON context data validating that the data follow the related schema. If the data is invalid,
     * then
     * the json form is marked as invalid.
     *
     * @param id The resource ID.
     * @param processItemTaskContextDataUpdateParams Params used to update the JSON context data value.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the response body on successful completion of {@link Mono}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Mono<ProcessItem> updateProcessItemTaskContextDataAsync(
        UUID id,
        ProcessItemTaskContextDataUpdateParams processItemTaskContextDataUpdateParams
    ) {
        return updateProcessItemTaskContextDataWithResponseAsync(id, processItemTaskContextDataUpdateParams).flatMap(res ->
            Mono.justOrEmpty(res.getValue())
        );
    }

    /**
     * Save JSON context data
     *
     * Allow to save a JSON context data validating that the data follow the related schema. If the data is invalid,
     * then
     * the json form is marked as invalid.
     *
     * @param id The resource ID.
     * @param processItemTaskContextDataUpdateParams Params used to update the JSON context data value.
     * @param context The context to associate with this operation.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the response body on successful completion of {@link Mono}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Mono<ProcessItem> updateProcessItemTaskContextDataAsync(
        UUID id,
        ProcessItemTaskContextDataUpdateParams processItemTaskContextDataUpdateParams,
        Context context
    ) {
        return updateProcessItemTaskContextDataWithResponseAsync(id, processItemTaskContextDataUpdateParams, context).flatMap(res ->
            Mono.justOrEmpty(res.getValue())
        );
    }

    /**
     * Save JSON context data
     *
     * Allow to save a JSON context data validating that the data follow the related schema. If the data is invalid,
     * then
     * the json form is marked as invalid.
     *
     * @param id The resource ID.
     * @param processItemTaskContextDataUpdateParams Params used to update the JSON context data value.
     * @param context The context to associate with this operation.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the response body along with {@link Response}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Response<ProcessItem> updateProcessItemTaskContextDataWithResponse(
        UUID id,
        ProcessItemTaskContextDataUpdateParams processItemTaskContextDataUpdateParams,
        Context context
    ) {
        final String accept = "application/json";
        return service.updateProcessItemTaskContextDataSync(
            this.client.getHost(),
            id,
            processItemTaskContextDataUpdateParams,
            accept,
            context
        );
    }

    /**
     * Save JSON context data
     *
     * Allow to save a JSON context data validating that the data follow the related schema. If the data is invalid,
     * then
     * the json form is marked as invalid.
     *
     * @param id The resource ID.
     * @param processItemTaskContextDataUpdateParams Params used to update the JSON context data value.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the response.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public ProcessItem updateProcessItemTaskContextData(
        UUID id,
        ProcessItemTaskContextDataUpdateParams processItemTaskContextDataUpdateParams
    ) {
        return updateProcessItemTaskContextDataWithResponse(id, processItemTaskContextDataUpdateParams, Context.NONE).getValue();
    }

    /**
     * Download a Form rendered as PDF or Zip of PDFs (when the element is multiple)
     *
     * Given a task, generate a PDF from a Form type element with the data filled in, if any. If there are multiple form
     * values, they are packed into a ZIP.
     *
     * Important!: To use this feature, please contact to kuflow&#064;kuflow.com.
     *
     * @param id The resource ID.
     * @param propertyPath JSON pointer to the property with the error. See:
     * https://datatracker.ietf.org/doc/html/rfc6901
     *
     * ie: /user/name or /users/1/name.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the response body along with {@link Response} on successful completion of {@link Mono}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Mono<Response<BinaryData>> downloadProcessItemTaskDataWebformsAsDocumentWithResponseAsync(UUID id, String propertyPath) {
        return FluxUtil.withContext(context -> downloadProcessItemTaskDataWebformsAsDocumentWithResponseAsync(id, propertyPath, context));
    }

    /**
     * Download a Form rendered as PDF or Zip of PDFs (when the element is multiple)
     *
     * Given a task, generate a PDF from a Form type element with the data filled in, if any. If there are multiple form
     * values, they are packed into a ZIP.
     *
     * Important!: To use this feature, please contact to kuflow&#064;kuflow.com.
     *
     * @param id The resource ID.
     * @param propertyPath JSON pointer to the property with the error. See:
     * https://datatracker.ietf.org/doc/html/rfc6901
     *
     * ie: /user/name or /users/1/name.
     * @param context The context to associate with this operation.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the response body along with {@link Response} on successful completion of {@link Mono}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Mono<Response<BinaryData>> downloadProcessItemTaskDataWebformsAsDocumentWithResponseAsync(
        UUID id,
        String propertyPath,
        Context context
    ) {
        final String accept = "application/pdf, application/zip, application/json";
        return service.downloadProcessItemTaskDataWebformsAsDocument(this.client.getHost(), id, propertyPath, accept, context);
    }

    /**
     * Download a Form rendered as PDF or Zip of PDFs (when the element is multiple)
     *
     * Given a task, generate a PDF from a Form type element with the data filled in, if any. If there are multiple form
     * values, they are packed into a ZIP.
     *
     * Important!: To use this feature, please contact to kuflow&#064;kuflow.com.
     *
     * @param id The resource ID.
     * @param propertyPath JSON pointer to the property with the error. See:
     * https://datatracker.ietf.org/doc/html/rfc6901
     *
     * ie: /user/name or /users/1/name.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the response body on successful completion of {@link Mono}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Mono<BinaryData> downloadProcessItemTaskDataWebformsAsDocumentAsync(UUID id, String propertyPath) {
        return downloadProcessItemTaskDataWebformsAsDocumentWithResponseAsync(id, propertyPath).flatMap(res ->
            Mono.justOrEmpty(res.getValue())
        );
    }

    /**
     * Download a Form rendered as PDF or Zip of PDFs (when the element is multiple)
     *
     * Given a task, generate a PDF from a Form type element with the data filled in, if any. If there are multiple form
     * values, they are packed into a ZIP.
     *
     * Important!: To use this feature, please contact to kuflow&#064;kuflow.com.
     *
     * @param id The resource ID.
     * @param propertyPath JSON pointer to the property with the error. See:
     * https://datatracker.ietf.org/doc/html/rfc6901
     *
     * ie: /user/name or /users/1/name.
     * @param context The context to associate with this operation.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the response body on successful completion of {@link Mono}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Mono<BinaryData> downloadProcessItemTaskDataWebformsAsDocumentAsync(UUID id, String propertyPath, Context context) {
        return downloadProcessItemTaskDataWebformsAsDocumentWithResponseAsync(id, propertyPath, context).flatMap(res ->
            Mono.justOrEmpty(res.getValue())
        );
    }

    /**
     * Download a Form rendered as PDF or Zip of PDFs (when the element is multiple)
     *
     * Given a task, generate a PDF from a Form type element with the data filled in, if any. If there are multiple form
     * values, they are packed into a ZIP.
     *
     * Important!: To use this feature, please contact to kuflow&#064;kuflow.com.
     *
     * @param id The resource ID.
     * @param propertyPath JSON pointer to the property with the error. See:
     * https://datatracker.ietf.org/doc/html/rfc6901
     *
     * ie: /user/name or /users/1/name.
     * @param context The context to associate with this operation.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the response body along with {@link Response}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Response<BinaryData> downloadProcessItemTaskDataWebformsAsDocumentWithResponse(UUID id, String propertyPath, Context context) {
        final String accept = "application/pdf, application/zip, application/json";
        return service.downloadProcessItemTaskDataWebformsAsDocumentSync(this.client.getHost(), id, propertyPath, accept, context);
    }

    /**
     * Download a Form rendered as PDF or Zip of PDFs (when the element is multiple)
     *
     * Given a task, generate a PDF from a Form type element with the data filled in, if any. If there are multiple form
     * values, they are packed into a ZIP.
     *
     * Important!: To use this feature, please contact to kuflow&#064;kuflow.com.
     *
     * @param id The resource ID.
     * @param propertyPath JSON pointer to the property with the error. See:
     * https://datatracker.ietf.org/doc/html/rfc6901
     *
     * ie: /user/name or /users/1/name.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the response.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public BinaryData downloadProcessItemTaskDataWebformsAsDocument(UUID id, String propertyPath) {
        return downloadProcessItemTaskDataWebformsAsDocumentWithResponse(id, propertyPath, Context.NONE).getValue();
    }
}
