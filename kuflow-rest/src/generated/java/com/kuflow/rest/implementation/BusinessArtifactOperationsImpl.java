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
import com.azure.core.annotation.Delete;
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
import com.kuflow.rest.model.BusinessArtifact;
import com.kuflow.rest.model.BusinessArtifactAction;
import com.kuflow.rest.model.BusinessArtifactActionCreateArtifactPrepare;
import com.kuflow.rest.model.BusinessArtifactActionCreateArtifactPrepareParams;
import com.kuflow.rest.model.BusinessArtifactActionCreateParams;
import com.kuflow.rest.model.BusinessArtifactActionStartProcessPrepare;
import com.kuflow.rest.model.BusinessArtifactActionStartProcessPrepareParams;
import com.kuflow.rest.model.BusinessArtifactCreateParams;
import com.kuflow.rest.model.BusinessArtifactDataUpdateParams;
import com.kuflow.rest.model.BusinessArtifactFeedItem;
import com.kuflow.rest.model.BusinessArtifactFeedItemCreateParams;
import com.kuflow.rest.model.BusinessArtifactFeedItemUpdateParams;
import com.kuflow.rest.model.BusinessArtifactPage;
import com.kuflow.rest.model.DefaultErrorException;
import com.kuflow.rest.model.DeletedQueryParam;
import com.kuflow.rest.model.DocumentReference;
import com.kuflow.rest.model.JsonPatchOperation;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import java.util.stream.Collectors;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

/**
 * An instance of this class provides access to all the operations defined in BusinessArtifactOperations.
 */
public final class BusinessArtifactOperationsImpl {

    /**
     * The proxy service used to perform REST calls.
     */
    private final BusinessArtifactOperationsService service;

    /**
     * The service client containing this operation class.
     */
    private final KuFlowClientImpl client;

    /**
     * Initializes an instance of BusinessArtifactOperationsImpl.
     *
     * @param client the instance of the service client containing this operation class.
     */
    BusinessArtifactOperationsImpl(KuFlowClientImpl client) {
        this.service = RestProxy.create(BusinessArtifactOperationsService.class, client.getHttpPipeline(), client.getSerializerAdapter());
        this.client = client;
    }

    /**
     * The interface defining all the services for KuFlowClientBusinessArtifactOperations to be used by the proxy
     * service to perform REST calls.
     */
    @Host("{$host}")
    @ServiceInterface(name = "KuFlowClientBusinessArtifactOperations")
    public interface BusinessArtifactOperationsService {
        @Get("/business-artifacts")
        @ExpectedResponses({ 200 })
        @UnexpectedResponseExceptionType(DefaultErrorException.class)
        Mono<Response<BusinessArtifactPage>> findBusinessArtifacts(
            @HostParam("$host") String host,
            @QueryParam("size") Integer size,
            @QueryParam("page") Integer page,
            @QueryParam(value = "sort", multipleQueryParams = true) List<String> sort,
            @QueryParam(value = "tenantId", multipleQueryParams = true) List<String> tenantId,
            @QueryParam(value = "applicationCode", multipleQueryParams = true) List<String> applicationCode,
            @QueryParam(value = "businessArtifactDefinitionId", multipleQueryParams = true) List<String> businessArtifactDefinitionId,
            @QueryParam(value = "businessArtifactDefinitionCode", multipleQueryParams = true) List<String> businessArtifactDefinitionCode,
            @QueryParam(value = "value", multipleQueryParams = true) List<String> value,
            @QueryParam("deleted") DeletedQueryParam deleted,
            @HeaderParam("Accept") String accept,
            Context context
        );

        @Get("/business-artifacts")
        @ExpectedResponses({ 200 })
        @UnexpectedResponseExceptionType(DefaultErrorException.class)
        Response<BusinessArtifactPage> findBusinessArtifactsSync(
            @HostParam("$host") String host,
            @QueryParam("size") Integer size,
            @QueryParam("page") Integer page,
            @QueryParam(value = "sort", multipleQueryParams = true) List<String> sort,
            @QueryParam(value = "tenantId", multipleQueryParams = true) List<String> tenantId,
            @QueryParam(value = "applicationCode", multipleQueryParams = true) List<String> applicationCode,
            @QueryParam(value = "businessArtifactDefinitionId", multipleQueryParams = true) List<String> businessArtifactDefinitionId,
            @QueryParam(value = "businessArtifactDefinitionCode", multipleQueryParams = true) List<String> businessArtifactDefinitionCode,
            @QueryParam(value = "value", multipleQueryParams = true) List<String> value,
            @QueryParam("deleted") DeletedQueryParam deleted,
            @HeaderParam("Accept") String accept,
            Context context
        );

        @Post("/business-artifacts")
        @ExpectedResponses({ 200, 201 })
        @UnexpectedResponseExceptionType(DefaultErrorException.class)
        Mono<Response<BusinessArtifact>> createBusinessArtifact(
            @HostParam("$host") String host,
            @BodyParam("application/json") BusinessArtifactCreateParams businessArtifactCreateParams,
            @HeaderParam("Accept") String accept,
            Context context
        );

        @Post("/business-artifacts")
        @ExpectedResponses({ 200, 201 })
        @UnexpectedResponseExceptionType(DefaultErrorException.class)
        Response<BusinessArtifact> createBusinessArtifactSync(
            @HostParam("$host") String host,
            @BodyParam("application/json") BusinessArtifactCreateParams businessArtifactCreateParams,
            @HeaderParam("Accept") String accept,
            Context context
        );

        @Get("/business-artifacts/{id}")
        @ExpectedResponses({ 200 })
        @UnexpectedResponseExceptionType(DefaultErrorException.class)
        Mono<Response<BusinessArtifact>> retrieveBusinessArtifact(
            @HostParam("$host") String host,
            @PathParam("id") UUID id,
            @HeaderParam("Accept") String accept,
            Context context
        );

        @Get("/business-artifacts/{id}")
        @ExpectedResponses({ 200 })
        @UnexpectedResponseExceptionType(DefaultErrorException.class)
        Response<BusinessArtifact> retrieveBusinessArtifactSync(
            @HostParam("$host") String host,
            @PathParam("id") UUID id,
            @HeaderParam("Accept") String accept,
            Context context
        );

        @Delete("/business-artifacts/{id}")
        @ExpectedResponses({ 204 })
        @UnexpectedResponseExceptionType(DefaultErrorException.class)
        Mono<Response<Void>> deleteBusinessArtifact(
            @HostParam("$host") String host,
            @PathParam("id") UUID id,
            @HeaderParam("Accept") String accept,
            Context context
        );

        @Delete("/business-artifacts/{id}")
        @ExpectedResponses({ 204 })
        @UnexpectedResponseExceptionType(DefaultErrorException.class)
        Response<Void> deleteBusinessArtifactSync(
            @HostParam("$host") String host,
            @PathParam("id") UUID id,
            @HeaderParam("Accept") String accept,
            Context context
        );

        @Post("/business-artifacts/{id}/~actions/restore")
        @ExpectedResponses({ 200 })
        @UnexpectedResponseExceptionType(DefaultErrorException.class)
        Mono<Response<BusinessArtifact>> restoreBusinessArtifact(
            @HostParam("$host") String host,
            @PathParam("id") UUID id,
            @HeaderParam("Accept") String accept,
            Context context
        );

        @Post("/business-artifacts/{id}/~actions/restore")
        @ExpectedResponses({ 200 })
        @UnexpectedResponseExceptionType(DefaultErrorException.class)
        Response<BusinessArtifact> restoreBusinessArtifactSync(
            @HostParam("$host") String host,
            @PathParam("id") UUID id,
            @HeaderParam("Accept") String accept,
            Context context
        );

        @Put("/business-artifacts/{id}/data")
        @ExpectedResponses({ 200 })
        @UnexpectedResponseExceptionType(DefaultErrorException.class)
        Mono<Response<BusinessArtifact>> updateBusinessArtifactData(
            @HostParam("$host") String host,
            @PathParam("id") UUID id,
            @BodyParam("application/json") BusinessArtifactDataUpdateParams businessArtifactDataUpdateParams,
            @HeaderParam("Accept") String accept,
            Context context
        );

        @Put("/business-artifacts/{id}/data")
        @ExpectedResponses({ 200 })
        @UnexpectedResponseExceptionType(DefaultErrorException.class)
        Response<BusinessArtifact> updateBusinessArtifactDataSync(
            @HostParam("$host") String host,
            @PathParam("id") UUID id,
            @BodyParam("application/json") BusinessArtifactDataUpdateParams businessArtifactDataUpdateParams,
            @HeaderParam("Accept") String accept,
            Context context
        );

        @Patch("/business-artifacts/{id}/data")
        @ExpectedResponses({ 200 })
        @UnexpectedResponseExceptionType(DefaultErrorException.class)
        Mono<Response<BusinessArtifact>> patchBusinessArtifactData(
            @HostParam("$host") String host,
            @PathParam("id") UUID id,
            @BodyParam("application/json-patch+json") List<JsonPatchOperation> jsonPatch,
            @HeaderParam("Accept") String accept,
            Context context
        );

        @Patch("/business-artifacts/{id}/data")
        @ExpectedResponses({ 200 })
        @UnexpectedResponseExceptionType(DefaultErrorException.class)
        Response<BusinessArtifact> patchBusinessArtifactDataSync(
            @HostParam("$host") String host,
            @PathParam("id") UUID id,
            @BodyParam("application/json-patch+json") List<JsonPatchOperation> jsonPatch,
            @HeaderParam("Accept") String accept,
            Context context
        );

        @Post("/business-artifacts/{id}/actions")
        @ExpectedResponses({ 200, 201 })
        @UnexpectedResponseExceptionType(DefaultErrorException.class)
        Mono<Response<BusinessArtifactAction>> createBusinessArtifactAction(
            @HostParam("$host") String host,
            @PathParam("id") UUID id,
            @BodyParam("application/json") BusinessArtifactActionCreateParams businessArtifactActionCreateParams,
            @HeaderParam("Accept") String accept,
            Context context
        );

        @Post("/business-artifacts/{id}/actions")
        @ExpectedResponses({ 200, 201 })
        @UnexpectedResponseExceptionType(DefaultErrorException.class)
        Response<BusinessArtifactAction> createBusinessArtifactActionSync(
            @HostParam("$host") String host,
            @PathParam("id") UUID id,
            @BodyParam("application/json") BusinessArtifactActionCreateParams businessArtifactActionCreateParams,
            @HeaderParam("Accept") String accept,
            Context context
        );

        @Get("/business-artifacts/{id}/actions/{actionId}")
        @ExpectedResponses({ 200 })
        @UnexpectedResponseExceptionType(DefaultErrorException.class)
        Mono<Response<BusinessArtifactAction>> retrieveBusinessArtifactAction(
            @HostParam("$host") String host,
            @PathParam("id") UUID id,
            @PathParam("actionId") UUID actionId,
            @HeaderParam("Accept") String accept,
            Context context
        );

        @Get("/business-artifacts/{id}/actions/{actionId}")
        @ExpectedResponses({ 200 })
        @UnexpectedResponseExceptionType(DefaultErrorException.class)
        Response<BusinessArtifactAction> retrieveBusinessArtifactActionSync(
            @HostParam("$host") String host,
            @PathParam("id") UUID id,
            @PathParam("actionId") UUID actionId,
            @HeaderParam("Accept") String accept,
            Context context
        );

        @Post("/business-artifacts/{id}/actions/{actionId}/~actions/cancel")
        @ExpectedResponses({ 200 })
        @UnexpectedResponseExceptionType(DefaultErrorException.class)
        Mono<Response<BusinessArtifactAction>> cancelBusinessArtifactAction(
            @HostParam("$host") String host,
            @PathParam("id") UUID id,
            @PathParam("actionId") UUID actionId,
            @HeaderParam("Accept") String accept,
            Context context
        );

        @Post("/business-artifacts/{id}/actions/{actionId}/~actions/cancel")
        @ExpectedResponses({ 200 })
        @UnexpectedResponseExceptionType(DefaultErrorException.class)
        Response<BusinessArtifactAction> cancelBusinessArtifactActionSync(
            @HostParam("$host") String host,
            @PathParam("id") UUID id,
            @PathParam("actionId") UUID actionId,
            @HeaderParam("Accept") String accept,
            Context context
        );

        @Post("/business-artifacts/{id}/~actions/prepare-create-artifact")
        @ExpectedResponses({ 200 })
        @UnexpectedResponseExceptionType(DefaultErrorException.class)
        Mono<Response<BusinessArtifactActionCreateArtifactPrepare>> prepareBusinessArtifactActionCreateArtifact(
            @HostParam("$host") String host,
            @PathParam("id") UUID id,
            @BodyParam(
                "application/json"
            ) BusinessArtifactActionCreateArtifactPrepareParams businessArtifactActionCreateArtifactPrepareParams,
            @HeaderParam("Accept") String accept,
            Context context
        );

        @Post("/business-artifacts/{id}/~actions/prepare-create-artifact")
        @ExpectedResponses({ 200 })
        @UnexpectedResponseExceptionType(DefaultErrorException.class)
        Response<BusinessArtifactActionCreateArtifactPrepare> prepareBusinessArtifactActionCreateArtifactSync(
            @HostParam("$host") String host,
            @PathParam("id") UUID id,
            @BodyParam(
                "application/json"
            ) BusinessArtifactActionCreateArtifactPrepareParams businessArtifactActionCreateArtifactPrepareParams,
            @HeaderParam("Accept") String accept,
            Context context
        );

        @Post("/business-artifacts/{id}/~actions/prepare-start-process")
        @ExpectedResponses({ 200 })
        @UnexpectedResponseExceptionType(DefaultErrorException.class)
        Mono<Response<BusinessArtifactActionStartProcessPrepare>> prepareBusinessArtifactActionStartProcess(
            @HostParam("$host") String host,
            @PathParam("id") UUID id,
            @BodyParam("application/json") BusinessArtifactActionStartProcessPrepareParams businessArtifactActionStartProcessPrepareParams,
            @HeaderParam("Accept") String accept,
            Context context
        );

        @Post("/business-artifacts/{id}/~actions/prepare-start-process")
        @ExpectedResponses({ 200 })
        @UnexpectedResponseExceptionType(DefaultErrorException.class)
        Response<BusinessArtifactActionStartProcessPrepare> prepareBusinessArtifactActionStartProcessSync(
            @HostParam("$host") String host,
            @PathParam("id") UUID id,
            @BodyParam("application/json") BusinessArtifactActionStartProcessPrepareParams businessArtifactActionStartProcessPrepareParams,
            @HeaderParam("Accept") String accept,
            Context context
        );

