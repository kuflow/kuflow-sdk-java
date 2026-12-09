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

import com.azure.core.annotation.ReturnType;
import com.azure.core.annotation.ServiceMethod;
import com.azure.core.http.rest.Response;
import com.azure.core.util.BinaryData;
import com.azure.core.util.Context;
import com.kuflow.rest.implementation.BusinessArtifactOperationsImpl;
import com.kuflow.rest.implementation.KuFlowClientImpl;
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
import com.kuflow.rest.model.BusinessArtifactFindOptions;
import com.kuflow.rest.model.BusinessArtifactPage;
import com.kuflow.rest.model.DefaultErrorException;
import com.kuflow.rest.model.DeletedQueryParam;
import com.kuflow.rest.model.Document;
import com.kuflow.rest.model.DocumentReference;
import com.kuflow.rest.model.JsonPatchOperation;
import com.kuflow.rest.util.Validation;
import java.util.List;
import java.util.UUID;

/** An instance of this class provides access to all the operations defined in BusinessArtifactOperations. */
public class BusinessArtifactOperations {

    /** The service. */
    private final BusinessArtifactOperationsImpl service;

    /**
     * Initializes an instance of BusinessArtifactOperations.
     *
     * @param client the instance of the service client containing this operation class.
     */
    public BusinessArtifactOperations(KuFlowClientImpl client) {
        this.service = client.getBusinessArtifactOperations();
    }

