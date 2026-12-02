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
import com.kuflow.rest.implementation.KuFlowClientImpl;
import com.kuflow.rest.implementation.ProcessOperationsImpl;
import com.kuflow.rest.model.DefaultErrorException;
import com.kuflow.rest.model.DeletedQueryParam;
import com.kuflow.rest.model.Document;
import com.kuflow.rest.model.DocumentReference;
import com.kuflow.rest.model.JsonPatchOperation;
import com.kuflow.rest.model.Process;
import com.kuflow.rest.model.ProcessAction;
import com.kuflow.rest.model.ProcessActionCreateParams;
import com.kuflow.rest.model.ProcessChangeInitiatorParams;
import com.kuflow.rest.model.ProcessCreateParams;
import com.kuflow.rest.model.ProcessEntityUpdateParams;
import com.kuflow.rest.model.ProcessFindOptions;
import com.kuflow.rest.model.ProcessMetadataUpdateParams;
import com.kuflow.rest.model.ProcessPage;
import com.kuflow.rest.model.ProcessState;
import com.kuflow.rest.util.Validation;
import java.util.List;
import java.util.UUID;

/** An instance of this class provides access to all the operations defined in ProcessOperations. */
public class ProcessOperations {

    /** The service. */
    private final ProcessOperationsImpl service;

    /**
     * Initializes an instance of ProcessOperationsImpl.
     *
     * @param client the instance of the service client containing this operation class.
     */
    public ProcessOperations(KuFlowClientImpl client) {
        this.service = client.getProcessOperations();
    }