        @Post("/business-artifacts/{id}/~actions/upload-document")
        @ExpectedResponses({ 200 })
        @UnexpectedResponseExceptionType(DefaultErrorException.class)
        Mono<Response<DocumentReference>> uploadBusinessArtifactDocument(
            @HostParam("$host") String host,
            @PathParam("id") UUID id,
            @QueryParam("fileContentType") String fileContentType,
            @QueryParam("fileName") String fileName,
            @BodyParam("application/octet-stream") Flux<ByteBuffer> file,
            @HeaderParam("Content-Length") long contentLength,
            @HeaderParam("Accept") String accept,
            Context context
        );

        @Post("/business-artifacts/{id}/~actions/upload-document")
        @ExpectedResponses({ 200 })
        @UnexpectedResponseExceptionType(DefaultErrorException.class)
        Mono<Response<DocumentReference>> uploadBusinessArtifactDocument(
            @HostParam("$host") String host,
            @PathParam("id") UUID id,
            @QueryParam("fileContentType") String fileContentType,
            @QueryParam("fileName") String fileName,
            @BodyParam("application/octet-stream") BinaryData file,
            @HeaderParam("Content-Length") long contentLength,
            @HeaderParam("Accept") String accept,
            Context context
        );

        @Post("/business-artifacts/{id}/~actions/upload-document")
        @ExpectedResponses({ 200 })
        @UnexpectedResponseExceptionType(DefaultErrorException.class)
        Response<DocumentReference> uploadBusinessArtifactDocumentSync(
            @HostParam("$host") String host,
            @PathParam("id") UUID id,
            @QueryParam("fileContentType") String fileContentType,
            @QueryParam("fileName") String fileName,
            @BodyParam("application/octet-stream") BinaryData file,
            @HeaderParam("Content-Length") long contentLength,
            @HeaderParam("Accept") String accept,
            Context context
        );

        @Get("/business-artifacts/{id}/~actions/download-document")
        @ExpectedResponses({ 200 })
        @UnexpectedResponseExceptionType(DefaultErrorException.class)
        Mono<Response<BinaryData>> downloadBusinessArtifactDocument(
            @HostParam("$host") String host,
            @PathParam("id") UUID id,
            @QueryParam("documentUri") String documentUri,
            @HeaderParam("Accept") String accept,
            Context context
        );

        @Get("/business-artifacts/{id}/~actions/download-document")
        @ExpectedResponses({ 200 })
        @UnexpectedResponseExceptionType(DefaultErrorException.class)
        Response<BinaryData> downloadBusinessArtifactDocumentSync(
            @HostParam("$host") String host,
            @PathParam("id") UUID id,
            @QueryParam("documentUri") String documentUri,
            @HeaderParam("Accept") String accept,
            Context context
        );

        @Post("/business-artifact-feed-items")
        @ExpectedResponses({ 200, 201 })
        @UnexpectedResponseExceptionType(DefaultErrorException.class)
        Mono<Response<BusinessArtifactFeedItem>> createBusinessArtifactFeedItem(
            @HostParam("$host") String host,
            @BodyParam("application/json") BusinessArtifactFeedItemCreateParams businessArtifactFeedItemCreateParams,
            @HeaderParam("Accept") String accept,
            Context context
        );

        @Post("/business-artifact-feed-items")
        @ExpectedResponses({ 200, 201 })
        @UnexpectedResponseExceptionType(DefaultErrorException.class)
        Response<BusinessArtifactFeedItem> createBusinessArtifactFeedItemSync(
            @HostParam("$host") String host,
            @BodyParam("application/json") BusinessArtifactFeedItemCreateParams businessArtifactFeedItemCreateParams,
            @HeaderParam("Accept") String accept,
            Context context
        );

        @Get("/business-artifact-feed-items/{id}")
        @ExpectedResponses({ 200 })
        @UnexpectedResponseExceptionType(DefaultErrorException.class)
        Mono<Response<BusinessArtifactFeedItem>> retrieveBusinessArtifactFeedItem(
            @HostParam("$host") String host,
            @PathParam("id") UUID id,
            @HeaderParam("Accept") String accept,
            Context context
        );

        @Get("/business-artifact-feed-items/{id}")
        @ExpectedResponses({ 200 })
        @UnexpectedResponseExceptionType(DefaultErrorException.class)
        Response<BusinessArtifactFeedItem> retrieveBusinessArtifactFeedItemSync(
            @HostParam("$host") String host,
            @PathParam("id") UUID id,
            @HeaderParam("Accept") String accept,
            Context context
        );

        @Put("/business-artifact-feed-items/{id}")
        @ExpectedResponses({ 200 })
        @UnexpectedResponseExceptionType(DefaultErrorException.class)
        Mono<Response<BusinessArtifactFeedItem>> updateBusinessArtifactFeedItem(
            @HostParam("$host") String host,
            @PathParam("id") UUID id,
            @BodyParam("application/json") BusinessArtifactFeedItemUpdateParams businessArtifactFeedItemUpdateParams,
            @HeaderParam("Accept") String accept,
            Context context
        );

        @Put("/business-artifact-feed-items/{id}")
        @ExpectedResponses({ 200 })
        @UnexpectedResponseExceptionType(DefaultErrorException.class)
        Response<BusinessArtifactFeedItem> updateBusinessArtifactFeedItemSync(
            @HostParam("$host") String host,
            @PathParam("id") UUID id,
            @BodyParam("application/json") BusinessArtifactFeedItemUpdateParams businessArtifactFeedItemUpdateParams,
            @HeaderParam("Accept") String accept,
            Context context
        );
    }