    /**
     * Find all accessible Business Artifacts
     * <p>
     * List all the Business Artifacts that have been created and the credentials has access.
     * <p>
     * Available sort query values: id, createdAt, lastModifiedAt.
     *
     * @param options The options parameters.
     * @param context The context to associate with this operation.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the response body along with {@link Response}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Response<BusinessArtifactPage> findBusinessArtifactsWithResponse(BusinessArtifactFindOptions options, Context context) {
        options = options != null ? options : new BusinessArtifactFindOptions();

        Integer size = options.getSize();
        Integer page = options.getPage();
        List<String> sort = !options.getSorts().isEmpty() ? options.getSorts() : null;
        List<UUID> tenantId = !options.getTenantIds().isEmpty() ? options.getTenantIds() : null;
        List<String> applicationCode = !options.getApplicationCodes().isEmpty() ? options.getApplicationCodes() : null;
        List<UUID> businessArtifactDefinitionId = !options.getBusinessArtifactDefinitionIds().isEmpty()
            ? options.getBusinessArtifactDefinitionIds()
            : null;
        List<String> businessArtifactDefinitionCode = !options.getBusinessArtifactDefinitionCodes().isEmpty()
            ? options.getBusinessArtifactDefinitionCodes()
            : null;
        List<String> value = !options.getValues().isEmpty() ? options.getValues() : null;
        DeletedQueryParam deleted = options.getDeleted();

        return this.service.findBusinessArtifactsWithResponse(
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
        );
    }

    /**
     * Find all accessible Business Artifacts
     * <p>
     * List all the Business Artifacts that have been created and the credentials has access.
     * <p>
     * Available sort query values: id, createdAt, lastModifiedAt.
     *
     * @param options The options parameters.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the response body.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public BusinessArtifactPage findBusinessArtifacts(BusinessArtifactFindOptions options) {
        return this.findBusinessArtifactsWithResponse(options, Context.NONE).getValue();
    }

    /**
     * Find all accessible Business Artifacts
     * <p>
     * List all the Business Artifacts that have been created and the credentials has access.
     * <p>
     * Available sort query values: id, createdAt, lastModifiedAt.
     *
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the response body.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public BusinessArtifactPage findBusinessArtifacts() {
        return this.findBusinessArtifactsWithResponse(null, Context.NONE).getValue();
    }

    /**
     * Create a new Business Artifact
     * <p>
     * Creates a Business Artifact.
     * <p>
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
        return this.service.createBusinessArtifactWithResponse(businessArtifactCreateParams, context);
    }

    /**
     * Create a new Business Artifact
     * <p>
     * Creates a Business Artifact.
     * <p>
     * If you want the method to be idempotent, please specify the `id` field in the request body.
     *
     * @param businessArtifactCreateParams Business Artifact to create.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the response body.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public BusinessArtifact createBusinessArtifact(BusinessArtifactCreateParams businessArtifactCreateParams) {
        return this.createBusinessArtifactWithResponse(businessArtifactCreateParams, Context.NONE).getValue();
    }

    /**
     * Get a Business Artifact by ID
     * <p>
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
        return this.service.retrieveBusinessArtifactWithResponse(id, context);
    }

    /**
     * Get a Business Artifact by ID
     * <p>
     * Returns the requested Business Artifact when has access to do it.
     *
     * @param id The resource ID.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the response body.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public BusinessArtifact retrieveBusinessArtifact(UUID id) {
        return this.retrieveBusinessArtifactWithResponse(id, Context.NONE).getValue();
    }

    /**
     * Delete a Business Artifact by ID
     * <p>
     * Deletes the requested Business Artifact.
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
        return this.service.deleteBusinessArtifactWithResponse(id, context);
    }

    /**
     * Delete a Business Artifact by ID
     * <p>
     * Deletes the requested Business Artifact.
     *
     * @param id The resource ID.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public void deleteBusinessArtifact(UUID id) {
        this.deleteBusinessArtifactWithResponse(id, Context.NONE);
    }

    /**
     * Restore a deleted Business Artifact by ID
     * <p>
     * Restore a previously deleted Business Artifact, the undo of the delete operation. If the Business Artifact
     * is not deleted, no action is taken.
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
        return this.service.restoreBusinessArtifactWithResponse(id, context);
    }

    /**
     * Restore a deleted Business Artifact by ID
     * <p>
     * Restore a previously deleted Business Artifact, the undo of the delete operation. If the Business Artifact
     * is not deleted, no action is taken.
     *
     * @param id The resource ID.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the response body.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public BusinessArtifact restoreBusinessArtifact(UUID id) {
        return this.restoreBusinessArtifactWithResponse(id, Context.NONE).getValue();
    }

    /**
     * Save JSON data
     * <p>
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
        return this.service.updateBusinessArtifactDataWithResponse(id, businessArtifactDataUpdateParams, context);
    }

    /**
     * Save JSON data
     * <p>
     * Allow to save a JSON data validating that the data follow the related schema. If the data is invalid, then
     * the json is marked as invalid.
     *
     * @param id The resource ID.
     * @param businessArtifactDataUpdateParams Params used to update the JSON value.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the response body.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public BusinessArtifact updateBusinessArtifactData(UUID id, BusinessArtifactDataUpdateParams businessArtifactDataUpdateParams) {
        return this.updateBusinessArtifactDataWithResponse(id, businessArtifactDataUpdateParams, Context.NONE).getValue();
    }

    /**
     * Patch JSON data
     * <p>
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
        return this.service.patchBusinessArtifactDataWithResponse(id, jsonPatch, context);
    }

    /**
     * Patch JSON data
     * <p>
     * Allow to patch a JSON data validating that the data follow the related schema. If the data is invalid, then
     * the json is marked as invalid.
     *
     * @param id The resource ID.
     * @param jsonPatch Params to save the JSON value.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the response body.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public BusinessArtifact patchBusinessArtifactData(UUID id, List<JsonPatchOperation> jsonPatch) {
        return this.patchBusinessArtifactDataWithResponse(id, jsonPatch, Context.NONE).getValue();
    }

    /**
     * Upload a temporal document
     *
     * <p>Upload a temporal document that later on must be linked with a domain resource. It behaves as
     * {@link DocumentOperations#uploadDocument(Document)}: the business artifact of the path must be readable by the
     * credentials, but the document is not bound to it and can be linked to any resource the credentials can update.
     *
     * @param id The resource ID.
     * @param document Document to upload.
     * @param context The context to associate with this operation.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the response body along with {@link Response}.
     * @deprecated Use {@link DocumentOperations#uploadDocument(Document)} instead.
     */
    @Deprecated
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Response<DocumentReference> uploadBusinessArtifactDocumentWithResponse(UUID id, Document document, Context context) {
        Validation.checkDocument(document);

        String fileContentType = document.getContentType();
        String fileName = document.getFileName();
        BinaryData file = document.getFileContent();
        long contentLength = file.getLength();

        return this.service.uploadBusinessArtifactDocumentWithResponse(id, fileContentType, fileName, file, contentLength, context);
    }

    /**
     * Upload a temporal document
     *
     * <p>Upload a temporal document that later on must be linked with a domain resource. It behaves as
     * {@link DocumentOperations#uploadDocument(Document)}: the business artifact of the path must be readable by the
     * credentials, but the document is not bound to it and can be linked to any resource the credentials can update.
     *
     * @param id The resource ID.
     * @param document Document to upload.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the response.
     * @deprecated Use {@link DocumentOperations#uploadDocument(Document)} instead.
     */
    @Deprecated
    @ServiceMethod(returns = ReturnType.SINGLE)
    public DocumentReference uploadBusinessArtifactDocument(UUID id, Document document) {
        return this.uploadBusinessArtifactDocumentWithResponse(id, document, Context.NONE).getValue();
    }