    /**
     * Find all accessible Processes
     *
     * <p>List all the Processes that have been created and the credentials has access.
     *
     * <p>Available sort query values: id, createdAt, lastModifiedAt.
     *
     * @param options The options parameters.
     * @param context The context to associate with this operation.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the response body along with {@link Response}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Response<ProcessPage> findProcessesWithResponse(ProcessFindOptions options, Context context) {
        options = options != null ? options : new ProcessFindOptions();

        Integer size = options.getSize();
        Integer page = options.getPage();
        List<String> sort = !options.getSorts().isEmpty() ? options.getSorts() : null;
        List<UUID> tenantId = !options.getTenantIds().isEmpty() ? options.getTenantIds() : null;
        List<UUID> processDefinitionId = !options.getProcessDefinitionIds().isEmpty() ? options.getProcessDefinitionIds() : null;
        List<String> processDefinitionCode = !options.getProcessDefinitionCodes().isEmpty() ? options.getProcessDefinitionCodes() : null;
        List<ProcessState> state = !options.getStates().isEmpty() ? options.getStates() : null;
        List<UUID> initiatorId = !options.getInitiatorIds().isEmpty() ? options.getInitiatorIds() : null;
        List<String> initiatorEmail = !options.getInitiatorEmails().isEmpty() ? options.getInitiatorEmails() : null;
        List<String> metadata = !options.getMetadata().isEmpty() ? options.getMetadata() : null;
        DeletedQueryParam deleted = options.getDeleted();

        return this.service.findProcessesWithResponse(
            size,
            page,
            sort,
            tenantId,
            processDefinitionId,
            processDefinitionCode,
            state,
            initiatorId,
            initiatorEmail,
            metadata,
            deleted,
            context
        );
    }

    /**
     * Find all accessible Processes
     *
     * <p>List all the Processes that have been created and the credentials has access.
     *
     * <p>Available sort query values: id, createdAt, lastModifiedAt.
     *
     * @param options The options parameters.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the response.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public ProcessPage findProcesses(ProcessFindOptions options) {
        return this.findProcessesWithResponse(options, Context.NONE).getValue();
    }

    /**
     * Find all accessible Processes
     *
     * <p>List all the Processes that have been created and the credentials has access.
     *
     * <p>Available sort query values: id, createdAt, lastModifiedAt.
     *
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the response.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public ProcessPage findProcesses() {
        return this.findProcessesWithResponse(null, Context.NONE).getValue();
    }

    /**
     * Create a new process
     * <p>
     * Creates a process. This option has direct correspondence to the action of starting a process in the Kuflow GUI.
     * <p>
     * If you want the method to be idempotent, please specify the `id` field in the request body.
     *
     * @param processCreateParams Process to create.
     * @param context The context to associate with this operation.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the response body along with {@link Response}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Response<Process> createProcessWithResponse(ProcessCreateParams processCreateParams, Context context) {
        return this.service.createProcessWithResponse(processCreateParams, context);
    }

    /**
     * Create a new process
     * <p>
     * Creates a process. This option has direct correspondence to the action of starting a process in the Kuflow GUI.
     * <p>
     * If you want the method to be idempotent, please specify the `id` field in the request body.
     *
     * @param processCreateParams Process to create.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the response.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Process createProcess(ProcessCreateParams processCreateParams) {
        return this.createProcessWithResponse(processCreateParams, Context.NONE).getValue();
    }

    /**
     * Get a Process by ID
     *
     * <p>Returns the requested Process when has access to do it.
     *
     * @param id The resource ID.
     * @param context The context to associate with this operation.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the response body along with {@link Response}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Response<Process> retrieveProcessWithResponse(UUID id, Context context) {
        return this.service.retrieveProcessWithResponse(id, context);
    }

    /**
     * Get a Process by ID
     *
     * <p>Returns the requested Process when has access to do it.
     *
     * @param id The resource ID.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the response.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Process retrieveProcess(UUID id) {
        return this.retrieveProcessWithResponse(id, Context.NONE).getValue();
    }

    /**
     * Delete a Process by ID
     * <p>
     * Deletes the requested Process, and its Process Items with it. Only a finished Process ({@code COMPLETED} or
     * {@code CANCELLED}) with nothing in progress, neither tasks still to be done nor workflows of its actions still
     * running, can be deleted; otherwise it answers conflict. The deletion is soft: the Process is still returned by id
     * and with {@code deleted=INCLUDE|ONLY}, with its {@code deletedAt} and {@code deletedBy} fields set, but it cannot be
     * restored. Deleting a Process that is already deleted does nothing.
     *
     * @param id The resource ID.
     * @param context The context to associate with this operation.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the {@link Response}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Response<Void> deleteProcessWithResponse(UUID id, Context context) {
        return this.service.deleteProcessWithResponse(id, context);
    }

    /**
     * Delete a Process by ID
     * <p>
     * Deletes the requested Process, and its Process Items with it. Only a finished Process ({@code COMPLETED} or
     * {@code CANCELLED}) with nothing in progress, neither tasks still to be done nor workflows of its actions still
     * running, can be deleted; otherwise it answers conflict. The deletion is soft: the Process is still returned by id
     * and with {@code deleted=INCLUDE|ONLY}, with its {@code deletedAt} and {@code deletedBy} fields set, but it cannot be
     * restored. Deleting a Process that is already deleted does nothing.
     *
     * @param id The resource ID.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public void deleteProcess(UUID id) {
        this.deleteProcessWithResponse(id, Context.NONE);
    }

    /**
     * Create a Process Action.
     * <p>
     * Invokes an action on the process. Asynchronous action types ({@code START_WORKFLOW}, {@code DOWNLOADABLE})
     * return {@code status=REQUESTED}; poll {@code retrieveProcessAction} to track progress. The remaining types
     * complete synchronously.
     *
     * @param id The Process ID.
     * @param processActionCreateParams Action create parameters.
     * @param context The context to associate with this operation.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the response body along with {@link Response}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Response<ProcessAction> createProcessActionWithResponse(
        UUID id,
        ProcessActionCreateParams processActionCreateParams,
        Context context
    ) {
        return this.service.createProcessActionWithResponse(id, processActionCreateParams, context);
    }

    /**
     * Create a Process Action.
     *
     * @param id The Process ID.
     * @param processActionCreateParams Action create parameters.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the response body.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public ProcessAction createProcessAction(UUID id, ProcessActionCreateParams processActionCreateParams) {
        return this.createProcessActionWithResponse(id, processActionCreateParams, Context.NONE).getValue();
    }

    /**
     * Retrieve a Process Action.
     *
     * @param id The Process ID.
     * @param actionId The Action ID.
     * @param context The context to associate with this operation.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the response body along with {@link Response}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Response<ProcessAction> retrieveProcessActionWithResponse(UUID id, UUID actionId, Context context) {
        return this.service.retrieveProcessActionWithResponse(id, actionId, context);
    }

    /**
     * Retrieve a Process Action.
     *
     * @param id The Process ID.
     * @param actionId The Action ID.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the response body.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public ProcessAction retrieveProcessAction(UUID id, UUID actionId) {
        return this.retrieveProcessActionWithResponse(id, actionId, Context.NONE).getValue();
    }

    /**
     * Cancel a Process Action.
     * <p>
     * Cancels asynchronous actions in {@code REQUESTED} state. Terminal-state actions are returned unchanged.
     *
     * @param id The Process ID.
     * @param actionId The Action ID.
     * @param context The context to associate with this operation.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the response body along with {@link Response}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Response<ProcessAction> cancelProcessActionWithResponse(UUID id, UUID actionId, Context context) {
        return this.service.cancelProcessActionWithResponse(id, actionId, context);
    }

    /**
     * Cancel a Process Action.
     *
     * @param id The Process ID.
     * @param actionId The Action ID.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the response body.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public ProcessAction cancelProcessAction(UUID id, UUID actionId) {
        return this.cancelProcessActionWithResponse(id, actionId, Context.NONE).getValue();
    }

    /**
     * Complete a Process
     *
     * <p>Complete a Process. The state of Process is set to 'completed'.
     *
     * <p>If you are already in this state, no action is taken.
     *
     * @param id The resource ID.
     * @param context The context to associate with this operation.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the response body along with {@link Response}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Response<Process> completeProcessWithResponse(UUID id, Context context) {
        return this.service.completeProcessWithResponse(id, context);
    }

    /**
     * Complete a Process
     *
     * <p>Complete a Process. The state of Process is set to 'completed'.
     *
     * <p>If you are already in this state, no action is taken.
     *
     * @param id The resource ID.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the response.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Process completeProcess(UUID id) {
        return this.completeProcessWithResponse(id, Context.NONE).getValue();
    }

    /**
     * Cancel a Process
     *
     * <p>Cancel a Process. The Process state is set to 'cancelled'.
     *
     * <p>All the active tasks will be marked as cancelled too.
     *
     * <p>If you are already in this state, no action is taken.
     *
     * @param id The resource ID.
     * @param context The context to associate with this operation.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the response body along with {@link Response}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Response<Process> cancelProcessWithResponse(UUID id, Context context) {
        return this.service.cancelProcessWithResponse(id, context);
    }

    /**
     * Cancel a Process
     *
     * <p>Cancel a Process. The Process state is set to 'cancelled'.
     *
     * <p>All the active tasks will be marked as cancelled too.
     *
     * <p>If you are already in this state, no action is taken.
     *
     * @param id The resource ID.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the response.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Process cancelProcess(UUID id) {
        return this.cancelProcessWithResponse(id, Context.NONE).getValue();
    }

    /**
     * Cancel Process Items
     *
     * <p>Cancel Process Items in a Process.
     *
     * <p>When processItemId is provided, only those specific process items are cancelled.
     * When omitted, all active process items in the process are cancelled.
     *
     * <p>For task process items, tasks in a cancellable state (ready, claimed) are set to 'cancelled'.
     * Already cancelled tasks are treated as a no-op. The Process itself is not affected.
     *
     * @param id The resource ID.
     * @param processItemId Optional list of process item IDs to cancel. If omitted, all active process items are
     * cancelled.
     * @param context The context to associate with this operation.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the response body along with {@link Response}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Response<Process> cancelProcessItemsWithResponse(UUID id, List<UUID> processItemId, Context context) {
        return this.service.cancelProcessItemsWithResponse(id, processItemId, context);
    }

    /**
     * Cancel Process Items
     *
     * <p>Cancel Process Items in a Process.
     *
     * <p>When processItemId is provided, only those specific process items are cancelled.
     * When omitted, all active process items in the process are cancelled.
     *
     * <p>For task process items, tasks in a cancellable state (ready, claimed) are set to 'cancelled'.
     * Already cancelled tasks are treated as a no-op. The Process itself is not affected.
     *
     * @param id The resource ID.
     * @param processItemId Optional list of process item IDs to cancel. If omitted, all active process items are
     * cancelled.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the response.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Process cancelProcessItems(UUID id, List<UUID> processItemId) {
        return this.cancelProcessItemsWithResponse(id, processItemId, Context.NONE).getValue();
    }

    /**
     * Cancel Process Items
     *
     * <p>Cancel all active Process Items in a Process.
     *
     * <p>For task process items, tasks in a cancellable state (ready, claimed) are set to 'cancelled'.
     * Already cancelled tasks are treated as a no-op. The Process itself is not affected.
     *
     * @param id The resource ID.
     * @param context The context to associate with this operation.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the response body along with {@link Response}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Response<Process> cancelProcessItemsWithResponse(UUID id, Context context) {
        return this.cancelProcessItemsWithResponse(id, null, context);
    }

    /**
     * Cancel Process Items
     *
     * <p>Cancel all active Process Items in a Process.
     *
     * <p>For task process items, tasks in a cancellable state (ready, claimed) are set to 'cancelled'.
     * Already cancelled tasks are treated as a no-op. The Process itself is not affected.
     *
     * @param id The resource ID.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the response.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Process cancelProcessItems(UUID id) {
        return this.cancelProcessItemsWithResponse(id, null, Context.NONE).getValue();
    }

    /**
     * Change process initiator
     *
     * <p>Change the current initiator of a process.
     *
     * <p>Allows you to choose a user (by email or principal identifier) or an application (principal identifier). Only
     * one option will be necessary.
     *
     * @param id The resource ID.
     * @param processChangeInitiatorParams Params to change the process initiator.
     * @param context The context to associate with this operation.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the response body along with {@link Response}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Response<Process> changeProcessInitiatorWithResponse(
        UUID id,
        ProcessChangeInitiatorParams processChangeInitiatorParams,
        Context context
    ) {
        return this.service.changeProcessInitiatorWithResponse(id, processChangeInitiatorParams, context);
    }

    /**
     * Change process initiator
     *
     * <p>Change the current initiator of a process.
     *
     * <p>Allows you to choose a user (by email or principal identifier) or an application (principal identifier). Only
     * one option will be necessary.
     *
     * @param id The resource ID.
     * @param processChangeInitiatorParams Params to change the process initiator.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the response.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Process changeProcessInitiator(UUID id, ProcessChangeInitiatorParams processChangeInitiatorParams) {
        return this.changeProcessInitiatorWithResponse(id, processChangeInitiatorParams, Context.NONE).getValue();
    }

    /**
     * Save process metadata.
     *
     * @param id The resource ID.
     * @param processMetadataUpdateParams Params to save de entity data.
     * @param context The context to associate with this operation.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the response body along with {@link Response}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Response<Process> updateProcessMetadataWithResponse(
        UUID id,
        ProcessMetadataUpdateParams processMetadataUpdateParams,
        Context context
    ) {
        return this.service.updateProcessMetadataWithResponse(id, processMetadataUpdateParams, context);
    }

    /**
     * Save process metadata.
     *
     * @param id The resource ID.
     * @param processMetadataUpdateParams Params to save de entity data.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the response.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Process updateProcessMetadata(UUID id, ProcessMetadataUpdateParams processMetadataUpdateParams) {
        return this.updateProcessMetadataWithResponse(id, processMetadataUpdateParams, Context.NONE).getValue();
    }

    /**
     * Patch JSON data
     * <p>
     * Allow to patch a JSON data validating that the data follow the related schema. If the data is invalid, then
     * the json is marked as invalid.
     *
     * @param id The resource ID.
     * @param jsonPatch Array of JsonPatchOperation.
     * @param context The context to associate with this operation.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the response body along with {@link Response}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Response<Process> patchProcessMetadataWithResponse(UUID id, List<JsonPatchOperation> jsonPatch, Context context) {
        return this.service.patchProcessMetadataWithResponse(id, jsonPatch, context);
    }

    /**
     * Patch JSON data
     * <p>
     * Allow to patch a JSON data validating that the data follow the related schema. If the data is invalid, then
     * the json is marked as invalid.
     *
     * @param id The resource ID.
     * @param jsonPatch Array of JsonPatchOperation.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the response.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Process patchProcessMetadata(UUID id, List<JsonPatchOperation> jsonPatch) {
        return this.patchProcessMetadataWithResponse(id, jsonPatch, Context.NONE).getValue();
    }

    /**
     * Save JSON data
     * <p>
     * Allow to save a JSON validating that the data follow the related schema. If the data is invalid, then
     * the json form is marked as invalid.
     *
     * @param id The resource ID.
     * @param processEntityUpdateParams Params to save the JSON value.
     * @param context The context to associate with this operation.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the response body along with {@link Response}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Response<Process> updateProcessEntityWithResponse(
        UUID id,
        ProcessEntityUpdateParams processEntityUpdateParams,
        Context context
    ) {
        return this.service.updateProcessEntityWithResponse(id, processEntityUpdateParams, context);
    }

    /**
     * Save JSON data
     * <p>
     * Allow to save a JSON validating that the data follow the related schema. If the data is invalid, then
     * the json form is marked as invalid.
     *
     * @param id The resource ID.
     * @param processEntityUpdateParams Params to save the JSON value.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the response.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Process updateProcessEntity(UUID id, ProcessEntityUpdateParams processEntityUpdateParams) {
        return this.updateProcessEntityWithResponse(id, processEntityUpdateParams, Context.NONE).getValue();
    }

    /**
     * Patch JSON data
     * <p>
     * Allow to patch a JSON data validating that the data follow the related schema. If the data is invalid, then
     * the json is marked as invalid.
     *
     * @param id The resource ID.
     * @param jsonPatch Array of JsonPatchOperation.
     * @param context The context to associate with this operation.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the response body along with {@link Response}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Response<Process> patchProcessEntityWithResponse(UUID id, List<JsonPatchOperation> jsonPatch, Context context) {
        return this.service.patchProcessEntityWithResponse(id, jsonPatch, context);
    }

    /**
     * Patch JSON data
     * <p>
     * Allow to patch a JSON data validating that the data follow the related schema. If the data is invalid, then
     * the json is marked as invalid.
     *
     * @param id The resource ID.
     * @param jsonPatch Array of JsonPatchOperation.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the response.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Process patchProcessEntity(UUID id, List<JsonPatchOperation> jsonPatch) {
        return this.patchProcessEntityWithResponse(id, jsonPatch, Context.NONE).getValue();
    }

    /**
     * Upload a temporal document that later on must be linked with a domain resource
     * <p>
     * Upload a temporal document that later on must be linked with a domain resource. It behaves as
     * {@link DocumentOperations#uploadDocument(Document)}: the process of the path must be readable by the credentials,
     * but the document is not bound to it and can be linked to any resource the credentials can update.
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
    public Response<DocumentReference> uploadProcessDocumentWithResponse(UUID id, Document document, Context context) {
        Validation.checkDocument(document);

        String fileContentType = document.getContentType();
        String fileName = document.getFileName();
        BinaryData file = document.getFileContent();
        long contentLength = file.getLength();
        return this.service.uploadProcessDocumentWithResponse(id, fileContentType, fileName, file, contentLength, context);
    }

    /**
     * Upload a temporal document that later on must be linked with a domain resource
     * <p>
     * Upload a temporal document that later on must be linked with a domain resource. It behaves as
     * {@link DocumentOperations#uploadDocument(Document)}: the process of the path must be readable by the credentials,
     * but the document is not bound to it and can be linked to any resource the credentials can update.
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
    public DocumentReference uploadProcessDocument(UUID id, Document document) {
        return this.uploadProcessDocumentWithResponse(id, document, Context.NONE).getValue();
    }

    /**
     * Download document
     * <p>
     * Given a document uri download a document.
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
     * credentials can read without requiring the owning process.
     */
    @Deprecated
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Response<BinaryData> downloadProcessDocumentWithResponse(UUID id, String documentUri, Context context) {
        Validation.checkDocumentNotDeleted(documentUri);

        return this.service.downloadProcessDocumentWithResponse(id, documentUri, context);
    }

    /**
     * Download document
     * <p>
     * Given a document uri download a document.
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
     * credentials can read without requiring the owning process.
     */
    @Deprecated
    @ServiceMethod(returns = ReturnType.SINGLE)
    public BinaryData downloadProcessDocument(UUID id, String documentUri) {
        return this.downloadProcessDocumentWithResponse(id, documentUri, Context.NONE).getValue();
    }
}