    /**
     * Find all accessible Business Artifacts
     *
     * List all the Business Artifacts that have been created and the credentials has access.
     *
     * Available sort query values: id, createdAt, lastModifiedAt.
     *
     * @param size The number of records returned within a single API call.
     * @param page The page number of the current page in the returned records, 0 is the first page.
     * @param sort Sorting criteria in the format: property{,asc|desc}. Example: createdAt,desc
     *
     * Default sort order is ascending. Multiple sort criteria are supported.
     *
     * Please refer to the method description for supported properties.
     * @param tenantId Filter by tenantId.
     * @param applicationCode Filter by application codes.
     * @param businessArtifactDefinitionId Filter by an array of business artifact definition ids.
     * @param businessArtifactDefinitionCode Filter by an array of business artifact definition codes. A code is only
     * unique in its application: with
     * `applicationCode`, only the definitions of those applications match.
     * @param value Filter by indexed field values. Each value is an expression with the format
     * `fieldCode operation value1 value2...` (space-separated).
     *
     * Supported operations: `eq`, `le`, `ge`, `between`, `contains`, `in`.
     *
     * It needs exactly one Business Artifact Definition: one `businessArtifactDefinitionId`, or one
     * `businessArtifactDefinitionCode` that names only one definition. When several applications use that code,
     * `applicationCode` says which.
     * @param deleted Soft-deleted Business Artifacts filtering mode; when omitted, `EXCLUDE` applies. With `INCLUDE` or
     * `ONLY`,
     * deleted Business Artifacts are returned with their `deletedAt` and `deletedBy` fields set. They are only
     * returned when the request identifies exactly one Business Artifact Definition — by exactly one
     * `businessArtifactDefinitionId`, or by exactly one `businessArtifactDefinitionCode` together with exactly one
     * `tenantId` and exactly one `applicationCode` (a code is only unique in its application) — and the
     * credentials can archive or supervise its Business Artifacts; otherwise they are silently left out.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the response body along with {@link Response} on successful completion of {@link Mono}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Mono<Response<BusinessArtifactPage>> findBusinessArtifactsWithResponseAsync(
        Integer size,
        Integer page,
        List<String> sort,
        List<UUID> tenantId,
        List<String> applicationCode,
        List<UUID> businessArtifactDefinitionId,
        List<String> businessArtifactDefinitionCode,
        List<String> value,
        DeletedQueryParam deleted
    ) {
        return FluxUtil.withContext(context ->
            findBusinessArtifactsWithResponseAsync(
                size,
                page,
                sort,
                tenantId,
                applicationCode,
                businessArtifactDefinitionId,
                businessArtifactDefinitionCode,
                value,
                deleted,
                context
            )
        );
    }

    /**
     * Find all accessible Business Artifacts
     *
     * List all the Business Artifacts that have been created and the credentials has access.
     *
     * Available sort query values: id, createdAt, lastModifiedAt.
     *
     * @param size The number of records returned within a single API call.
     * @param page The page number of the current page in the returned records, 0 is the first page.
     * @param sort Sorting criteria in the format: property{,asc|desc}. Example: createdAt,desc
     *
     * Default sort order is ascending. Multiple sort criteria are supported.
     *
     * Please refer to the method description for supported properties.
     * @param tenantId Filter by tenantId.
     * @param applicationCode Filter by application codes.
     * @param businessArtifactDefinitionId Filter by an array of business artifact definition ids.
     * @param businessArtifactDefinitionCode Filter by an array of business artifact definition codes. A code is only
     * unique in its application: with
     * `applicationCode`, only the definitions of those applications match.
     * @param value Filter by indexed field values. Each value is an expression with the format
     * `fieldCode operation value1 value2...` (space-separated).
     *
     * Supported operations: `eq`, `le`, `ge`, `between`, `contains`, `in`.
     *
     * It needs exactly one Business Artifact Definition: one `businessArtifactDefinitionId`, or one
     * `businessArtifactDefinitionCode` that names only one definition. When several applications use that code,
     * `applicationCode` says which.
     * @param deleted Soft-deleted Business Artifacts filtering mode; when omitted, `EXCLUDE` applies. With `INCLUDE` or
     * `ONLY`,
     * deleted Business Artifacts are returned with their `deletedAt` and `deletedBy` fields set. They are only
     * returned when the request identifies exactly one Business Artifact Definition — by exactly one
     * `businessArtifactDefinitionId`, or by exactly one `businessArtifactDefinitionCode` together with exactly one
     * `tenantId` and exactly one `applicationCode` (a code is only unique in its application) — and the
     * credentials can archive or supervise its Business Artifacts; otherwise they are silently left out.
     * @param context The context to associate with this operation.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the response body along with {@link Response} on successful completion of {@link Mono}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Mono<Response<BusinessArtifactPage>> findBusinessArtifactsWithResponseAsync(
        Integer size,
        Integer page,
        List<String> sort,
        List<UUID> tenantId,
        List<String> applicationCode,
        List<UUID> businessArtifactDefinitionId,
        List<String> businessArtifactDefinitionCode,
        List<String> value,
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
        List<String> tenantIdConverted =
            tenantId == null
                ? new ArrayList<>()
                : tenantId
                      .stream()
                      .map(item -> Objects.toString(item, ""))
                      .collect(Collectors.toList());
        List<String> applicationCodeConverted =
            applicationCode == null
                ? new ArrayList<>()
                : applicationCode
                      .stream()
                      .map(item -> Objects.toString(item, ""))
                      .collect(Collectors.toList());
        List<String> businessArtifactDefinitionIdConverted =
            businessArtifactDefinitionId == null
                ? new ArrayList<>()
                : businessArtifactDefinitionId
                      .stream()
                      .map(item -> Objects.toString(item, ""))
                      .collect(Collectors.toList());
        List<String> businessArtifactDefinitionCodeConverted =
            businessArtifactDefinitionCode == null
                ? new ArrayList<>()
                : businessArtifactDefinitionCode
                      .stream()
                      .map(item -> Objects.toString(item, ""))
                      .collect(Collectors.toList());
        List<String> valueConverted =
            value == null
                ? new ArrayList<>()
                : value
                      .stream()
                      .map(item -> Objects.toString(item, ""))
                      .collect(Collectors.toList());
        return service.findBusinessArtifacts(
            this.client.getHost(),
            size,
            page,
            sortConverted,
            tenantIdConverted,
            applicationCodeConverted,
            businessArtifactDefinitionIdConverted,
            businessArtifactDefinitionCodeConverted,
            valueConverted,
            deleted,
            accept,
            context
        );
    }

    /**
     * Find all accessible Business Artifacts
     *
     * List all the Business Artifacts that have been created and the credentials has access.
     *
     * Available sort query values: id, createdAt, lastModifiedAt.
     *
     * @param size The number of records returned within a single API call.
     * @param page The page number of the current page in the returned records, 0 is the first page.
     * @param sort Sorting criteria in the format: property{,asc|desc}. Example: createdAt,desc
     *
     * Default sort order is ascending. Multiple sort criteria are supported.
     *
     * Please refer to the method description for supported properties.
     * @param tenantId Filter by tenantId.
     * @param applicationCode Filter by application codes.
     * @param businessArtifactDefinitionId Filter by an array of business artifact definition ids.
     * @param businessArtifactDefinitionCode Filter by an array of business artifact definition codes. A code is only
     * unique in its application: with
     * `applicationCode`, only the definitions of those applications match.
     * @param value Filter by indexed field values. Each value is an expression with the format
     * `fieldCode operation value1 value2...` (space-separated).
     *
     * Supported operations: `eq`, `le`, `ge`, `between`, `contains`, `in`.
     *
     * It needs exactly one Business Artifact Definition: one `businessArtifactDefinitionId`, or one
     * `businessArtifactDefinitionCode` that names only one definition. When several applications use that code,
     * `applicationCode` says which.
     * @param deleted Soft-deleted Business Artifacts filtering mode; when omitted, `EXCLUDE` applies. With `INCLUDE` or
     * `ONLY`,
     * deleted Business Artifacts are returned with their `deletedAt` and `deletedBy` fields set. They are only
     * returned when the request identifies exactly one Business Artifact Definition — by exactly one
     * `businessArtifactDefinitionId`, or by exactly one `businessArtifactDefinitionCode` together with exactly one
     * `tenantId` and exactly one `applicationCode` (a code is only unique in its application) — and the
     * credentials can archive or supervise its Business Artifacts; otherwise they are silently left out.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the response body on successful completion of {@link Mono}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Mono<BusinessArtifactPage> findBusinessArtifactsAsync(
        Integer size,
        Integer page,
        List<String> sort,
        List<UUID> tenantId,
        List<String> applicationCode,
        List<UUID> businessArtifactDefinitionId,
        List<String> businessArtifactDefinitionCode,
        List<String> value,
        DeletedQueryParam deleted
    ) {
        return findBusinessArtifactsWithResponseAsync(
            size,
            page,
            sort,
            tenantId,
            applicationCode,
            businessArtifactDefinitionId,
            businessArtifactDefinitionCode,
            value,
            deleted
        ).flatMap(res -> Mono.justOrEmpty(res.getValue()));
    }

    /**
     * Find all accessible Business Artifacts
     *
     * List all the Business Artifacts that have been created and the credentials has access.
     *
     * Available sort query values: id, createdAt, lastModifiedAt.
     *
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the response body on successful completion of {@link Mono}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Mono<BusinessArtifactPage> findBusinessArtifactsAsync() {
        final Integer size = null;
        final Integer page = null;
        final List<String> sort = null;
        final List<UUID> tenantId = null;
        final List<String> applicationCode = null;
        final List<UUID> businessArtifactDefinitionId = null;
        final List<String> businessArtifactDefinitionCode = null;
        final List<String> value = null;
        final DeletedQueryParam deleted = null;
        return findBusinessArtifactsWithResponseAsync(
            size,
            page,
            sort,
            tenantId,
            applicationCode,
            businessArtifactDefinitionId,
            businessArtifactDefinitionCode,
            value,
            deleted
        ).flatMap(res -> Mono.justOrEmpty(res.getValue()));
    }

    /**
     * Find all accessible Business Artifacts
     *
     * List all the Business Artifacts that have been created and the credentials has access.
     *
     * Available sort query values: id, createdAt, lastModifiedAt.
     *
     * @param size The number of records returned within a single API call.
     * @param page The page number of the current page in the returned records, 0 is the first page.
     * @param sort Sorting criteria in the format: property{,asc|desc}. Example: createdAt,desc
     *
     * Default sort order is ascending. Multiple sort criteria are supported.
     *
     * Please refer to the method description for supported properties.
     * @param tenantId Filter by tenantId.
     * @param applicationCode Filter by application codes.
     * @param businessArtifactDefinitionId Filter by an array of business artifact definition ids.
     * @param businessArtifactDefinitionCode Filter by an array of business artifact definition codes. A code is only
     * unique in its application: with
     * `applicationCode`, only the definitions of those applications match.
     * @param value Filter by indexed field values. Each value is an expression with the format
     * `fieldCode operation value1 value2...` (space-separated).
     *
     * Supported operations: `eq`, `le`, `ge`, `between`, `contains`, `in`.
     *
     * It needs exactly one Business Artifact Definition: one `businessArtifactDefinitionId`, or one
     * `businessArtifactDefinitionCode` that names only one definition. When several applications use that code,
     * `applicationCode` says which.
     * @param deleted Soft-deleted Business Artifacts filtering mode; when omitted, `EXCLUDE` applies. With `INCLUDE` or
     * `ONLY`,
     * deleted Business Artifacts are returned with their `deletedAt` and `deletedBy` fields set. They are only
     * returned when the request identifies exactly one Business Artifact Definition — by exactly one
     * `businessArtifactDefinitionId`, or by exactly one `businessArtifactDefinitionCode` together with exactly one
     * `tenantId` and exactly one `applicationCode` (a code is only unique in its application) — and the
     * credentials can archive or supervise its Business Artifacts; otherwise they are silently left out.
     * @param context The context to associate with this operation.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the response body on successful completion of {@link Mono}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Mono<BusinessArtifactPage> findBusinessArtifactsAsync(
        Integer size,
        Integer page,
        List<String> sort,
        List<UUID> tenantId,
        List<String> applicationCode,
        List<UUID> businessArtifactDefinitionId,
        List<String> businessArtifactDefinitionCode,
        List<String> value,
        DeletedQueryParam deleted,
        Context context
    ) {
        return findBusinessArtifactsWithResponseAsync(
            size,
            page,
            sort,
            tenantId,
            applicationCode,
            businessArtifactDefinitionId,
            businessArtifactDefinitionCode,
            value,
            deleted,
            context
        ).flatMap(res -> Mono.justOrEmpty(res.getValue()));
    }

    /**
     * Find all accessible Business Artifacts
     *
     * List all the Business Artifacts that have been created and the credentials has access.
     *
     * Available sort query values: id, createdAt, lastModifiedAt.
     *
     * @param size The number of records returned within a single API call.
     * @param page The page number of the current page in the returned records, 0 is the first page.
     * @param sort Sorting criteria in the format: property{,asc|desc}. Example: createdAt,desc
     *
     * Default sort order is ascending. Multiple sort criteria are supported.
     *
     * Please refer to the method description for supported properties.
     * @param tenantId Filter by tenantId.
     * @param applicationCode Filter by application codes.
     * @param businessArtifactDefinitionId Filter by an array of business artifact definition ids.
     * @param businessArtifactDefinitionCode Filter by an array of business artifact definition codes. A code is only
     * unique in its application: with
     * `applicationCode`, only the definitions of those applications match.
     * @param value Filter by indexed field values. Each value is an expression with the format
     * `fieldCode operation value1 value2...` (space-separated).
     *
     * Supported operations: `eq`, `le`, `ge`, `between`, `contains`, `in`.
     *
     * It needs exactly one Business Artifact Definition: one `businessArtifactDefinitionId`, or one
     * `businessArtifactDefinitionCode` that names only one definition. When several applications use that code,
     * `applicationCode` says which.
     * @param deleted Soft-deleted Business Artifacts filtering mode; when omitted, `EXCLUDE` applies. With `INCLUDE` or
     * `ONLY`,
     * deleted Business Artifacts are returned with their `deletedAt` and `deletedBy` fields set. They are only
     * returned when the request identifies exactly one Business Artifact Definition — by exactly one
     * `businessArtifactDefinitionId`, or by exactly one `businessArtifactDefinitionCode` together with exactly one
     * `tenantId` and exactly one `applicationCode` (a code is only unique in its application) — and the
     * credentials can archive or supervise its Business Artifacts; otherwise they are silently left out.
     * @param context The context to associate with this operation.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the response body along with {@link Response}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Response<BusinessArtifactPage> findBusinessArtifactsWithResponse(
        Integer size,
        Integer page,
        List<String> sort,
        List<UUID> tenantId,
        List<String> applicationCode,
        List<UUID> businessArtifactDefinitionId,
        List<String> businessArtifactDefinitionCode,
        List<String> value,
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
        List<String> tenantIdConverted =
            tenantId == null
                ? new ArrayList<>()
                : tenantId
                      .stream()
                      .map(item -> Objects.toString(item, ""))
                      .collect(Collectors.toList());
        List<String> applicationCodeConverted =
            applicationCode == null
                ? new ArrayList<>()
                : applicationCode
                      .stream()
                      .map(item -> Objects.toString(item, ""))
                      .collect(Collectors.toList());
        List<String> businessArtifactDefinitionIdConverted =
            businessArtifactDefinitionId == null
                ? new ArrayList<>()
                : businessArtifactDefinitionId
                      .stream()
                      .map(item -> Objects.toString(item, ""))
                      .collect(Collectors.toList());
        List<String> businessArtifactDefinitionCodeConverted =
            businessArtifactDefinitionCode == null
                ? new ArrayList<>()
                : businessArtifactDefinitionCode
                      .stream()
                      .map(item -> Objects.toString(item, ""))
                      .collect(Collectors.toList());
        List<String> valueConverted =
            value == null
                ? new ArrayList<>()
                : value
                      .stream()
                      .map(item -> Objects.toString(item, ""))
                      .collect(Collectors.toList());
        return service.findBusinessArtifactsSync(
            this.client.getHost(),
            size,
            page,
            sortConverted,
            tenantIdConverted,
            applicationCodeConverted,
            businessArtifactDefinitionIdConverted,
            businessArtifactDefinitionCodeConverted,
            valueConverted,
            deleted,
            accept,
            context
        );
    }

    /**
     * Find all accessible Business Artifacts
     *
     * List all the Business Artifacts that have been created and the credentials has access.
     *
     * Available sort query values: id, createdAt, lastModifiedAt.
     *
     * @param size The number of records returned within a single API call.
     * @param page The page number of the current page in the returned records, 0 is the first page.
     * @param sort Sorting criteria in the format: property{,asc|desc}. Example: createdAt,desc
     *
     * Default sort order is ascending. Multiple sort criteria are supported.
     *
     * Please refer to the method description for supported properties.
     * @param tenantId Filter by tenantId.
     * @param applicationCode Filter by application codes.
     * @param businessArtifactDefinitionId Filter by an array of business artifact definition ids.
     * @param businessArtifactDefinitionCode Filter by an array of business artifact definition codes. A code is only
     * unique in its application: with
     * `applicationCode`, only the definitions of those applications match.
     * @param value Filter by indexed field values. Each value is an expression with the format
     * `fieldCode operation value1 value2...` (space-separated).
     *
     * Supported operations: `eq`, `le`, `ge`, `between`, `contains`, `in`.
     *
     * It needs exactly one Business Artifact Definition: one `businessArtifactDefinitionId`, or one
     * `businessArtifactDefinitionCode` that names only one definition. When several applications use that code,
     * `applicationCode` says which.
     * @param deleted Soft-deleted Business Artifacts filtering mode; when omitted, `EXCLUDE` applies. With `INCLUDE` or
     * `ONLY`,
     * deleted Business Artifacts are returned with their `deletedAt` and `deletedBy` fields set. They are only
     * returned when the request identifies exactly one Business Artifact Definition — by exactly one
     * `businessArtifactDefinitionId`, or by exactly one `businessArtifactDefinitionCode` together with exactly one
     * `tenantId` and exactly one `applicationCode` (a code is only unique in its application) — and the
     * credentials can archive or supervise its Business Artifacts; otherwise they are silently left out.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the response.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public BusinessArtifactPage findBusinessArtifacts(
        Integer size,
        Integer page,
        List<String> sort,
        List<UUID> tenantId,
        List<String> applicationCode,
        List<UUID> businessArtifactDefinitionId,
        List<String> businessArtifactDefinitionCode,
        List<String> value,
        DeletedQueryParam deleted
    ) {
        return findBusinessArtifactsWithResponse(
            size,
            page,
            sort,
            tenantId,
            applicationCode,
            businessArtifactDefinitionId,
            businessArtifactDefinitionCode,
            value,
            deleted,
            Context.NONE
        ).getValue();
    }

    /**
     * Find all accessible Business Artifacts
     *
     * List all the Business Artifacts that have been created and the credentials has access.
     *
     * Available sort query values: id, createdAt, lastModifiedAt.
     *
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the response.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public BusinessArtifactPage findBusinessArtifacts() {
        final Integer size = null;
        final Integer page = null;
        final List<String> sort = null;
        final List<UUID> tenantId = null;
        final List<String> applicationCode = null;
        final List<UUID> businessArtifactDefinitionId = null;
        final List<String> businessArtifactDefinitionCode = null;
        final List<String> value = null;
        final DeletedQueryParam deleted = null;
        return findBusinessArtifactsWithResponse(
            size,
            page,
            sort,
            tenantId,
            applicationCode,
            businessArtifactDefinitionId,
            businessArtifactDefinitionCode,
            value,
            deleted,
            Context.NONE
        ).getValue();
    }

    /**
     * Create a new Business Artifact
     *
     * Creates a Business Artifact.
     *
     * If you want the method to be idempotent, please specify the `id` field in the request body.
     *
     * @param businessArtifactCreateParams Business Artifact to create.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the response body along with {@link Response} on successful completion of {@link Mono}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Mono<Response<BusinessArtifact>> createBusinessArtifactWithResponseAsync(
        BusinessArtifactCreateParams businessArtifactCreateParams
    ) {
        return FluxUtil.withContext(context -> createBusinessArtifactWithResponseAsync(businessArtifactCreateParams, context));
    }

    /**
     * Create a new Business Artifact
     *
     * Creates a Business Artifact.
     *
     * If you want the method to be idempotent, please specify the `id` field in the request body.
     *
     * @param businessArtifactCreateParams Business Artifact to create.
     * @param context The context to associate with this operation.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the response body along with {@link Response} on successful completion of {@link Mono}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Mono<Response<BusinessArtifact>> createBusinessArtifactWithResponseAsync(
        BusinessArtifactCreateParams businessArtifactCreateParams,
        Context context
    ) {
        final String accept = "application/json";
        return service.createBusinessArtifact(this.client.getHost(), businessArtifactCreateParams, accept, context);
    }

    /**
     * Create a new Business Artifact
     *
     * Creates a Business Artifact.
     *
     * If you want the method to be idempotent, please specify the `id` field in the request body.
     *
     * @param businessArtifactCreateParams Business Artifact to create.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the response body on successful completion of {@link Mono}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Mono<BusinessArtifact> createBusinessArtifactAsync(BusinessArtifactCreateParams businessArtifactCreateParams) {
        return createBusinessArtifactWithResponseAsync(businessArtifactCreateParams).flatMap(res -> Mono.justOrEmpty(res.getValue()));
    }

    /**
     * Create a new Business Artifact
     *
     * Creates a Business Artifact.
     *
     * If you want the method to be idempotent, please specify the `id` field in the request body.
     *
     * @param businessArtifactCreateParams Business Artifact to create.
     * @param context The context to associate with this operation.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the response body on successful completion of {@link Mono}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Mono<BusinessArtifact> createBusinessArtifactAsync(BusinessArtifactCreateParams businessArtifactCreateParams, Context context) {
        return createBusinessArtifactWithResponseAsync(businessArtifactCreateParams, context).flatMap(res ->
            Mono.justOrEmpty(res.getValue())
        );
    }

    /**
     * Create a new Business Artifact
     *
     * Creates a Business Artifact.
     *
     * If you want the method to be idempotent, please specify the `id` field in the request body.
     *
     * @param businessArtifactCreateParams Business Artifact to create.
     * @param context The context to associate with this operation.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the response body along with {@link Response}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Response<BusinessArtifact> createBusinessArtifactWithResponse(
        BusinessArtifactCreateParams businessArtifactCreateParams,
        Context context
    ) {
        final String accept = "application/json";
        return service.createBusinessArtifactSync(this.client.getHost(), businessArtifactCreateParams, accept, context);
    }

    /**
     * Create a new Business Artifact
     *
     * Creates a Business Artifact.
     *
     * If you want the method to be idempotent, please specify the `id` field in the request body.
     *
     * @param businessArtifactCreateParams Business Artifact to create.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the response.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public BusinessArtifact createBusinessArtifact(BusinessArtifactCreateParams businessArtifactCreateParams) {
        return createBusinessArtifactWithResponse(businessArtifactCreateParams, Context.NONE).getValue();
    }

    /**
     * Get a Business Artifact by ID
     *
     * Returns the requested Business Artifact when has access to do it.
     *
     * @param id The resource ID.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the response body along with {@link Response} on successful completion of {@link Mono}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Mono<Response<BusinessArtifact>> retrieveBusinessArtifactWithResponseAsync(UUID id) {
        return FluxUtil.withContext(context -> retrieveBusinessArtifactWithResponseAsync(id, context));
    }

    /**
     * Get a Business Artifact by ID
     *
     * Returns the requested Business Artifact when has access to do it.
     *
     * @param id The resource ID.
     * @param context The context to associate with this operation.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the response body along with {@link Response} on successful completion of {@link Mono}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Mono<Response<BusinessArtifact>> retrieveBusinessArtifactWithResponseAsync(UUID id, Context context) {
        final String accept = "application/json";
        return service.retrieveBusinessArtifact(this.client.getHost(), id, accept, context);
    }

    /**
     * Get a Business Artifact by ID
     *
     * Returns the requested Business Artifact when has access to do it.
     *
     * @param id The resource ID.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the response body on successful completion of {@link Mono}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Mono<BusinessArtifact> retrieveBusinessArtifactAsync(UUID id) {
        return retrieveBusinessArtifactWithResponseAsync(id).flatMap(res -> Mono.justOrEmpty(res.getValue()));
    }

    /**
     * Get a Business Artifact by ID
     *
     * Returns the requested Business Artifact when has access to do it.
     *
     * @param id The resource ID.
     * @param context The context to associate with this operation.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the response body on successful completion of {@link Mono}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Mono<BusinessArtifact> retrieveBusinessArtifactAsync(UUID id, Context context) {
        return retrieveBusinessArtifactWithResponseAsync(id, context).flatMap(res -> Mono.justOrEmpty(res.getValue()));
    }

    /**
     * Get a Business Artifact by ID
     *
     * Returns the requested Business Artifact when has access to do it.
     *
     * @param id The resource ID.
     * @param context The context to associate with this operation.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the response body along with {@link Response}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Response<BusinessArtifact> retrieveBusinessArtifactWithResponse(UUID id, Context context) {
        final String accept = "application/json";
        return service.retrieveBusinessArtifactSync(this.client.getHost(), id, accept, context);
    }

    /**
     * Get a Business Artifact by ID
     *
     * Returns the requested Business Artifact when has access to do it.
     *
     * @param id The resource ID.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the response.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public BusinessArtifact retrieveBusinessArtifact(UUID id) {
        return retrieveBusinessArtifactWithResponse(id, Context.NONE).getValue();
    }

    /**
     * Delete a Business Artifact by ID
     *
     * Deletes the requested Business Artifact. The deletion is soft: the Business Artifact can be
     * brought back with the `restoreBusinessArtifact` operation.
     *
     * @param id The resource ID.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the {@link Response} on successful completion of {@link Mono}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Mono<Response<Void>> deleteBusinessArtifactWithResponseAsync(UUID id) {
        return FluxUtil.withContext(context -> deleteBusinessArtifactWithResponseAsync(id, context));
    }

    /**
     * Delete a Business Artifact by ID
     *
     * Deletes the requested Business Artifact. The deletion is soft: the Business Artifact can be
     * brought back with the `restoreBusinessArtifact` operation.
     *
     * @param id The resource ID.
     * @param context The context to associate with this operation.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the {@link Response} on successful completion of {@link Mono}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Mono<Response<Void>> deleteBusinessArtifactWithResponseAsync(UUID id, Context context) {
        final String accept = "application/json";
        return service.deleteBusinessArtifact(this.client.getHost(), id, accept, context);
    }

    /**
     * Delete a Business Artifact by ID
     *
     * Deletes the requested Business Artifact. The deletion is soft: the Business Artifact can be
     * brought back with the `restoreBusinessArtifact` operation.
     *
     * @param id The resource ID.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return A {@link Mono} that completes when a successful response is received.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Mono<Void> deleteBusinessArtifactAsync(UUID id) {
        return deleteBusinessArtifactWithResponseAsync(id).flatMap(ignored -> Mono.empty());
    }

    /**
     * Delete a Business Artifact by ID
     *
     * Deletes the requested Business Artifact. The deletion is soft: the Business Artifact can be
     * brought back with the `restoreBusinessArtifact` operation.
     *
     * @param id The resource ID.
     * @param context The context to associate with this operation.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return A {@link Mono} that completes when a successful response is received.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Mono<Void> deleteBusinessArtifactAsync(UUID id, Context context) {
        return deleteBusinessArtifactWithResponseAsync(id, context).flatMap(ignored -> Mono.empty());
    }

    /**
     * Delete a Business Artifact by ID
     *
     * Deletes the requested Business Artifact. The deletion is soft: the Business Artifact can be
     * brought back with the `restoreBusinessArtifact` operation.
     *
     * @param id The resource ID.
     * @param context The context to associate with this operation.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the {@link Response}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Response<Void> deleteBusinessArtifactWithResponse(UUID id, Context context) {
        final String accept = "application/json";
        return service.deleteBusinessArtifactSync(this.client.getHost(), id, accept, context);
    }

    /**
     * Delete a Business Artifact by ID
     *
     * Deletes the requested Business Artifact. The deletion is soft: the Business Artifact can be
     * brought back with the `restoreBusinessArtifact` operation.
     *
     * @param id The resource ID.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public void deleteBusinessArtifact(UUID id) {
        deleteBusinessArtifactWithResponse(id, Context.NONE);
    }

    /**
     * Restore a deleted Business Artifact by ID
     *
     * Restore a previously deleted Business Artifact, the undo of the `deleteBusinessArtifact`
     * operation. If the Business Artifact is not deleted, no action is taken.
     *
     * @param id The resource ID.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the response body along with {@link Response} on successful completion of {@link Mono}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Mono<Response<BusinessArtifact>> restoreBusinessArtifactWithResponseAsync(UUID id) {
        return FluxUtil.withContext(context -> restoreBusinessArtifactWithResponseAsync(id, context));
    }

    /**
     * Restore a deleted Business Artifact by ID
     *
     * Restore a previously deleted Business Artifact, the undo of the `deleteBusinessArtifact`
     * operation. If the Business Artifact is not deleted, no action is taken.
     *
     * @param id The resource ID.
     * @param context The context to associate with this operation.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the response body along with {@link Response} on successful completion of {@link Mono}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Mono<Response<BusinessArtifact>> restoreBusinessArtifactWithResponseAsync(UUID id, Context context) {
        final String accept = "application/json";
        return service.restoreBusinessArtifact(this.client.getHost(), id, accept, context);
    }

    /**
     * Restore a deleted Business Artifact by ID
     *
     * Restore a previously deleted Business Artifact, the undo of the `deleteBusinessArtifact`
     * operation. If the Business Artifact is not deleted, no action is taken.
     *
     * @param id The resource ID.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the response body on successful completion of {@link Mono}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Mono<BusinessArtifact> restoreBusinessArtifactAsync(UUID id) {
        return restoreBusinessArtifactWithResponseAsync(id).flatMap(res -> Mono.justOrEmpty(res.getValue()));
    }

    /**
     * Restore a deleted Business Artifact by ID
     *
     * Restore a previously deleted Business Artifact, the undo of the `deleteBusinessArtifact`
     * operation. If the Business Artifact is not deleted, no action is taken.
     *
     * @param id The resource ID.
     * @param context The context to associate with this operation.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the response body on successful completion of {@link Mono}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Mono<BusinessArtifact> restoreBusinessArtifactAsync(UUID id, Context context) {
        return restoreBusinessArtifactWithResponseAsync(id, context).flatMap(res -> Mono.justOrEmpty(res.getValue()));
    }

    /**
     * Restore a deleted Business Artifact by ID
     *
     * Restore a previously deleted Business Artifact, the undo of the `deleteBusinessArtifact`
     * operation. If the Business Artifact is not deleted, no action is taken.
     *
     * @param id The resource ID.
     * @param context The context to associate with this operation.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the response body along with {@link Response}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Response<BusinessArtifact> restoreBusinessArtifactWithResponse(UUID id, Context context) {
        final String accept = "application/json";
        return service.restoreBusinessArtifactSync(this.client.getHost(), id, accept, context);
    }

    /**
     * Restore a deleted Business Artifact by ID
     *
     * Restore a previously deleted Business Artifact, the undo of the `deleteBusinessArtifact`
     * operation. If the Business Artifact is not deleted, no action is taken.
     *
     * @param id The resource ID.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the response.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public BusinessArtifact restoreBusinessArtifact(UUID id) {
        return restoreBusinessArtifactWithResponse(id, Context.NONE).getValue();
    }

    /**
     * Save JSON data
     *
     * Allow to save a JSON data validating that the data follow the related schema. If the data is invalid, then
     * the json is marked as invalid.
     *
     * @param id The resource ID.
     * @param businessArtifactDataUpdateParams Params used to update the JSON value.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the response body along with {@link Response} on successful completion of {@link Mono}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Mono<Response<BusinessArtifact>> updateBusinessArtifactDataWithResponseAsync(
        UUID id,
        BusinessArtifactDataUpdateParams businessArtifactDataUpdateParams
    ) {
        return FluxUtil.withContext(context -> updateBusinessArtifactDataWithResponseAsync(id, businessArtifactDataUpdateParams, context));
    }

    /**
     * Save JSON data
     *
     * Allow to save a JSON data validating that the data follow the related schema. If the data is invalid, then
     * the json is marked as invalid.
     *
     * @param id The resource ID.
     * @param businessArtifactDataUpdateParams Params used to update the JSON value.
     * @param context The context to associate with this operation.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the response body along with {@link Response} on successful completion of {@link Mono}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Mono<Response<BusinessArtifact>> updateBusinessArtifactDataWithResponseAsync(
        UUID id,
        BusinessArtifactDataUpdateParams businessArtifactDataUpdateParams,
        Context context
    ) {
        final String accept = "application/json";
        return service.updateBusinessArtifactData(this.client.getHost(), id, businessArtifactDataUpdateParams, accept, context);
    }

    /**
     * Save JSON data
     *
     * Allow to save a JSON data validating that the data follow the related schema. If the data is invalid, then
     * the json is marked as invalid.
     *
     * @param id The resource ID.
     * @param businessArtifactDataUpdateParams Params used to update the JSON value.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the response body on successful completion of {@link Mono}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Mono<BusinessArtifact> updateBusinessArtifactDataAsync(
        UUID id,
        BusinessArtifactDataUpdateParams businessArtifactDataUpdateParams
    ) {
        return updateBusinessArtifactDataWithResponseAsync(id, businessArtifactDataUpdateParams).flatMap(res ->
            Mono.justOrEmpty(res.getValue())
        );
    }

    /**
     * Save JSON data
     *
     * Allow to save a JSON data validating that the data follow the related schema. If the data is invalid, then
     * the json is marked as invalid.
     *
     * @param id The resource ID.
     * @param businessArtifactDataUpdateParams Params used to update the JSON value.
     * @param context The context to associate with this operation.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the response body on successful completion of {@link Mono}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Mono<BusinessArtifact> updateBusinessArtifactDataAsync(
        UUID id,
        BusinessArtifactDataUpdateParams businessArtifactDataUpdateParams,
        Context context
    ) {
        return updateBusinessArtifactDataWithResponseAsync(id, businessArtifactDataUpdateParams, context).flatMap(res ->
            Mono.justOrEmpty(res.getValue())
        );
    }

    /**
     * Save JSON data
     *
     * Allow to save a JSON data validating that the data follow the related schema. If the data is invalid, then
     * the json is marked as invalid.
     *
     * @param id The resource ID.
     * @param businessArtifactDataUpdateParams Params used to update the JSON value.
     * @param context The context to associate with this operation.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the response body along with {@link Response}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Response<BusinessArtifact> updateBusinessArtifactDataWithResponse(
        UUID id,
        BusinessArtifactDataUpdateParams businessArtifactDataUpdateParams,
        Context context
    ) {
        final String accept = "application/json";
        return service.updateBusinessArtifactDataSync(this.client.getHost(), id, businessArtifactDataUpdateParams, accept, context);
    }

    /**
     * Save JSON data
     *
     * Allow to save a JSON data validating that the data follow the related schema. If the data is invalid, then
     * the json is marked as invalid.
     *
     * @param id The resource ID.
     * @param businessArtifactDataUpdateParams Params used to update the JSON value.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the response.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public BusinessArtifact updateBusinessArtifactData(UUID id, BusinessArtifactDataUpdateParams businessArtifactDataUpdateParams) {
        return updateBusinessArtifactDataWithResponse(id, businessArtifactDataUpdateParams, Context.NONE).getValue();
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
    public Mono<Response<BusinessArtifact>> patchBusinessArtifactDataWithResponseAsync(UUID id, List<JsonPatchOperation> jsonPatch) {
        return FluxUtil.withContext(context -> patchBusinessArtifactDataWithResponseAsync(id, jsonPatch, context));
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
    public Mono<Response<BusinessArtifact>> patchBusinessArtifactDataWithResponseAsync(
        UUID id,
        List<JsonPatchOperation> jsonPatch,
        Context context
    ) {
        final String accept = "application/json";
        return service.patchBusinessArtifactData(this.client.getHost(), id, jsonPatch, accept, context);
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
    public Mono<BusinessArtifact> patchBusinessArtifactDataAsync(UUID id, List<JsonPatchOperation> jsonPatch) {
        return patchBusinessArtifactDataWithResponseAsync(id, jsonPatch).flatMap(res -> Mono.justOrEmpty(res.getValue()));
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
    public Mono<BusinessArtifact> patchBusinessArtifactDataAsync(UUID id, List<JsonPatchOperation> jsonPatch, Context context) {
        return patchBusinessArtifactDataWithResponseAsync(id, jsonPatch, context).flatMap(res -> Mono.justOrEmpty(res.getValue()));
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
    public Response<BusinessArtifact> patchBusinessArtifactDataWithResponse(UUID id, List<JsonPatchOperation> jsonPatch, Context context) {
        final String accept = "application/json";
        return service.patchBusinessArtifactDataSync(this.client.getHost(), id, jsonPatch, accept, context);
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
    public BusinessArtifact patchBusinessArtifactData(UUID id, List<JsonPatchOperation> jsonPatch) {
        return patchBusinessArtifactDataWithResponse(id, jsonPatch, Context.NONE).getValue();
    }

    /**
     * Invoke a Business Artifact action
     *
     * Invoke an action on a Business Artifact.
     *
     * Whether the call returns synchronously or asynchronously depends on the action type:
     *
     * - `START_WORKFLOW`, `DOWNLOADABLE`: dispatched to a background worker. The
     * response returns immediately with `status=REQUESTED`. Poll
     * `retrieveBusinessArtifactAction` for the final state.
     * - `START_PROCESS`, `CREATE_BUSINESS_ARTIFACT`: completed synchronously. The
     * response returns with `status=COMPLETED` (or an error status).
     *
     * If you want the method to be idempotent, please specify the `id` field in the request body.
     *
     * @param id The resource ID.
     * @param businessArtifactActionCreateParams Params identifying the action to invoke.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return a Business Artifact action invocation along with {@link Response} on successful completion of
     * {@link Mono}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Mono<Response<BusinessArtifactAction>> createBusinessArtifactActionWithResponseAsync(
        UUID id,
        BusinessArtifactActionCreateParams businessArtifactActionCreateParams
    ) {
        return FluxUtil.withContext(context ->
            createBusinessArtifactActionWithResponseAsync(id, businessArtifactActionCreateParams, context)
        );
    }

    /**
     * Invoke a Business Artifact action
     *
     * Invoke an action on a Business Artifact.
     *
     * Whether the call returns synchronously or asynchronously depends on the action type:
     *
     * - `START_WORKFLOW`, `DOWNLOADABLE`: dispatched to a background worker. The
     * response returns immediately with `status=REQUESTED`. Poll
     * `retrieveBusinessArtifactAction` for the final state.
     * - `START_PROCESS`, `CREATE_BUSINESS_ARTIFACT`: completed synchronously. The
     * response returns with `status=COMPLETED` (or an error status).
     *
     * If you want the method to be idempotent, please specify the `id` field in the request body.
     *
     * @param id The resource ID.
     * @param businessArtifactActionCreateParams Params identifying the action to invoke.
     * @param context The context to associate with this operation.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return a Business Artifact action invocation along with {@link Response} on successful completion of
     * {@link Mono}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Mono<Response<BusinessArtifactAction>> createBusinessArtifactActionWithResponseAsync(
        UUID id,
        BusinessArtifactActionCreateParams businessArtifactActionCreateParams,
        Context context
    ) {
        final String accept = "application/json";
        return service.createBusinessArtifactAction(this.client.getHost(), id, businessArtifactActionCreateParams, accept, context);
    }

    /**
     * Invoke a Business Artifact action
     *
     * Invoke an action on a Business Artifact.
     *
     * Whether the call returns synchronously or asynchronously depends on the action type:
     *
     * - `START_WORKFLOW`, `DOWNLOADABLE`: dispatched to a background worker. The
     * response returns immediately with `status=REQUESTED`. Poll
     * `retrieveBusinessArtifactAction` for the final state.
     * - `START_PROCESS`, `CREATE_BUSINESS_ARTIFACT`: completed synchronously. The
     * response returns with `status=COMPLETED` (or an error status).
     *
     * If you want the method to be idempotent, please specify the `id` field in the request body.
     *
     * @param id The resource ID.
     * @param businessArtifactActionCreateParams Params identifying the action to invoke.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return a Business Artifact action invocation on successful completion of {@link Mono}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Mono<BusinessArtifactAction> createBusinessArtifactActionAsync(
        UUID id,
        BusinessArtifactActionCreateParams businessArtifactActionCreateParams
    ) {
        return createBusinessArtifactActionWithResponseAsync(id, businessArtifactActionCreateParams).flatMap(res ->
            Mono.justOrEmpty(res.getValue())
        );
    }

    /**
     * Invoke a Business Artifact action
     *
     * Invoke an action on a Business Artifact.
     *
     * Whether the call returns synchronously or asynchronously depends on the action type:
     *
     * - `START_WORKFLOW`, `DOWNLOADABLE`: dispatched to a background worker. The
     * response returns immediately with `status=REQUESTED`. Poll
     * `retrieveBusinessArtifactAction` for the final state.
     * - `START_PROCESS`, `CREATE_BUSINESS_ARTIFACT`: completed synchronously. The
     * response returns with `status=COMPLETED` (or an error status).
     *
     * If you want the method to be idempotent, please specify the `id` field in the request body.
     *
     * @param id The resource ID.
     * @param businessArtifactActionCreateParams Params identifying the action to invoke.
     * @param context The context to associate with this operation.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return a Business Artifact action invocation on successful completion of {@link Mono}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Mono<BusinessArtifactAction> createBusinessArtifactActionAsync(
        UUID id,
        BusinessArtifactActionCreateParams businessArtifactActionCreateParams,
        Context context
    ) {
        return createBusinessArtifactActionWithResponseAsync(id, businessArtifactActionCreateParams, context).flatMap(res ->
            Mono.justOrEmpty(res.getValue())
        );
    }

    /**
     * Invoke a Business Artifact action
     *
     * Invoke an action on a Business Artifact.
     *
     * Whether the call returns synchronously or asynchronously depends on the action type:
     *
     * - `START_WORKFLOW`, `DOWNLOADABLE`: dispatched to a background worker. The
     * response returns immediately with `status=REQUESTED`. Poll
     * `retrieveBusinessArtifactAction` for the final state.
     * - `START_PROCESS`, `CREATE_BUSINESS_ARTIFACT`: completed synchronously. The
     * response returns with `status=COMPLETED` (or an error status).
     *
     * If you want the method to be idempotent, please specify the `id` field in the request body.
     *
     * @param id The resource ID.
     * @param businessArtifactActionCreateParams Params identifying the action to invoke.
     * @param context The context to associate with this operation.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return a Business Artifact action invocation along with {@link Response}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Response<BusinessArtifactAction> createBusinessArtifactActionWithResponse(
        UUID id,
        BusinessArtifactActionCreateParams businessArtifactActionCreateParams,
        Context context
    ) {
        final String accept = "application/json";
        return service.createBusinessArtifactActionSync(this.client.getHost(), id, businessArtifactActionCreateParams, accept, context);
    }

    /**
     * Invoke a Business Artifact action
     *
     * Invoke an action on a Business Artifact.
     *
     * Whether the call returns synchronously or asynchronously depends on the action type:
     *
     * - `START_WORKFLOW`, `DOWNLOADABLE`: dispatched to a background worker. The
     * response returns immediately with `status=REQUESTED`. Poll
     * `retrieveBusinessArtifactAction` for the final state.
     * - `START_PROCESS`, `CREATE_BUSINESS_ARTIFACT`: completed synchronously. The
     * response returns with `status=COMPLETED` (or an error status).
     *
     * If you want the method to be idempotent, please specify the `id` field in the request body.
     *
     * @param id The resource ID.
     * @param businessArtifactActionCreateParams Params identifying the action to invoke.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return a Business Artifact action invocation.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public BusinessArtifactAction createBusinessArtifactAction(
        UUID id,
        BusinessArtifactActionCreateParams businessArtifactActionCreateParams
    ) {
        return createBusinessArtifactActionWithResponse(id, businessArtifactActionCreateParams, Context.NONE).getValue();
    }

    /**
     * Get a Business Artifact action by ID
     *
     * Returns a Business Artifact action by its ID.
     *
     * @param id The resource ID.
     * @param actionId The Business Artifact action ID.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return a Business Artifact action invocation along with {@link Response} on successful completion of
     * {@link Mono}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Mono<Response<BusinessArtifactAction>> retrieveBusinessArtifactActionWithResponseAsync(UUID id, UUID actionId) {
        return FluxUtil.withContext(context -> retrieveBusinessArtifactActionWithResponseAsync(id, actionId, context));
    }

    /**
     * Get a Business Artifact action by ID
     *
     * Returns a Business Artifact action by its ID.
     *
     * @param id The resource ID.
     * @param actionId The Business Artifact action ID.
     * @param context The context to associate with this operation.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return a Business Artifact action invocation along with {@link Response} on successful completion of
     * {@link Mono}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Mono<Response<BusinessArtifactAction>> retrieveBusinessArtifactActionWithResponseAsync(UUID id, UUID actionId, Context context) {
        final String accept = "application/json";
        return service.retrieveBusinessArtifactAction(this.client.getHost(), id, actionId, accept, context);
    }

    /**
     * Get a Business Artifact action by ID
     *
     * Returns a Business Artifact action by its ID.
     *
     * @param id The resource ID.
     * @param actionId The Business Artifact action ID.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return a Business Artifact action invocation on successful completion of {@link Mono}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Mono<BusinessArtifactAction> retrieveBusinessArtifactActionAsync(UUID id, UUID actionId) {
        return retrieveBusinessArtifactActionWithResponseAsync(id, actionId).flatMap(res -> Mono.justOrEmpty(res.getValue()));
    }

    /**
     * Get a Business Artifact action by ID
     *
     * Returns a Business Artifact action by its ID.
     *
     * @param id The resource ID.
     * @param actionId The Business Artifact action ID.
     * @param context The context to associate with this operation.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return a Business Artifact action invocation on successful completion of {@link Mono}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Mono<BusinessArtifactAction> retrieveBusinessArtifactActionAsync(UUID id, UUID actionId, Context context) {
        return retrieveBusinessArtifactActionWithResponseAsync(id, actionId, context).flatMap(res -> Mono.justOrEmpty(res.getValue()));
    }

    /**
     * Get a Business Artifact action by ID
     *
     * Returns a Business Artifact action by its ID.
     *
     * @param id The resource ID.
     * @param actionId The Business Artifact action ID.
     * @param context The context to associate with this operation.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return a Business Artifact action invocation along with {@link Response}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Response<BusinessArtifactAction> retrieveBusinessArtifactActionWithResponse(UUID id, UUID actionId, Context context) {
        final String accept = "application/json";
        return service.retrieveBusinessArtifactActionSync(this.client.getHost(), id, actionId, accept, context);
    }

    /**
     * Get a Business Artifact action by ID
     *
     * Returns a Business Artifact action by its ID.
     *
     * @param id The resource ID.
     * @param actionId The Business Artifact action ID.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return a Business Artifact action invocation.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public BusinessArtifactAction retrieveBusinessArtifactAction(UUID id, UUID actionId) {
        return retrieveBusinessArtifactActionWithResponse(id, actionId, Context.NONE).getValue();
    }

    /**
     * Cancel a Business Artifact action
     *
     * Cancel a Business Artifact action.
     *
     * Only meaningful for asynchronous actions still in `REQUESTED` state. The
     * action's status is set to `CANCELED`. If the action is already in a
     * terminal state, no transition occurs.
     *
     * @param id The resource ID.
     * @param actionId The Business Artifact action ID.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return a Business Artifact action invocation along with {@link Response} on successful completion of
     * {@link Mono}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Mono<Response<BusinessArtifactAction>> cancelBusinessArtifactActionWithResponseAsync(UUID id, UUID actionId) {
        return FluxUtil.withContext(context -> cancelBusinessArtifactActionWithResponseAsync(id, actionId, context));
    }

    /**
     * Cancel a Business Artifact action
     *
     * Cancel a Business Artifact action.
     *
     * Only meaningful for asynchronous actions still in `REQUESTED` state. The
     * action's status is set to `CANCELED`. If the action is already in a
     * terminal state, no transition occurs.
     *
     * @param id The resource ID.
     * @param actionId The Business Artifact action ID.
     * @param context The context to associate with this operation.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return a Business Artifact action invocation along with {@link Response} on successful completion of
     * {@link Mono}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Mono<Response<BusinessArtifactAction>> cancelBusinessArtifactActionWithResponseAsync(UUID id, UUID actionId, Context context) {
        final String accept = "application/json";
        return service.cancelBusinessArtifactAction(this.client.getHost(), id, actionId, accept, context);
    }

    /**
     * Cancel a Business Artifact action
     *
     * Cancel a Business Artifact action.
     *
     * Only meaningful for asynchronous actions still in `REQUESTED` state. The
     * action's status is set to `CANCELED`. If the action is already in a
     * terminal state, no transition occurs.
     *
     * @param id The resource ID.
     * @param actionId The Business Artifact action ID.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return a Business Artifact action invocation on successful completion of {@link Mono}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Mono<BusinessArtifactAction> cancelBusinessArtifactActionAsync(UUID id, UUID actionId) {
        return cancelBusinessArtifactActionWithResponseAsync(id, actionId).flatMap(res -> Mono.justOrEmpty(res.getValue()));
    }

    /**
     * Cancel a Business Artifact action
     *
     * Cancel a Business Artifact action.
     *
     * Only meaningful for asynchronous actions still in `REQUESTED` state. The
     * action's status is set to `CANCELED`. If the action is already in a
     * terminal state, no transition occurs.
     *
     * @param id The resource ID.
     * @param actionId The Business Artifact action ID.
     * @param context The context to associate with this operation.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return a Business Artifact action invocation on successful completion of {@link Mono}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Mono<BusinessArtifactAction> cancelBusinessArtifactActionAsync(UUID id, UUID actionId, Context context) {
        return cancelBusinessArtifactActionWithResponseAsync(id, actionId, context).flatMap(res -> Mono.justOrEmpty(res.getValue()));
    }

    /**
     * Cancel a Business Artifact action
     *
     * Cancel a Business Artifact action.
     *
     * Only meaningful for asynchronous actions still in `REQUESTED` state. The
     * action's status is set to `CANCELED`. If the action is already in a
     * terminal state, no transition occurs.
     *
     * @param id The resource ID.
     * @param actionId The Business Artifact action ID.
     * @param context The context to associate with this operation.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return a Business Artifact action invocation along with {@link Response}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Response<BusinessArtifactAction> cancelBusinessArtifactActionWithResponse(UUID id, UUID actionId, Context context) {
        final String accept = "application/json";
        return service.cancelBusinessArtifactActionSync(this.client.getHost(), id, actionId, accept, context);
    }

    /**
     * Cancel a Business Artifact action
     *
     * Cancel a Business Artifact action.
     *
     * Only meaningful for asynchronous actions still in `REQUESTED` state. The
     * action's status is set to `CANCELED`. If the action is already in a
     * terminal state, no transition occurs.
     *
     * @param id The resource ID.
     * @param actionId The Business Artifact action ID.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return a Business Artifact action invocation.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public BusinessArtifactAction cancelBusinessArtifactAction(UUID id, UUID actionId) {
        return cancelBusinessArtifactActionWithResponse(id, actionId, Context.NONE).getValue();
    }

    /**
     * Prepare the data for a CREATE_BUSINESS_ARTIFACT action
     *
     * Compute the pre-filled value that a `CREATE_BUSINESS_ARTIFACT` action would produce
     * for this Business Artifact, without invoking the action or persisting any state.
     *
     * Use it to populate a form that the user can review and edit. Once the user submits,
     * the filled value is sent back via `createBusinessArtifactAction` (in the
     * `createArtifact.value` field).
     *
     * @param id The resource ID.
     * @param businessArtifactActionCreateArtifactPrepareParams Params identifying the CREATE_BUSINESS_ARTIFACT action
     * to prepare.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return pre-filled value for a CREATE_BUSINESS_ARTIFACT action along with {@link Response} on successful
     * completion of {@link Mono}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Mono<Response<BusinessArtifactActionCreateArtifactPrepare>> prepareBusinessArtifactActionCreateArtifactWithResponseAsync(
        UUID id,
        BusinessArtifactActionCreateArtifactPrepareParams businessArtifactActionCreateArtifactPrepareParams
    ) {
        return FluxUtil.withContext(context ->
            prepareBusinessArtifactActionCreateArtifactWithResponseAsync(id, businessArtifactActionCreateArtifactPrepareParams, context)
        );
    }

    /**
     * Prepare the data for a CREATE_BUSINESS_ARTIFACT action
     *
     * Compute the pre-filled value that a `CREATE_BUSINESS_ARTIFACT` action would produce
     * for this Business Artifact, without invoking the action or persisting any state.
     *
     * Use it to populate a form that the user can review and edit. Once the user submits,
     * the filled value is sent back via `createBusinessArtifactAction` (in the
     * `createArtifact.value` field).
     *
     * @param id The resource ID.
     * @param businessArtifactActionCreateArtifactPrepareParams Params identifying the CREATE_BUSINESS_ARTIFACT action
     * to prepare.
     * @param context The context to associate with this operation.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return pre-filled value for a CREATE_BUSINESS_ARTIFACT action along with {@link Response} on successful
     * completion of {@link Mono}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Mono<Response<BusinessArtifactActionCreateArtifactPrepare>> prepareBusinessArtifactActionCreateArtifactWithResponseAsync(
        UUID id,
        BusinessArtifactActionCreateArtifactPrepareParams businessArtifactActionCreateArtifactPrepareParams,
        Context context
    ) {
        final String accept = "application/json";
        return service.prepareBusinessArtifactActionCreateArtifact(
            this.client.getHost(),
            id,
            businessArtifactActionCreateArtifactPrepareParams,
            accept,
            context
        );
    }

    /**
     * Prepare the data for a CREATE_BUSINESS_ARTIFACT action
     *
     * Compute the pre-filled value that a `CREATE_BUSINESS_ARTIFACT` action would produce
     * for this Business Artifact, without invoking the action or persisting any state.
     *
     * Use it to populate a form that the user can review and edit. Once the user submits,
     * the filled value is sent back via `createBusinessArtifactAction` (in the
     * `createArtifact.value` field).
     *
     * @param id The resource ID.
     * @param businessArtifactActionCreateArtifactPrepareParams Params identifying the CREATE_BUSINESS_ARTIFACT action
     * to prepare.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return pre-filled value for a CREATE_BUSINESS_ARTIFACT action on successful completion of {@link Mono}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Mono<BusinessArtifactActionCreateArtifactPrepare> prepareBusinessArtifactActionCreateArtifactAsync(
        UUID id,
        BusinessArtifactActionCreateArtifactPrepareParams businessArtifactActionCreateArtifactPrepareParams
    ) {
        return prepareBusinessArtifactActionCreateArtifactWithResponseAsync(id, businessArtifactActionCreateArtifactPrepareParams).flatMap(
            res -> Mono.justOrEmpty(res.getValue())
        );
    }

    /**
     * Prepare the data for a CREATE_BUSINESS_ARTIFACT action
     *
     * Compute the pre-filled value that a `CREATE_BUSINESS_ARTIFACT` action would produce
     * for this Business Artifact, without invoking the action or persisting any state.
     *
     * Use it to populate a form that the user can review and edit. Once the user submits,
     * the filled value is sent back via `createBusinessArtifactAction` (in the
     * `createArtifact.value` field).
     *
     * @param id The resource ID.
     * @param businessArtifactActionCreateArtifactPrepareParams Params identifying the CREATE_BUSINESS_ARTIFACT action
     * to prepare.
     * @param context The context to associate with this operation.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return pre-filled value for a CREATE_BUSINESS_ARTIFACT action on successful completion of {@link Mono}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Mono<BusinessArtifactActionCreateArtifactPrepare> prepareBusinessArtifactActionCreateArtifactAsync(
        UUID id,
        BusinessArtifactActionCreateArtifactPrepareParams businessArtifactActionCreateArtifactPrepareParams,
        Context context
    ) {
        return prepareBusinessArtifactActionCreateArtifactWithResponseAsync(
            id,
            businessArtifactActionCreateArtifactPrepareParams,
            context
        ).flatMap(res -> Mono.justOrEmpty(res.getValue()));
    }

    /**
     * Prepare the data for a CREATE_BUSINESS_ARTIFACT action
     *
     * Compute the pre-filled value that a `CREATE_BUSINESS_ARTIFACT` action would produce
     * for this Business Artifact, without invoking the action or persisting any state.
     *
     * Use it to populate a form that the user can review and edit. Once the user submits,
     * the filled value is sent back via `createBusinessArtifactAction` (in the
     * `createArtifact.value` field).
     *
     * @param id The resource ID.
     * @param businessArtifactActionCreateArtifactPrepareParams Params identifying the CREATE_BUSINESS_ARTIFACT action
     * to prepare.
     * @param context The context to associate with this operation.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return pre-filled value for a CREATE_BUSINESS_ARTIFACT action along with {@link Response}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Response<BusinessArtifactActionCreateArtifactPrepare> prepareBusinessArtifactActionCreateArtifactWithResponse(
        UUID id,
        BusinessArtifactActionCreateArtifactPrepareParams businessArtifactActionCreateArtifactPrepareParams,
        Context context
    ) {
        final String accept = "application/json";
        return service.prepareBusinessArtifactActionCreateArtifactSync(
            this.client.getHost(),
            id,
            businessArtifactActionCreateArtifactPrepareParams,
            accept,
            context
        );
    }

    /**
     * Prepare the data for a CREATE_BUSINESS_ARTIFACT action
     *
     * Compute the pre-filled value that a `CREATE_BUSINESS_ARTIFACT` action would produce
     * for this Business Artifact, without invoking the action or persisting any state.
     *
     * Use it to populate a form that the user can review and edit. Once the user submits,
     * the filled value is sent back via `createBusinessArtifactAction` (in the
     * `createArtifact.value` field).
     *
     * @param id The resource ID.
     * @param businessArtifactActionCreateArtifactPrepareParams Params identifying the CREATE_BUSINESS_ARTIFACT action
     * to prepare.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return pre-filled value for a CREATE_BUSINESS_ARTIFACT action.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public BusinessArtifactActionCreateArtifactPrepare prepareBusinessArtifactActionCreateArtifact(
        UUID id,
        BusinessArtifactActionCreateArtifactPrepareParams businessArtifactActionCreateArtifactPrepareParams
    ) {
        return prepareBusinessArtifactActionCreateArtifactWithResponse(
            id,
            businessArtifactActionCreateArtifactPrepareParams,
            Context.NONE
        ).getValue();
    }

    /**
     * Prepare the metadata for a START_PROCESS action
     *
     * Compute the pre-filled metadata that a `START_PROCESS` action would apply to the
     * process it creates, without invoking the action or persisting any state.
     *
     * Use it to populate a form that the user can review and edit. Once the user submits,
     * the filled metadata is sent back via `createBusinessArtifactAction` (in the
     * `startProcess.metadata` field).
     *
     * @param id The resource ID.
     * @param businessArtifactActionStartProcessPrepareParams Params identifying the START_PROCESS action to prepare.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return pre-filled metadata for a START_PROCESS action along with {@link Response} on successful completion of
     * {@link Mono}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Mono<Response<BusinessArtifactActionStartProcessPrepare>> prepareBusinessArtifactActionStartProcessWithResponseAsync(
        UUID id,
        BusinessArtifactActionStartProcessPrepareParams businessArtifactActionStartProcessPrepareParams
    ) {
        return FluxUtil.withContext(context ->
            prepareBusinessArtifactActionStartProcessWithResponseAsync(id, businessArtifactActionStartProcessPrepareParams, context)
        );
    }

    /**
     * Prepare the metadata for a START_PROCESS action
     *
     * Compute the pre-filled metadata that a `START_PROCESS` action would apply to the
     * process it creates, without invoking the action or persisting any state.
     *
     * Use it to populate a form that the user can review and edit. Once the user submits,
     * the filled metadata is sent back via `createBusinessArtifactAction` (in the
     * `startProcess.metadata` field).
     *
     * @param id The resource ID.
     * @param businessArtifactActionStartProcessPrepareParams Params identifying the START_PROCESS action to prepare.
     * @param context The context to associate with this operation.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return pre-filled metadata for a START_PROCESS action along with {@link Response} on successful completion of
     * {@link Mono}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Mono<Response<BusinessArtifactActionStartProcessPrepare>> prepareBusinessArtifactActionStartProcessWithResponseAsync(
        UUID id,
        BusinessArtifactActionStartProcessPrepareParams businessArtifactActionStartProcessPrepareParams,
        Context context
    ) {
        final String accept = "application/json";
        return service.prepareBusinessArtifactActionStartProcess(
            this.client.getHost(),
            id,
            businessArtifactActionStartProcessPrepareParams,
            accept,
            context
        );
    }

    /**
     * Prepare the metadata for a START_PROCESS action
     *
     * Compute the pre-filled metadata that a `START_PROCESS` action would apply to the
     * process it creates, without invoking the action or persisting any state.
     *
     * Use it to populate a form that the user can review and edit. Once the user submits,
     * the filled metadata is sent back via `createBusinessArtifactAction` (in the
     * `startProcess.metadata` field).
     *
     * @param id The resource ID.
     * @param businessArtifactActionStartProcessPrepareParams Params identifying the START_PROCESS action to prepare.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return pre-filled metadata for a START_PROCESS action on successful completion of {@link Mono}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Mono<BusinessArtifactActionStartProcessPrepare> prepareBusinessArtifactActionStartProcessAsync(
        UUID id,
        BusinessArtifactActionStartProcessPrepareParams businessArtifactActionStartProcessPrepareParams
    ) {
        return prepareBusinessArtifactActionStartProcessWithResponseAsync(id, businessArtifactActionStartProcessPrepareParams).flatMap(
            res -> Mono.justOrEmpty(res.getValue())
        );
    }

    /**
     * Prepare the metadata for a START_PROCESS action
     *
     * Compute the pre-filled metadata that a `START_PROCESS` action would apply to the
     * process it creates, without invoking the action or persisting any state.
     *
     * Use it to populate a form that the user can review and edit. Once the user submits,
     * the filled metadata is sent back via `createBusinessArtifactAction` (in the
     * `startProcess.metadata` field).
     *
     * @param id The resource ID.
     * @param businessArtifactActionStartProcessPrepareParams Params identifying the START_PROCESS action to prepare.
     * @param context The context to associate with this operation.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return pre-filled metadata for a START_PROCESS action on successful completion of {@link Mono}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Mono<BusinessArtifactActionStartProcessPrepare> prepareBusinessArtifactActionStartProcessAsync(
        UUID id,
        BusinessArtifactActionStartProcessPrepareParams businessArtifactActionStartProcessPrepareParams,
        Context context
    ) {
        return prepareBusinessArtifactActionStartProcessWithResponseAsync(
            id,
            businessArtifactActionStartProcessPrepareParams,
            context
        ).flatMap(res -> Mono.justOrEmpty(res.getValue()));
    }

    /**
     * Prepare the metadata for a START_PROCESS action
     *
     * Compute the pre-filled metadata that a `START_PROCESS` action would apply to the
     * process it creates, without invoking the action or persisting any state.
     *
     * Use it to populate a form that the user can review and edit. Once the user submits,
     * the filled metadata is sent back via `createBusinessArtifactAction` (in the
     * `startProcess.metadata` field).
     *
     * @param id The resource ID.
     * @param businessArtifactActionStartProcessPrepareParams Params identifying the START_PROCESS action to prepare.
     * @param context The context to associate with this operation.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return pre-filled metadata for a START_PROCESS action along with {@link Response}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Response<BusinessArtifactActionStartProcessPrepare> prepareBusinessArtifactActionStartProcessWithResponse(
        UUID id,
        BusinessArtifactActionStartProcessPrepareParams businessArtifactActionStartProcessPrepareParams,
        Context context
    ) {
        final String accept = "application/json";
        return service.prepareBusinessArtifactActionStartProcessSync(
            this.client.getHost(),
            id,
            businessArtifactActionStartProcessPrepareParams,
            accept,
            context
        );
    }

    /**
     * Prepare the metadata for a START_PROCESS action
     *
     * Compute the pre-filled metadata that a `START_PROCESS` action would apply to the
     * process it creates, without invoking the action or persisting any state.
     *
     * Use it to populate a form that the user can review and edit. Once the user submits,
     * the filled metadata is sent back via `createBusinessArtifactAction` (in the
     * `startProcess.metadata` field).
     *
     * @param id The resource ID.
     * @param businessArtifactActionStartProcessPrepareParams Params identifying the START_PROCESS action to prepare.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return pre-filled metadata for a START_PROCESS action.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public BusinessArtifactActionStartProcessPrepare prepareBusinessArtifactActionStartProcess(
        UUID id,
        BusinessArtifactActionStartProcessPrepareParams businessArtifactActionStartProcessPrepareParams
    ) {
        return prepareBusinessArtifactActionStartProcessWithResponse(
            id,
            businessArtifactActionStartProcessPrepareParams,
            Context.NONE
        ).getValue();
    }

    /**
     * Upload a temporal document that later on must be linked with a domain resource
     *
     * Upload a temporal document that later on must be linked with a domain resource. It behaves as the
     * `uploadDocument` operation: the business artifact of the path must be readable by the credentials, but the
     * document is not bound to it and can be linked to any resource the credentials can update.
     *
     * **Deprecated:** use the `uploadDocument` operation instead.
     *
     * @param id The resource ID.
     * @param fileContentType Document content type.
     * @param fileName Document name.
     * @param file Document to save.
     * @param contentLength The Content-Length header for the request.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the response body along with {@link Response} on successful completion of {@link Mono}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Mono<Response<DocumentReference>> uploadBusinessArtifactDocumentWithResponseAsync(
        UUID id,
        String fileContentType,
        String fileName,
        Flux<ByteBuffer> file,
        long contentLength
    ) {
        return FluxUtil.withContext(context ->
            uploadBusinessArtifactDocumentWithResponseAsync(id, fileContentType, fileName, file, contentLength, context)
        );
    }

    /**
     * Upload a temporal document that later on must be linked with a domain resource
     *
     * Upload a temporal document that later on must be linked with a domain resource. It behaves as the
     * `uploadDocument` operation: the business artifact of the path must be readable by the credentials, but the
     * document is not bound to it and can be linked to any resource the credentials can update.
     *
     * **Deprecated:** use the `uploadDocument` operation instead.
     *
     * @param id The resource ID.
     * @param fileContentType Document content type.
     * @param fileName Document name.
     * @param file Document to save.
     * @param contentLength The Content-Length header for the request.
     * @param context The context to associate with this operation.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the response body along with {@link Response} on successful completion of {@link Mono}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Mono<Response<DocumentReference>> uploadBusinessArtifactDocumentWithResponseAsync(
        UUID id,
        String fileContentType,
        String fileName,
        Flux<ByteBuffer> file,
        long contentLength,
        Context context
    ) {
        final String accept = "application/json";
        return service.uploadBusinessArtifactDocument(
            this.client.getHost(),
            id,
            fileContentType,
            fileName,
            file,
            contentLength,
            accept,
            context
        );
    }

    /**
     * Upload a temporal document that later on must be linked with a domain resource
     *
     * Upload a temporal document that later on must be linked with a domain resource. It behaves as the
     * `uploadDocument` operation: the business artifact of the path must be readable by the credentials, but the
     * document is not bound to it and can be linked to any resource the credentials can update.
     *
     * **Deprecated:** use the `uploadDocument` operation instead.
     *
     * @param id The resource ID.
     * @param fileContentType Document content type.
     * @param fileName Document name.
     * @param file Document to save.
     * @param contentLength The Content-Length header for the request.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the response body on successful completion of {@link Mono}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Mono<DocumentReference> uploadBusinessArtifactDocumentAsync(
        UUID id,
        String fileContentType,
        String fileName,
        Flux<ByteBuffer> file,
        long contentLength
    ) {
        return uploadBusinessArtifactDocumentWithResponseAsync(id, fileContentType, fileName, file, contentLength).flatMap(res ->
            Mono.justOrEmpty(res.getValue())
        );
    }

    /**
     * Upload a temporal document that later on must be linked with a domain resource
     *
     * Upload a temporal document that later on must be linked with a domain resource. It behaves as the
     * `uploadDocument` operation: the business artifact of the path must be readable by the credentials, but the
     * document is not bound to it and can be linked to any resource the credentials can update.
     *
     * **Deprecated:** use the `uploadDocument` operation instead.
     *
     * @param id The resource ID.
     * @param fileContentType Document content type.
     * @param fileName Document name.
     * @param file Document to save.
     * @param contentLength The Content-Length header for the request.
     * @param context The context to associate with this operation.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the response body on successful completion of {@link Mono}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Mono<DocumentReference> uploadBusinessArtifactDocumentAsync(
        UUID id,
        String fileContentType,
        String fileName,
        Flux<ByteBuffer> file,
        long contentLength,
        Context context
    ) {
        return uploadBusinessArtifactDocumentWithResponseAsync(id, fileContentType, fileName, file, contentLength, context).flatMap(res ->
            Mono.justOrEmpty(res.getValue())
        );
    }

    /**
     * Upload a temporal document that later on must be linked with a domain resource
     *
     * Upload a temporal document that later on must be linked with a domain resource. It behaves as the
     * `uploadDocument` operation: the business artifact of the path must be readable by the credentials, but the
     * document is not bound to it and can be linked to any resource the credentials can update.
     *
     * **Deprecated:** use the `uploadDocument` operation instead.
     *
     * @param id The resource ID.
     * @param fileContentType Document content type.
     * @param fileName Document name.
     * @param file Document to save.
     * @param contentLength The Content-Length header for the request.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the response body along with {@link Response} on successful completion of {@link Mono}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Mono<Response<DocumentReference>> uploadBusinessArtifactDocumentWithResponseAsync(
        UUID id,
        String fileContentType,
        String fileName,
        BinaryData file,
        long contentLength
    ) {
        return FluxUtil.withContext(context ->
            uploadBusinessArtifactDocumentWithResponseAsync(id, fileContentType, fileName, file, contentLength, context)
        );
    }

    /**
     * Upload a temporal document that later on must be linked with a domain resource
     *
     * Upload a temporal document that later on must be linked with a domain resource. It behaves as the
     * `uploadDocument` operation: the business artifact of the path must be readable by the credentials, but the
     * document is not bound to it and can be linked to any resource the credentials can update.
     *
     * **Deprecated:** use the `uploadDocument` operation instead.
     *
     * @param id The resource ID.
     * @param fileContentType Document content type.
     * @param fileName Document name.
     * @param file Document to save.
     * @param contentLength The Content-Length header for the request.
     * @param context The context to associate with this operation.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the response body along with {@link Response} on successful completion of {@link Mono}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Mono<Response<DocumentReference>> uploadBusinessArtifactDocumentWithResponseAsync(
        UUID id,
        String fileContentType,
        String fileName,
        BinaryData file,
        long contentLength,
        Context context
    ) {
        final String accept = "application/json";
        return service.uploadBusinessArtifactDocument(
            this.client.getHost(),
            id,
            fileContentType,
            fileName,
            file,
            contentLength,
            accept,
            context
        );
    }

    /**
     * Upload a temporal document that later on must be linked with a domain resource
     *
     * Upload a temporal document that later on must be linked with a domain resource. It behaves as the
     * `uploadDocument` operation: the business artifact of the path must be readable by the credentials, but the
     * document is not bound to it and can be linked to any resource the credentials can update.
     *
     * **Deprecated:** use the `uploadDocument` operation instead.
     *
     * @param id The resource ID.
     * @param fileContentType Document content type.
     * @param fileName Document name.
     * @param file Document to save.
     * @param contentLength The Content-Length header for the request.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the response body on successful completion of {@link Mono}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Mono<DocumentReference> uploadBusinessArtifactDocumentAsync(
        UUID id,
        String fileContentType,
        String fileName,
        BinaryData file,
        long contentLength
    ) {
        return uploadBusinessArtifactDocumentWithResponseAsync(id, fileContentType, fileName, file, contentLength).flatMap(res ->
            Mono.justOrEmpty(res.getValue())
        );
    }

    /**
     * Upload a temporal document that later on must be linked with a domain resource
     *
     * Upload a temporal document that later on must be linked with a domain resource. It behaves as the
     * `uploadDocument` operation: the business artifact of the path must be readable by the credentials, but the
     * document is not bound to it and can be linked to any resource the credentials can update.
     *
     * **Deprecated:** use the `uploadDocument` operation instead.
     *
     * @param id The resource ID.
     * @param fileContentType Document content type.
     * @param fileName Document name.
     * @param file Document to save.
     * @param contentLength The Content-Length header for the request.
     * @param context The context to associate with this operation.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the response body on successful completion of {@link Mono}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Mono<DocumentReference> uploadBusinessArtifactDocumentAsync(
        UUID id,
        String fileContentType,
        String fileName,
        BinaryData file,
        long contentLength,
        Context context
    ) {
        return uploadBusinessArtifactDocumentWithResponseAsync(id, fileContentType, fileName, file, contentLength, context).flatMap(res ->
            Mono.justOrEmpty(res.getValue())
        );
    }

    /**
     * Upload a temporal document that later on must be linked with a domain resource
     *
     * Upload a temporal document that later on must be linked with a domain resource. It behaves as the
     * `uploadDocument` operation: the business artifact of the path must be readable by the credentials, but the
     * document is not bound to it and can be linked to any resource the credentials can update.
     *
     * **Deprecated:** use the `uploadDocument` operation instead.
     *
     * @param id The resource ID.
     * @param fileContentType Document content type.
     * @param fileName Document name.
     * @param file Document to save.
     * @param contentLength The Content-Length header for the request.
     * @param context The context to associate with this operation.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the response body along with {@link Response}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Response<DocumentReference> uploadBusinessArtifactDocumentWithResponse(
        UUID id,
        String fileContentType,
        String fileName,
        BinaryData file,
        long contentLength,
        Context context
    ) {
        final String accept = "application/json";
        return service.uploadBusinessArtifactDocumentSync(
            this.client.getHost(),
            id,
            fileContentType,
            fileName,
            file,
            contentLength,
            accept,
            context
        );
    }

    /**
     * Upload a temporal document that later on must be linked with a domain resource
     *
     * Upload a temporal document that later on must be linked with a domain resource. It behaves as the
     * `uploadDocument` operation: the business artifact of the path must be readable by the credentials, but the
     * document is not bound to it and can be linked to any resource the credentials can update.
     *
     * **Deprecated:** use the `uploadDocument` operation instead.
     *
     * @param id The resource ID.
     * @param fileContentType Document content type.
     * @param fileName Document name.
     * @param file Document to save.
     * @param contentLength The Content-Length header for the request.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the response.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public DocumentReference uploadBusinessArtifactDocument(
        UUID id,
        String fileContentType,
        String fileName,
        BinaryData file,
        long contentLength
    ) {
        return uploadBusinessArtifactDocumentWithResponse(id, fileContentType, fileName, file, contentLength, Context.NONE).getValue();
    }

    /**
     * Download document
     *
     * Given a document uri download a document.
     *
     * **Deprecated:** use the `downloadDocument` operation instead; it resolves any document the
     * credentials can read without requiring the owning Business Artifact in the path.
     *
     * @param id The resource ID.
     * @param documentUri Document URI to download.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the response body along with {@link Response} on successful completion of {@link Mono}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Mono<Response<BinaryData>> downloadBusinessArtifactDocumentWithResponseAsync(UUID id, String documentUri) {
        return FluxUtil.withContext(context -> downloadBusinessArtifactDocumentWithResponseAsync(id, documentUri, context));
    }

    /**
     * Download document
     *
     * Given a document uri download a document.
     *
     * **Deprecated:** use the `downloadDocument` operation instead; it resolves any document the
     * credentials can read without requiring the owning Business Artifact in the path.
     *
     * @param id The resource ID.
     * @param documentUri Document URI to download.
     * @param context The context to associate with this operation.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the response body along with {@link Response} on successful completion of {@link Mono}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Mono<Response<BinaryData>> downloadBusinessArtifactDocumentWithResponseAsync(UUID id, String documentUri, Context context) {
        final String accept = "application/octet-stream, application/json";
        return service.downloadBusinessArtifactDocument(this.client.getHost(), id, documentUri, accept, context);
    }

    /**
     * Download document
     *
     * Given a document uri download a document.
     *
     * **Deprecated:** use the `downloadDocument` operation instead; it resolves any document the
     * credentials can read without requiring the owning Business Artifact in the path.
     *
     * @param id The resource ID.
     * @param documentUri Document URI to download.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the response body on successful completion of {@link Mono}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Mono<BinaryData> downloadBusinessArtifactDocumentAsync(UUID id, String documentUri) {
        return downloadBusinessArtifactDocumentWithResponseAsync(id, documentUri).flatMap(res -> Mono.justOrEmpty(res.getValue()));
    }

    /**
     * Download document
     *
     * Given a document uri download a document.
     *
     * **Deprecated:** use the `downloadDocument` operation instead; it resolves any document the
     * credentials can read without requiring the owning Business Artifact in the path.
     *
     * @param id The resource ID.
     * @param documentUri Document URI to download.
     * @param context The context to associate with this operation.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the response body on successful completion of {@link Mono}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Mono<BinaryData> downloadBusinessArtifactDocumentAsync(UUID id, String documentUri, Context context) {
        return downloadBusinessArtifactDocumentWithResponseAsync(id, documentUri, context).flatMap(res -> Mono.justOrEmpty(res.getValue()));
    }

    /**
     * Download document
     *
     * Given a document uri download a document.
     *
     * **Deprecated:** use the `downloadDocument` operation instead; it resolves any document the
     * credentials can read without requiring the owning Business Artifact in the path.
     *
     * @param id The resource ID.
     * @param documentUri Document URI to download.
     * @param context The context to associate with this operation.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the response body along with {@link Response}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Response<BinaryData> downloadBusinessArtifactDocumentWithResponse(UUID id, String documentUri, Context context) {
        final String accept = "application/octet-stream, application/json";
        return service.downloadBusinessArtifactDocumentSync(this.client.getHost(), id, documentUri, accept, context);
    }

    /**
     * Download document
     *
     * Given a document uri download a document.
     *
     * **Deprecated:** use the `downloadDocument` operation instead; it resolves any document the
     * credentials can read without requiring the owning Business Artifact in the path.
     *
     * @param id The resource ID.
     * @param documentUri Document URI to download.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the response.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public BinaryData downloadBusinessArtifactDocument(UUID id, String documentUri) {
        return downloadBusinessArtifactDocumentWithResponse(id, documentUri, Context.NONE).getValue();
    }

    /**
     * Create a Business Artifact Feed Item
     *
     * Creates a thread or a message in the activity feed of a Business Artifact Definition, the feed shown next to
     * its list of Business Artifacts. The credentials need to manage the Business Artifact Definition.
     *
     * A message goes to the top level of the feed, or into a thread when `businessArtifactFeedItemThreadId` is set.
     * Only the author of a thread adds messages to it.
     *
     * A thread or a message may have a `status` and a `progress`, to tell how the work it describes goes.
     *
     * If you want the method to be idempotent, please specify the `id` field in the request body.
     *
     * @param businessArtifactFeedItemCreateParams Business Artifact Feed Item to create.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return an item of the activity feed of a Business Artifact Definition along with {@link Response} on successful
     * completion of {@link Mono}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Mono<Response<BusinessArtifactFeedItem>> createBusinessArtifactFeedItemWithResponseAsync(
        BusinessArtifactFeedItemCreateParams businessArtifactFeedItemCreateParams
    ) {
        return FluxUtil.withContext(context ->
            createBusinessArtifactFeedItemWithResponseAsync(businessArtifactFeedItemCreateParams, context)
        );
    }

    /**
     * Create a Business Artifact Feed Item
     *
     * Creates a thread or a message in the activity feed of a Business Artifact Definition, the feed shown next to
     * its list of Business Artifacts. The credentials need to manage the Business Artifact Definition.
     *
     * A message goes to the top level of the feed, or into a thread when `businessArtifactFeedItemThreadId` is set.
     * Only the author of a thread adds messages to it.
     *
     * A thread or a message may have a `status` and a `progress`, to tell how the work it describes goes.
     *
     * If you want the method to be idempotent, please specify the `id` field in the request body.
     *
     * @param businessArtifactFeedItemCreateParams Business Artifact Feed Item to create.
     * @param context The context to associate with this operation.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return an item of the activity feed of a Business Artifact Definition along with {@link Response} on successful
     * completion of {@link Mono}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Mono<Response<BusinessArtifactFeedItem>> createBusinessArtifactFeedItemWithResponseAsync(
        BusinessArtifactFeedItemCreateParams businessArtifactFeedItemCreateParams,
        Context context
    ) {
        final String accept = "application/json";
        return service.createBusinessArtifactFeedItem(this.client.getHost(), businessArtifactFeedItemCreateParams, accept, context);
    }

    /**
     * Create a Business Artifact Feed Item
     *
     * Creates a thread or a message in the activity feed of a Business Artifact Definition, the feed shown next to
     * its list of Business Artifacts. The credentials need to manage the Business Artifact Definition.
     *
     * A message goes to the top level of the feed, or into a thread when `businessArtifactFeedItemThreadId` is set.
     * Only the author of a thread adds messages to it.
     *
     * A thread or a message may have a `status` and a `progress`, to tell how the work it describes goes.
     *
     * If you want the method to be idempotent, please specify the `id` field in the request body.
     *
     * @param businessArtifactFeedItemCreateParams Business Artifact Feed Item to create.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return an item of the activity feed of a Business Artifact Definition on successful completion of {@link Mono}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Mono<BusinessArtifactFeedItem> createBusinessArtifactFeedItemAsync(
        BusinessArtifactFeedItemCreateParams businessArtifactFeedItemCreateParams
    ) {
        return createBusinessArtifactFeedItemWithResponseAsync(businessArtifactFeedItemCreateParams).flatMap(res ->
            Mono.justOrEmpty(res.getValue())
        );
    }

    /**
     * Create a Business Artifact Feed Item
     *
     * Creates a thread or a message in the activity feed of a Business Artifact Definition, the feed shown next to
     * its list of Business Artifacts. The credentials need to manage the Business Artifact Definition.
     *
     * A message goes to the top level of the feed, or into a thread when `businessArtifactFeedItemThreadId` is set.
     * Only the author of a thread adds messages to it.
     *
     * A thread or a message may have a `status` and a `progress`, to tell how the work it describes goes.
     *
     * If you want the method to be idempotent, please specify the `id` field in the request body.
     *
     * @param businessArtifactFeedItemCreateParams Business Artifact Feed Item to create.
     * @param context The context to associate with this operation.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return an item of the activity feed of a Business Artifact Definition on successful completion of {@link Mono}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Mono<BusinessArtifactFeedItem> createBusinessArtifactFeedItemAsync(
        BusinessArtifactFeedItemCreateParams businessArtifactFeedItemCreateParams,
        Context context
    ) {
        return createBusinessArtifactFeedItemWithResponseAsync(businessArtifactFeedItemCreateParams, context).flatMap(res ->
            Mono.justOrEmpty(res.getValue())
        );
    }

    /**
     * Create a Business Artifact Feed Item
     *
     * Creates a thread or a message in the activity feed of a Business Artifact Definition, the feed shown next to
     * its list of Business Artifacts. The credentials need to manage the Business Artifact Definition.
     *
     * A message goes to the top level of the feed, or into a thread when `businessArtifactFeedItemThreadId` is set.
     * Only the author of a thread adds messages to it.
     *
     * A thread or a message may have a `status` and a `progress`, to tell how the work it describes goes.
     *
     * If you want the method to be idempotent, please specify the `id` field in the request body.
     *
     * @param businessArtifactFeedItemCreateParams Business Artifact Feed Item to create.
     * @param context The context to associate with this operation.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return an item of the activity feed of a Business Artifact Definition along with {@link Response}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Response<BusinessArtifactFeedItem> createBusinessArtifactFeedItemWithResponse(
        BusinessArtifactFeedItemCreateParams businessArtifactFeedItemCreateParams,
        Context context
    ) {
        final String accept = "application/json";
        return service.createBusinessArtifactFeedItemSync(this.client.getHost(), businessArtifactFeedItemCreateParams, accept, context);
    }

    /**
     * Create a Business Artifact Feed Item
     *
     * Creates a thread or a message in the activity feed of a Business Artifact Definition, the feed shown next to
     * its list of Business Artifacts. The credentials need to manage the Business Artifact Definition.
     *
     * A message goes to the top level of the feed, or into a thread when `businessArtifactFeedItemThreadId` is set.
     * Only the author of a thread adds messages to it.
     *
     * A thread or a message may have a `status` and a `progress`, to tell how the work it describes goes.
     *
     * If you want the method to be idempotent, please specify the `id` field in the request body.
     *
     * @param businessArtifactFeedItemCreateParams Business Artifact Feed Item to create.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return an item of the activity feed of a Business Artifact Definition.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public BusinessArtifactFeedItem createBusinessArtifactFeedItem(
        BusinessArtifactFeedItemCreateParams businessArtifactFeedItemCreateParams
    ) {
        return createBusinessArtifactFeedItemWithResponse(businessArtifactFeedItemCreateParams, Context.NONE).getValue();
    }

    /**
     * Get a Business Artifact Feed Item by ID
     *
     * Returns the requested Business Artifact Feed Item when has access to do it.
     *
     * @param id The resource ID.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return an item of the activity feed of a Business Artifact Definition along with {@link Response} on successful
     * completion of {@link Mono}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Mono<Response<BusinessArtifactFeedItem>> retrieveBusinessArtifactFeedItemWithResponseAsync(UUID id) {
        return FluxUtil.withContext(context -> retrieveBusinessArtifactFeedItemWithResponseAsync(id, context));
    }

    /**
     * Get a Business Artifact Feed Item by ID
     *
     * Returns the requested Business Artifact Feed Item when has access to do it.
     *
     * @param id The resource ID.
     * @param context The context to associate with this operation.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return an item of the activity feed of a Business Artifact Definition along with {@link Response} on successful
     * completion of {@link Mono}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Mono<Response<BusinessArtifactFeedItem>> retrieveBusinessArtifactFeedItemWithResponseAsync(UUID id, Context context) {
        final String accept = "application/json";
        return service.retrieveBusinessArtifactFeedItem(this.client.getHost(), id, accept, context);
    }

    /**
     * Get a Business Artifact Feed Item by ID
     *
     * Returns the requested Business Artifact Feed Item when has access to do it.
     *
     * @param id The resource ID.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return an item of the activity feed of a Business Artifact Definition on successful completion of {@link Mono}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Mono<BusinessArtifactFeedItem> retrieveBusinessArtifactFeedItemAsync(UUID id) {
        return retrieveBusinessArtifactFeedItemWithResponseAsync(id).flatMap(res -> Mono.justOrEmpty(res.getValue()));
    }

    /**
     * Get a Business Artifact Feed Item by ID
     *
     * Returns the requested Business Artifact Feed Item when has access to do it.
     *
     * @param id The resource ID.
     * @param context The context to associate with this operation.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return an item of the activity feed of a Business Artifact Definition on successful completion of {@link Mono}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Mono<BusinessArtifactFeedItem> retrieveBusinessArtifactFeedItemAsync(UUID id, Context context) {
        return retrieveBusinessArtifactFeedItemWithResponseAsync(id, context).flatMap(res -> Mono.justOrEmpty(res.getValue()));
    }

    /**
     * Get a Business Artifact Feed Item by ID
     *
     * Returns the requested Business Artifact Feed Item when has access to do it.
     *
     * @param id The resource ID.
     * @param context The context to associate with this operation.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return an item of the activity feed of a Business Artifact Definition along with {@link Response}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Response<BusinessArtifactFeedItem> retrieveBusinessArtifactFeedItemWithResponse(UUID id, Context context) {
        final String accept = "application/json";
        return service.retrieveBusinessArtifactFeedItemSync(this.client.getHost(), id, accept, context);
    }

    /**
     * Get a Business Artifact Feed Item by ID
     *
     * Returns the requested Business Artifact Feed Item when has access to do it.
     *
     * @param id The resource ID.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return an item of the activity feed of a Business Artifact Definition.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public BusinessArtifactFeedItem retrieveBusinessArtifactFeedItem(UUID id) {
        return retrieveBusinessArtifactFeedItemWithResponse(id, Context.NONE).getValue();
    }

    /**
     * Update a Business Artifact Feed Item
     *
     * Replaces what can change of an existing Business Artifact Feed Item: its content, status and progress. It never
     * creates an item. Only its author updates it.
     *
     * An item in a terminal status (`COMPLETED`, `FAILED`, `CANCELED`) is closed, and so are the messages of a closed
     * thread: an update that leaves it as it is succeeds, so a retried call is harmless, and any other change is
     * rejected with a conflict. The status of an item cannot be removed once set.
     *
     * @param id The resource ID.
     * @param businessArtifactFeedItemUpdateParams Params used to update the Business Artifact Feed Item.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return an item of the activity feed of a Business Artifact Definition along with {@link Response} on successful
     * completion of {@link Mono}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Mono<Response<BusinessArtifactFeedItem>> updateBusinessArtifactFeedItemWithResponseAsync(
        UUID id,
        BusinessArtifactFeedItemUpdateParams businessArtifactFeedItemUpdateParams
    ) {
        return FluxUtil.withContext(context ->
            updateBusinessArtifactFeedItemWithResponseAsync(id, businessArtifactFeedItemUpdateParams, context)
        );
    }

    /**
     * Update a Business Artifact Feed Item
     *
     * Replaces what can change of an existing Business Artifact Feed Item: its content, status and progress. It never
     * creates an item. Only its author updates it.
     *
     * An item in a terminal status (`COMPLETED`, `FAILED`, `CANCELED`) is closed, and so are the messages of a closed
     * thread: an update that leaves it as it is succeeds, so a retried call is harmless, and any other change is
     * rejected with a conflict. The status of an item cannot be removed once set.
     *
     * @param id The resource ID.
     * @param businessArtifactFeedItemUpdateParams Params used to update the Business Artifact Feed Item.
     * @param context The context to associate with this operation.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return an item of the activity feed of a Business Artifact Definition along with {@link Response} on successful
     * completion of {@link Mono}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Mono<Response<BusinessArtifactFeedItem>> updateBusinessArtifactFeedItemWithResponseAsync(
        UUID id,
        BusinessArtifactFeedItemUpdateParams businessArtifactFeedItemUpdateParams,
        Context context
    ) {
        final String accept = "application/json";
        return service.updateBusinessArtifactFeedItem(this.client.getHost(), id, businessArtifactFeedItemUpdateParams, accept, context);
    }

    /**
     * Update a Business Artifact Feed Item
     *
     * Replaces what can change of an existing Business Artifact Feed Item: its content, status and progress. It never
     * creates an item. Only its author updates it.
     *
     * An item in a terminal status (`COMPLETED`, `FAILED`, `CANCELED`) is closed, and so are the messages of a closed
     * thread: an update that leaves it as it is succeeds, so a retried call is harmless, and any other change is
     * rejected with a conflict. The status of an item cannot be removed once set.
     *
     * @param id The resource ID.
     * @param businessArtifactFeedItemUpdateParams Params used to update the Business Artifact Feed Item.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return an item of the activity feed of a Business Artifact Definition on successful completion of {@link Mono}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Mono<BusinessArtifactFeedItem> updateBusinessArtifactFeedItemAsync(
        UUID id,
        BusinessArtifactFeedItemUpdateParams businessArtifactFeedItemUpdateParams
    ) {
        return updateBusinessArtifactFeedItemWithResponseAsync(id, businessArtifactFeedItemUpdateParams).flatMap(res ->
            Mono.justOrEmpty(res.getValue())
        );
    }

    /**
     * Update a Business Artifact Feed Item
     *
     * Replaces what can change of an existing Business Artifact Feed Item: its content, status and progress. It never
     * creates an item. Only its author updates it.
     *
     * An item in a terminal status (`COMPLETED`, `FAILED`, `CANCELED`) is closed, and so are the messages of a closed
     * thread: an update that leaves it as it is succeeds, so a retried call is harmless, and any other change is
     * rejected with a conflict. The status of an item cannot be removed once set.
     *
     * @param id The resource ID.
     * @param businessArtifactFeedItemUpdateParams Params used to update the Business Artifact Feed Item.
     * @param context The context to associate with this operation.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return an item of the activity feed of a Business Artifact Definition on successful completion of {@link Mono}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Mono<BusinessArtifactFeedItem> updateBusinessArtifactFeedItemAsync(
        UUID id,
        BusinessArtifactFeedItemUpdateParams businessArtifactFeedItemUpdateParams,
        Context context
    ) {
        return updateBusinessArtifactFeedItemWithResponseAsync(id, businessArtifactFeedItemUpdateParams, context).flatMap(res ->
            Mono.justOrEmpty(res.getValue())
        );
    }

    /**
     * Update a Business Artifact Feed Item
     *
     * Replaces what can change of an existing Business Artifact Feed Item: its content, status and progress. It never
     * creates an item. Only its author updates it.
     *
     * An item in a terminal status (`COMPLETED`, `FAILED`, `CANCELED`) is closed, and so are the messages of a closed
     * thread: an update that leaves it as it is succeeds, so a retried call is harmless, and any other change is
     * rejected with a conflict. The status of an item cannot be removed once set.
     *
     * @param id The resource ID.
     * @param businessArtifactFeedItemUpdateParams Params used to update the Business Artifact Feed Item.
     * @param context The context to associate with this operation.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return an item of the activity feed of a Business Artifact Definition along with {@link Response}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Response<BusinessArtifactFeedItem> updateBusinessArtifactFeedItemWithResponse(
        UUID id,
        BusinessArtifactFeedItemUpdateParams businessArtifactFeedItemUpdateParams,
        Context context
    ) {
        final String accept = "application/json";
        return service.updateBusinessArtifactFeedItemSync(this.client.getHost(), id, businessArtifactFeedItemUpdateParams, accept, context);
    }

    /**
     * Update a Business Artifact Feed Item
     *
     * Replaces what can change of an existing Business Artifact Feed Item: its content, status and progress. It never
     * creates an item. Only its author updates it.
     *
     * An item in a terminal status (`COMPLETED`, `FAILED`, `CANCELED`) is closed, and so are the messages of a closed
     * thread: an update that leaves it as it is succeeds, so a retried call is harmless, and any other change is
     * rejected with a conflict. The status of an item cannot be removed once set.
     *
     * @param id The resource ID.
     * @param businessArtifactFeedItemUpdateParams Params used to update the Business Artifact Feed Item.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return an item of the activity feed of a Business Artifact Definition.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public BusinessArtifactFeedItem updateBusinessArtifactFeedItem(
        UUID id,
        BusinessArtifactFeedItemUpdateParams businessArtifactFeedItemUpdateParams
    ) {
        return updateBusinessArtifactFeedItemWithResponse(id, businessArtifactFeedItemUpdateParams, Context.NONE).getValue();
    }
}