    /**
     * Download document
     * <p>
     * Given a document uri, download a document from a business artifact.
     * <p>
     * A {@code kuflow-file:} reference with {@code deleted-at} points to a document whose content was deleted by the
     * document retention of its process definition: it is rejected without calling the API, which would answer
     * {@code 404}.
     *
     * @param id The resource ID.
     * @param documentUri Document URI to download.
     * @param context The context to associate with this operation.
     * @throws IllegalArgumentException thrown if parameters fail the validation, or if the document reference says that
     * its content was deleted by the document retention.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the response body along with {@link Response}.
     * @deprecated Use {@link DocumentOperations#downloadDocument(String)} instead; it resolves any document the
     * credentials can read without requiring the owning business artifact.
     */
    @Deprecated
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Response<BinaryData> downloadBusinessArtifactDocumentWithResponse(UUID id, String documentUri, Context context) {
        Validation.checkDocumentNotDeleted(documentUri);

        return this.service.downloadBusinessArtifactDocumentWithResponse(id, documentUri, context);
    }

    /**
     * Download document
     * <p>
     * Given a document uri, download a document from a business artifact.
     * <p>
     * A {@code kuflow-file:} reference with {@code deleted-at} points to a document whose content was deleted by the
     * document retention of its process definition: it is rejected without calling the API, which would answer
     * {@code 404}.
     *
     * @param id The resource ID.
     * @param documentUri Document URI to download.
     * @throws IllegalArgumentException thrown if parameters fail the validation, or if the document reference says that
     * its content was deleted by the document retention.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the response.
     * @deprecated Use {@link DocumentOperations#downloadDocument(String)} instead; it resolves any document the
     * credentials can read without requiring the owning business artifact.
     */
    @Deprecated
    @ServiceMethod(returns = ReturnType.SINGLE)
    public BinaryData downloadBusinessArtifactDocument(UUID id, String documentUri) {
        return this.downloadBusinessArtifactDocumentWithResponse(id, documentUri, Context.NONE).getValue();
    }

    /**
     * Create a Business Artifact Action.
     * <p>
     * Triggers an action defined in the Business Artifact definition. Asynchronous actions
     * (e.g. {@code START_WORKFLOW}, {@code DOWNLOADABLE}) return immediately with status {@code REQUESTED};
     * synchronous ones complete with status {@code COMPLETED}. Use {@code retrieveBusinessArtifactAction}
     * to track progress.
     *
     * @param id The Business Artifact ID.
     * @param businessArtifactActionCreateParams Action create parameters.
     * @param context The context to associate with this operation.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the response body along with {@link Response}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Response<BusinessArtifactAction> createBusinessArtifactActionWithResponse(
        UUID id,
        BusinessArtifactActionCreateParams businessArtifactActionCreateParams,
        Context context
    ) {
        return this.service.createBusinessArtifactActionWithResponse(id, businessArtifactActionCreateParams, context);
    }

    /**
     * Create a Business Artifact Action.
     *
     * @param id The Business Artifact ID.
     * @param businessArtifactActionCreateParams Action create parameters.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the response body.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public BusinessArtifactAction createBusinessArtifactAction(
        UUID id,
        BusinessArtifactActionCreateParams businessArtifactActionCreateParams
    ) {
        return this.createBusinessArtifactActionWithResponse(id, businessArtifactActionCreateParams, Context.NONE).getValue();
    }

    /**
     * Retrieve a Business Artifact Action.
     *
     * @param id The Business Artifact ID.
     * @param actionId The Action ID.
     * @param context The context to associate with this operation.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the response body along with {@link Response}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Response<BusinessArtifactAction> retrieveBusinessArtifactActionWithResponse(UUID id, UUID actionId, Context context) {
        return this.service.retrieveBusinessArtifactActionWithResponse(id, actionId, context);
    }

    /**
     * Retrieve a Business Artifact Action.
     *
     * @param id The Business Artifact ID.
     * @param actionId The Action ID.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the response body.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public BusinessArtifactAction retrieveBusinessArtifactAction(UUID id, UUID actionId) {
        return this.retrieveBusinessArtifactActionWithResponse(id, actionId, Context.NONE).getValue();
    }

    /**
     * Cancel a Business Artifact Action.
     * <p>
     * Cancels asynchronous actions in {@code REQUESTED} state. Terminal-state actions are returned unchanged.
     *
     * @param id The Business Artifact ID.
     * @param actionId The Action ID.
     * @param context The context to associate with this operation.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the response body along with {@link Response}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Response<BusinessArtifactAction> cancelBusinessArtifactActionWithResponse(UUID id, UUID actionId, Context context) {
        return this.service.cancelBusinessArtifactActionWithResponse(id, actionId, context);
    }

    /**
     * Cancel a Business Artifact Action.
     *
     * @param id The Business Artifact ID.
     * @param actionId The Action ID.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the response body.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public BusinessArtifactAction cancelBusinessArtifactAction(UUID id, UUID actionId) {
        return this.cancelBusinessArtifactActionWithResponse(id, actionId, Context.NONE).getValue();
    }

    /**
     * Prepare the value that a {@code CREATE_BUSINESS_ARTIFACT} action would produce.
     * <p>
     * Computes the pre-filled artifact value without persisting any state, so it can be reviewed
     * or edited before the actual action is executed.
     *
     * @param id The Business Artifact ID.
     * @param businessArtifactActionCreateArtifactPrepareParams Identifier of the action definition to prepare.
     * @param context The context to associate with this operation.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the response body along with {@link Response}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Response<BusinessArtifactActionCreateArtifactPrepare> prepareBusinessArtifactActionCreateArtifactWithResponse(
        UUID id,
        BusinessArtifactActionCreateArtifactPrepareParams businessArtifactActionCreateArtifactPrepareParams,
        Context context
    ) {
        return this.service.prepareBusinessArtifactActionCreateArtifactWithResponse(
            id,
            businessArtifactActionCreateArtifactPrepareParams,
            context
        );
    }

    /**
     * Prepare the value that a {@code CREATE_BUSINESS_ARTIFACT} action would produce.
     *
     * @param id The Business Artifact ID.
     * @param businessArtifactActionCreateArtifactPrepareParams Identifier of the action definition to prepare.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the response body.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public BusinessArtifactActionCreateArtifactPrepare prepareBusinessArtifactActionCreateArtifact(
        UUID id,
        BusinessArtifactActionCreateArtifactPrepareParams businessArtifactActionCreateArtifactPrepareParams
    ) {
        return this.prepareBusinessArtifactActionCreateArtifactWithResponse(
            id,
            businessArtifactActionCreateArtifactPrepareParams,
            Context.NONE
        ).getValue();
    }

    /**
     * Prepare the metadata that a {@code START_PROCESS} action would apply.
     * <p>
     * Computes the pre-filled metadata of the process the action would create, without persisting
     * any state, so it can be reviewed or edited before the actual action is executed.
     *
     * @param id The Business Artifact ID.
     * @param businessArtifactActionStartProcessPrepareParams Identifier of the action definition to prepare.
     * @param context The context to associate with this operation.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the response body along with {@link Response}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Response<BusinessArtifactActionStartProcessPrepare> prepareBusinessArtifactActionStartProcessWithResponse(
        UUID id,
        BusinessArtifactActionStartProcessPrepareParams businessArtifactActionStartProcessPrepareParams,
        Context context
    ) {
        return this.service.prepareBusinessArtifactActionStartProcessWithResponse(
            id,
            businessArtifactActionStartProcessPrepareParams,
            context
        );
    }

    /**
     * Prepare the metadata that a {@code START_PROCESS} action would apply.
     *
     * @param id The Business Artifact ID.
     * @param businessArtifactActionStartProcessPrepareParams Identifier of the action definition to prepare.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the response body.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public BusinessArtifactActionStartProcessPrepare prepareBusinessArtifactActionStartProcess(
        UUID id,
        BusinessArtifactActionStartProcessPrepareParams businessArtifactActionStartProcessPrepareParams
    ) {
        return this.prepareBusinessArtifactActionStartProcessWithResponse(
            id,
            businessArtifactActionStartProcessPrepareParams,
            Context.NONE
        ).getValue();
    }

    /**
     * Create a Business Artifact Feed Item
     * <p>
     * Creates a thread or a message in the activity feed of a Business Artifact Definition, the feed shown next to
     * its list of Business Artifacts. The credentials need to manage the Business Artifact Definition.
     * <p>
     * A message goes to the top level of the feed, or into a thread when {@code businessArtifactFeedItemThreadId} is
     * set. Only the author of a thread adds messages to it.
     * <p>
     * If you want the method to be idempotent, please specify the `id` field in the request body.
     *
     * @param businessArtifactFeedItemCreateParams Business Artifact Feed Item to create.
     * @param context The context to associate with this operation.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the response body along with {@link Response}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Response<BusinessArtifactFeedItem> createBusinessArtifactFeedItemWithResponse(
        BusinessArtifactFeedItemCreateParams businessArtifactFeedItemCreateParams,
        Context context
    ) {
        return this.service.createBusinessArtifactFeedItemWithResponse(businessArtifactFeedItemCreateParams, context);
    }

    /**
     * Create a Business Artifact Feed Item
     * <p>
     * Creates a thread or a message in the activity feed of a Business Artifact Definition, the feed shown next to
     * its list of Business Artifacts. The credentials need to manage the Business Artifact Definition.
     * <p>
     * A message goes to the top level of the feed, or into a thread when {@code businessArtifactFeedItemThreadId} is
     * set. Only the author of a thread adds messages to it.
     * <p>
     * If you want the method to be idempotent, please specify the `id` field in the request body.
     *
     * @param businessArtifactFeedItemCreateParams Business Artifact Feed Item to create.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the response body.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public BusinessArtifactFeedItem createBusinessArtifactFeedItem(
        BusinessArtifactFeedItemCreateParams businessArtifactFeedItemCreateParams
    ) {
        return this.createBusinessArtifactFeedItemWithResponse(businessArtifactFeedItemCreateParams, Context.NONE).getValue();
    }

    /**
     * Get a Business Artifact Feed Item by ID
     * <p>
     * Returns the requested Business Artifact Feed Item when has access to do it.
     *
     * @param id The resource ID.
     * @param context The context to associate with this operation.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the response body along with {@link Response}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Response<BusinessArtifactFeedItem> retrieveBusinessArtifactFeedItemWithResponse(UUID id, Context context) {
        return this.service.retrieveBusinessArtifactFeedItemWithResponse(id, context);
    }

    /**
     * Get a Business Artifact Feed Item by ID
     * <p>
     * Returns the requested Business Artifact Feed Item when has access to do it.
     *
     * @param id The resource ID.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the response body.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public BusinessArtifactFeedItem retrieveBusinessArtifactFeedItem(UUID id) {
        return this.retrieveBusinessArtifactFeedItemWithResponse(id, Context.NONE).getValue();
    }

    /**
     * Update a Business Artifact Feed Item
     * <p>
     * Replaces what can change of an existing Business Artifact Feed Item: its content, status and progress. It never
     * creates an item. Only its author updates it.
     * <p>
     * An item in a terminal status ({@code COMPLETED}, {@code FAILED}, {@code CANCELED}) is closed, and so are the
     * messages of a closed thread: an update that leaves it as it is succeeds, so a retried call is harmless, and any
     * other change is rejected with a conflict. The status of an item cannot be removed once set.
     *
     * @param id The resource ID.
     * @param businessArtifactFeedItemUpdateParams Params used to update the Business Artifact Feed Item.
     * @param context The context to associate with this operation.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the response body along with {@link Response}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Response<BusinessArtifactFeedItem> updateBusinessArtifactFeedItemWithResponse(
        UUID id,
        BusinessArtifactFeedItemUpdateParams businessArtifactFeedItemUpdateParams,
        Context context
    ) {
        return this.service.updateBusinessArtifactFeedItemWithResponse(id, businessArtifactFeedItemUpdateParams, context);
    }

    /**
     * Update a Business Artifact Feed Item
     * <p>
     * Replaces what can change of an existing Business Artifact Feed Item: its content, status and progress. It never
     * creates an item. Only its author updates it.
     * <p>
     * An item in a terminal status ({@code COMPLETED}, {@code FAILED}, {@code CANCELED}) is closed, and so are the
     * messages of a closed thread: an update that leaves it as it is succeeds, so a retried call is harmless, and any
     * other change is rejected with a conflict. The status of an item cannot be removed once set.
     *
     * @param id The resource ID.
     * @param businessArtifactFeedItemUpdateParams Params used to update the Business Artifact Feed Item.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the response body.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public BusinessArtifactFeedItem updateBusinessArtifactFeedItem(
        UUID id,
        BusinessArtifactFeedItemUpdateParams businessArtifactFeedItemUpdateParams
    ) {
        return this.updateBusinessArtifactFeedItemWithResponse(id, businessArtifactFeedItemUpdateParams, Context.NONE).getValue();
    }
}
