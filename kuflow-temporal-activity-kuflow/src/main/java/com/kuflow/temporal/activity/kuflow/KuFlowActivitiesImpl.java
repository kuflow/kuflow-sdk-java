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

package com.kuflow.temporal.activity.kuflow;

import static com.kuflow.temporal.activity.kuflow.util.KuFlowActivitiesFailure.createApplicationFailure;
import static com.kuflow.temporal.activity.kuflow.util.KuFlowActivitiesValidation.validateBusinessArtifactActionCancelRequest;
import static com.kuflow.temporal.activity.kuflow.util.KuFlowActivitiesValidation.validateBusinessArtifactActionCreateArtifactPrepareRequest;
import static com.kuflow.temporal.activity.kuflow.util.KuFlowActivitiesValidation.validateBusinessArtifactActionCreateRequest;
import static com.kuflow.temporal.activity.kuflow.util.KuFlowActivitiesValidation.validateBusinessArtifactActionRetrieveRequest;
import static com.kuflow.temporal.activity.kuflow.util.KuFlowActivitiesValidation.validateBusinessArtifactActionStartProcessPrepareRequest;
import static com.kuflow.temporal.activity.kuflow.util.KuFlowActivitiesValidation.validateBusinessArtifactCreateRequest;
import static com.kuflow.temporal.activity.kuflow.util.KuFlowActivitiesValidation.validateBusinessArtifactDeleteRequest;
import static com.kuflow.temporal.activity.kuflow.util.KuFlowActivitiesValidation.validateBusinessArtifactFeedItemCreateRequest;
import static com.kuflow.temporal.activity.kuflow.util.KuFlowActivitiesValidation.validateBusinessArtifactFeedItemRetrieveRequest;
import static com.kuflow.temporal.activity.kuflow.util.KuFlowActivitiesValidation.validateBusinessArtifactFeedItemUpdateRequest;
import static com.kuflow.temporal.activity.kuflow.util.KuFlowActivitiesValidation.validateBusinessArtifactPatchRequest;
import static com.kuflow.temporal.activity.kuflow.util.KuFlowActivitiesValidation.validateBusinessArtifactRetrieveRequest;
import static com.kuflow.temporal.activity.kuflow.util.KuFlowActivitiesValidation.validateBusinessArtifactUpdateRequest;
import static com.kuflow.temporal.activity.kuflow.util.KuFlowActivitiesValidation.validateClaimTaskRequest;
import static com.kuflow.temporal.activity.kuflow.util.KuFlowActivitiesValidation.validatePrincipalRetrieveRequest;
import static com.kuflow.temporal.activity.kuflow.util.KuFlowActivitiesValidation.validateProcessActionCancelRequest;
import static com.kuflow.temporal.activity.kuflow.util.KuFlowActivitiesValidation.validateProcessActionCreateRequest;
import static com.kuflow.temporal.activity.kuflow.util.KuFlowActivitiesValidation.validateProcessActionRetrieveRequest;
import static com.kuflow.temporal.activity.kuflow.util.KuFlowActivitiesValidation.validateProcessDeleteRequest;
import static com.kuflow.temporal.activity.kuflow.util.KuFlowActivitiesValidation.validateProcessEntityPatchRequest;
import static com.kuflow.temporal.activity.kuflow.util.KuFlowActivitiesValidation.validateProcessEntityUpdateRequest;
import static com.kuflow.temporal.activity.kuflow.util.KuFlowActivitiesValidation.validateProcessInitiatorChangeRequest;
import static com.kuflow.temporal.activity.kuflow.util.KuFlowActivitiesValidation.validateProcessItemAiAssistanceGenerateRequest;
import static com.kuflow.temporal.activity.kuflow.util.KuFlowActivitiesValidation.validateProcessItemAiAssistanceRetrieveRequest;
import static com.kuflow.temporal.activity.kuflow.util.KuFlowActivitiesValidation.validateProcessItemCreateRequest;
import static com.kuflow.temporal.activity.kuflow.util.KuFlowActivitiesValidation.validateProcessItemRetrieve;
import static com.kuflow.temporal.activity.kuflow.util.KuFlowActivitiesValidation.validateProcessItemTaskAssignRequest;
import static com.kuflow.temporal.activity.kuflow.util.KuFlowActivitiesValidation.validateProcessItemTaskCompleteRequest;
import static com.kuflow.temporal.activity.kuflow.util.KuFlowActivitiesValidation.validateProcessItemTaskContextDataUpdateRequest;
import static com.kuflow.temporal.activity.kuflow.util.KuFlowActivitiesValidation.validateProcessItemTaskDataPatchRequest;
import static com.kuflow.temporal.activity.kuflow.util.KuFlowActivitiesValidation.validateProcessItemTaskDataUpdateRequest;
import static com.kuflow.temporal.activity.kuflow.util.KuFlowActivitiesValidation.validateProcessItemTaskLoggAppendRequest;
import static com.kuflow.temporal.activity.kuflow.util.KuFlowActivitiesValidation.validateProcessItemsCancelRequest;
import static com.kuflow.temporal.activity.kuflow.util.KuFlowActivitiesValidation.validateProcessMetadataPatchRequest;
import static com.kuflow.temporal.activity.kuflow.util.KuFlowActivitiesValidation.validateProcessMetadataUpdateRequest;
import static com.kuflow.temporal.activity.kuflow.util.KuFlowActivitiesValidation.validateProcessRetrieveRequest;
import static com.kuflow.temporal.activity.kuflow.util.KuFlowActivitiesValidation.validateTenantUserRetrieveRequest;

import com.kuflow.rest.KuFlowRestClient;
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
import com.kuflow.rest.model.Principal;
import com.kuflow.rest.model.Process;
import com.kuflow.rest.model.ProcessAction;
import com.kuflow.rest.model.ProcessActionCreateParams;
import com.kuflow.rest.model.ProcessChangeInitiatorParams;
import com.kuflow.rest.model.ProcessEntityUpdateParams;
import com.kuflow.rest.model.ProcessFindOptions;
import com.kuflow.rest.model.ProcessItem;
import com.kuflow.rest.model.ProcessItemAiAssistance;
import com.kuflow.rest.model.ProcessItemAiAssistanceGenerateParams;
import com.kuflow.rest.model.ProcessItemCreateParams;
import com.kuflow.rest.model.ProcessItemFindOptions;
import com.kuflow.rest.model.ProcessItemPage;
import com.kuflow.rest.model.ProcessItemTaskAppendLogParams;
import com.kuflow.rest.model.ProcessItemTaskAssignParams;
import com.kuflow.rest.model.ProcessItemTaskContextDataUpdateParams;
import com.kuflow.rest.model.ProcessItemTaskDataUpdateParams;
import com.kuflow.rest.model.ProcessMetadataUpdateParams;
import com.kuflow.rest.model.ProcessPage;
import com.kuflow.rest.model.TenantUser;
import com.kuflow.rest.operation.BusinessArtifactOperations;
import com.kuflow.rest.operation.PrincipalOperations;
import com.kuflow.rest.operation.ProcessItemOperations;
import com.kuflow.rest.operation.ProcessOperations;
import com.kuflow.rest.operation.TenantUserOperations;
import com.kuflow.temporal.activity.kuflow.model.BusinessArtifactActionCancelRequest;
import com.kuflow.temporal.activity.kuflow.model.BusinessArtifactActionCancelResponse;
import com.kuflow.temporal.activity.kuflow.model.BusinessArtifactActionCreateArtifactPrepareRequest;
import com.kuflow.temporal.activity.kuflow.model.BusinessArtifactActionCreateArtifactPrepareResponse;
import com.kuflow.temporal.activity.kuflow.model.BusinessArtifactActionCreateRequest;
import com.kuflow.temporal.activity.kuflow.model.BusinessArtifactActionCreateResponse;
import com.kuflow.temporal.activity.kuflow.model.BusinessArtifactActionRetrieveRequest;
import com.kuflow.temporal.activity.kuflow.model.BusinessArtifactActionRetrieveResponse;
import com.kuflow.temporal.activity.kuflow.model.BusinessArtifactActionStartProcessPrepareRequest;
import com.kuflow.temporal.activity.kuflow.model.BusinessArtifactActionStartProcessPrepareResponse;
import com.kuflow.temporal.activity.kuflow.model.BusinessArtifactCreateRequest;
import com.kuflow.temporal.activity.kuflow.model.BusinessArtifactCreateResponse;
import com.kuflow.temporal.activity.kuflow.model.BusinessArtifactDeleteRequest;
import com.kuflow.temporal.activity.kuflow.model.BusinessArtifactDeleteResponse;
import com.kuflow.temporal.activity.kuflow.model.BusinessArtifactFeedItemCreateRequest;
import com.kuflow.temporal.activity.kuflow.model.BusinessArtifactFeedItemCreateResponse;
import com.kuflow.temporal.activity.kuflow.model.BusinessArtifactFeedItemRetrieveRequest;
import com.kuflow.temporal.activity.kuflow.model.BusinessArtifactFeedItemRetrieveResponse;
import com.kuflow.temporal.activity.kuflow.model.BusinessArtifactFeedItemUpdateRequest;
import com.kuflow.temporal.activity.kuflow.model.BusinessArtifactFeedItemUpdateResponse;
import com.kuflow.temporal.activity.kuflow.model.BusinessArtifactFindRequest;
import com.kuflow.temporal.activity.kuflow.model.BusinessArtifactFindResponse;
import com.kuflow.temporal.activity.kuflow.model.BusinessArtifactPatchRequest;
import com.kuflow.temporal.activity.kuflow.model.BusinessArtifactPatchResponse;
import com.kuflow.temporal.activity.kuflow.model.BusinessArtifactRetrieveRequest;
import com.kuflow.temporal.activity.kuflow.model.BusinessArtifactRetrieveResponse;
import com.kuflow.temporal.activity.kuflow.model.BusinessArtifactUpdateRequest;
import com.kuflow.temporal.activity.kuflow.model.BusinessArtifactUpdateResponse;
import com.kuflow.temporal.activity.kuflow.model.PrincipalRetrieveRequest;
import com.kuflow.temporal.activity.kuflow.model.PrincipalRetrieveResponse;
import com.kuflow.temporal.activity.kuflow.model.ProcessActionCancelRequest;
import com.kuflow.temporal.activity.kuflow.model.ProcessActionCancelResponse;
import com.kuflow.temporal.activity.kuflow.model.ProcessActionCreateRequest;
import com.kuflow.temporal.activity.kuflow.model.ProcessActionCreateResponse;
import com.kuflow.temporal.activity.kuflow.model.ProcessActionRetrieveRequest;
import com.kuflow.temporal.activity.kuflow.model.ProcessActionRetrieveResponse;
import com.kuflow.temporal.activity.kuflow.model.ProcessDeleteRequest;
import com.kuflow.temporal.activity.kuflow.model.ProcessDeleteResponse;
import com.kuflow.temporal.activity.kuflow.model.ProcessEntityPatchRequest;
import com.kuflow.temporal.activity.kuflow.model.ProcessEntityPatchResponse;
import com.kuflow.temporal.activity.kuflow.model.ProcessEntityUpdateRequest;
import com.kuflow.temporal.activity.kuflow.model.ProcessEntityUpdateResponse;
import com.kuflow.temporal.activity.kuflow.model.ProcessFindRequest;
import com.kuflow.temporal.activity.kuflow.model.ProcessFindResponse;
import com.kuflow.temporal.activity.kuflow.model.ProcessInitiatorChangeRequest;
import com.kuflow.temporal.activity.kuflow.model.ProcessInitiatorChangeResponse;
import com.kuflow.temporal.activity.kuflow.model.ProcessItemAiAssistanceGenerateRequest;
import com.kuflow.temporal.activity.kuflow.model.ProcessItemAiAssistanceGenerateResponse;
import com.kuflow.temporal.activity.kuflow.model.ProcessItemAiAssistanceRetrieveRequest;
import com.kuflow.temporal.activity.kuflow.model.ProcessItemAiAssistanceRetrieveResponse;
import com.kuflow.temporal.activity.kuflow.model.ProcessItemCreateRequest;
import com.kuflow.temporal.activity.kuflow.model.ProcessItemCreateResponse;
import com.kuflow.temporal.activity.kuflow.model.ProcessItemFindRequest;
import com.kuflow.temporal.activity.kuflow.model.ProcessItemFindResponse;
import com.kuflow.temporal.activity.kuflow.model.ProcessItemRetrieveRequest;
import com.kuflow.temporal.activity.kuflow.model.ProcessItemRetrieveResponse;
import com.kuflow.temporal.activity.kuflow.model.ProcessItemTaskAssignRequest;
import com.kuflow.temporal.activity.kuflow.model.ProcessItemTaskAssignResponse;
import com.kuflow.temporal.activity.kuflow.model.ProcessItemTaskClaimRequest;
import com.kuflow.temporal.activity.kuflow.model.ProcessItemTaskClaimResponse;
import com.kuflow.temporal.activity.kuflow.model.ProcessItemTaskCompleteRequest;
import com.kuflow.temporal.activity.kuflow.model.ProcessItemTaskCompleteResponse;
import com.kuflow.temporal.activity.kuflow.model.ProcessItemTaskContextDataUpdateRequest;
import com.kuflow.temporal.activity.kuflow.model.ProcessItemTaskContextDataUpdateResponse;
import com.kuflow.temporal.activity.kuflow.model.ProcessItemTaskDataPatchRequest;
import com.kuflow.temporal.activity.kuflow.model.ProcessItemTaskDataPatchResponse;
import com.kuflow.temporal.activity.kuflow.model.ProcessItemTaskDataUpdateRequest;
import com.kuflow.temporal.activity.kuflow.model.ProcessItemTaskDataUpdateResponse;
import com.kuflow.temporal.activity.kuflow.model.ProcessItemTaskLoggAppendRequest;
import com.kuflow.temporal.activity.kuflow.model.ProcessItemTaskLoggAppendResponse;
import com.kuflow.temporal.activity.kuflow.model.ProcessItemsCancelRequest;
import com.kuflow.temporal.activity.kuflow.model.ProcessItemsCancelResponse;
import com.kuflow.temporal.activity.kuflow.model.ProcessMetadataPatchRequest;
import com.kuflow.temporal.activity.kuflow.model.ProcessMetadataPatchResponse;
import com.kuflow.temporal.activity.kuflow.model.ProcessMetadataUpdateRequest;
import com.kuflow.temporal.activity.kuflow.model.ProcessMetadataUpdateResponse;
import com.kuflow.temporal.activity.kuflow.model.ProcessRetrieveRequest;
import com.kuflow.temporal.activity.kuflow.model.ProcessRetrieveResponse;
import com.kuflow.temporal.activity.kuflow.model.TenantUserRetrieveRequest;
import com.kuflow.temporal.activity.kuflow.model.TenantUserRetrieveResponse;
import javax.annotation.Nonnull;

public class KuFlowActivitiesImpl implements KuFlowActivities {

    private final PrincipalOperations principalOperations;

    private final TenantUserOperations tenantUserOperations;

    private final ProcessOperations processOperations;

    private final ProcessItemOperations processItemOperations;

    private final BusinessArtifactOperations businessArtifactOperations;

    public KuFlowActivitiesImpl(KuFlowRestClient kuFlowRestClient) {
        this.principalOperations = kuFlowRestClient.getPrincipalOperations();
        this.tenantUserOperations = kuFlowRestClient.getTenantUserOperations();
        this.processOperations = kuFlowRestClient.getProcessOperations();
        this.processItemOperations = kuFlowRestClient.getProcessItemOperations();
        this.businessArtifactOperations = kuFlowRestClient.getBusinessArtifactOperations();
    }

    @Nonnull
    @Override
    public PrincipalRetrieveResponse retrievePrincipal(@Nonnull PrincipalRetrieveRequest request) {
        try {
            validatePrincipalRetrieveRequest(request);

            Principal principal = this.principalOperations.retrievePrincipal(request.getPrincipalId());

            PrincipalRetrieveResponse response = new PrincipalRetrieveResponse();
            response.setPrincipal(principal);

            return response;
        } catch (Exception e) {
            throw createApplicationFailure(e);
        }
    }

    @Nonnull
    @Override
    public TenantUserRetrieveResponse retrieveTenantUser(@Nonnull TenantUserRetrieveRequest request) {
        try {
            validateTenantUserRetrieveRequest(request);

            TenantUser tenantUser = this.tenantUserOperations.retrieveTenantUser(request.getTenantUserId());

            TenantUserRetrieveResponse response = new TenantUserRetrieveResponse();
            response.setTenantUser(tenantUser);

            return response;
        } catch (Exception e) {
            throw createApplicationFailure(e);
        }
    }

    @Nonnull
    @Override
    public ProcessFindResponse findProcesses(ProcessFindRequest request) {
        try {
            ProcessFindOptions options = new ProcessFindOptions()
                .setPage(request.getPage())
                .setSize(request.getSize())
                .setSorts(request.getSorts())
                .setTenantIds(request.getTenantIds())
                .setProcessDefinitionIds(request.getProcessDefinitionIds())
                .setProcessDefinitionCodes(request.getProcessDefinitionCodes())
                .setStates(request.getStates())
                .setInitiatorIds(request.getInitiatorIds())
                .setInitiatorEmails(request.getInitiatorEmails())
                .setMetadata(request.getMetadata())
                .setDeleted(request.getDeleted());

            ProcessPage processes = this.processOperations.findProcesses(options);

            ProcessFindResponse response = new ProcessFindResponse();
            response.setProcesses(processes);

            return response;
        } catch (Exception e) {
            throw createApplicationFailure(e);
        }
    }

    @Nonnull
    @Override
    public ProcessRetrieveResponse retrieveProcess(@Nonnull ProcessRetrieveRequest request) {
        try {
            validateProcessRetrieveRequest(request);

            Process process = this.processOperations.retrieveProcess(request.getProcessId());

            ProcessRetrieveResponse response = new ProcessRetrieveResponse();
            response.setProcess(process);

            return response;
        } catch (Exception e) {
            throw createApplicationFailure(e);
        }
    }

    @Nonnull
    @Override
    public ProcessDeleteResponse deleteProcess(@Nonnull ProcessDeleteRequest request) {
        try {
            validateProcessDeleteRequest(request);

            this.processOperations.deleteProcess(request.getProcessId());

            return new ProcessDeleteResponse();
        } catch (Exception e) {
            throw createApplicationFailure(e);
        }
    }

    @Nonnull
    @Override
    public ProcessEntityUpdateResponse updateProcessEntity(@Nonnull ProcessEntityUpdateRequest request) {
        try {
            validateProcessEntityUpdateRequest(request);

            ProcessEntityUpdateParams params = new ProcessEntityUpdateParams().setEntity(request.getEntity());

            Process process = this.processOperations.updateProcessEntity(request.getProcessId(), params);

            ProcessEntityUpdateResponse response = new ProcessEntityUpdateResponse();
            response.setProcess(process);

            return response;
        } catch (Exception e) {
            throw createApplicationFailure(e);
        }
    }

    @Nonnull
    @Override
    public ProcessEntityPatchResponse patchProcessEntity(@Nonnull ProcessEntityPatchRequest request) {
        try {
            validateProcessEntityPatchRequest(request);

            Process process = this.processOperations.patchProcessEntity(request.getProcessId(), request.getJsonPatch());

            ProcessEntityPatchResponse response = new ProcessEntityPatchResponse();
            response.setProcess(process);

            return response;
        } catch (Exception e) {
            throw createApplicationFailure(e);
        }
    }

    @Nonnull
    @Override
    public ProcessMetadataUpdateResponse updateProcessMetadata(@Nonnull ProcessMetadataUpdateRequest request) {
        try {
            validateProcessMetadataUpdateRequest(request);

            ProcessMetadataUpdateParams params = new ProcessMetadataUpdateParams().setMetadata(request.getMetadata());

            Process process = this.processOperations.updateProcessMetadata(request.getProcessId(), params);

            ProcessMetadataUpdateResponse response = new ProcessMetadataUpdateResponse();
            response.setProcess(process);

            return response;
        } catch (Exception e) {
            throw createApplicationFailure(e);
        }
    }

    @Nonnull
    @Override
    public ProcessMetadataPatchResponse patchProcessMetadata(@Nonnull ProcessMetadataPatchRequest request) {
        try {
            validateProcessMetadataPatchRequest(request);

            Process process = this.processOperations.patchProcessMetadata(request.getProcessId(), request.getJsonPatch());

            ProcessMetadataPatchResponse response = new ProcessMetadataPatchResponse();
            response.setProcess(process);

            return response;
        } catch (Exception e) {
            throw createApplicationFailure(e);
        }
    }

    @Nonnull
    @Override
    public ProcessInitiatorChangeResponse changeProcessInitiator(@Nonnull ProcessInitiatorChangeRequest request) {
        try {
            validateProcessInitiatorChangeRequest(request);

            ProcessChangeInitiatorParams params = new ProcessChangeInitiatorParams()
                .setInitiatorId(request.getInitiatorId())
                .setInitiatorEmail(request.getInitiatorEmail());

            Process process = this.processOperations.changeProcessInitiator(request.getProcessId(), params);

            ProcessInitiatorChangeResponse response = new ProcessInitiatorChangeResponse();
            response.setProcess(process);

            return response;
        } catch (Exception e) {
            throw createApplicationFailure(e);
        }
    }

    @Nonnull
    @Override
    public ProcessActionCreateResponse createProcessAction(@Nonnull ProcessActionCreateRequest request) {
        try {
            validateProcessActionCreateRequest(request);

            ProcessActionCreateParams params = new ProcessActionCreateParams()
                .setId(request.getId())
                .setProcessActionDefinitionCode(request.getProcessActionDefinitionCode())
                .setCreateTask(request.getCreateTask())
                .setCreateProcessItemMessage(request.getCreateProcessItemMessage())
                .setStartRelatedProcess(request.getStartRelatedProcess())
                .setSendWorkflowSignal(request.getSendWorkflowSignal());

            ProcessAction processAction = this.processOperations.createProcessAction(request.getProcessId(), params);

            ProcessActionCreateResponse response = new ProcessActionCreateResponse();
            response.setProcessAction(processAction);

            return response;
        } catch (Exception e) {
            throw createApplicationFailure(e);
        }
    }

    @Nonnull
    @Override
    public ProcessActionRetrieveResponse retrieveProcessAction(@Nonnull ProcessActionRetrieveRequest request) {
        try {
            validateProcessActionRetrieveRequest(request);

            ProcessAction processAction = this.processOperations.retrieveProcessAction(
                request.getProcessId(),
                request.getProcessActionId()
            );

            ProcessActionRetrieveResponse response = new ProcessActionRetrieveResponse();
            response.setProcessAction(processAction);

            return response;
        } catch (Exception e) {
            throw createApplicationFailure(e);
        }
    }

    @Nonnull
    @Override
    public ProcessActionCancelResponse cancelProcessAction(@Nonnull ProcessActionCancelRequest request) {
        try {
            validateProcessActionCancelRequest(request);

            ProcessAction processAction = this.processOperations.cancelProcessAction(request.getProcessId(), request.getProcessActionId());

            ProcessActionCancelResponse response = new ProcessActionCancelResponse();
            response.setProcessAction(processAction);

            return response;
        } catch (Exception e) {
            throw createApplicationFailure(e);
        }
    }

    @Nonnull
    @Override
    public ProcessItemsCancelResponse cancelProcessItems(@Nonnull ProcessItemsCancelRequest request) {
        try {
            validateProcessItemsCancelRequest(request);

            Process process = this.processOperations.cancelProcessItems(request.getProcessId(), request.getProcessItemIds());

            ProcessItemsCancelResponse response = new ProcessItemsCancelResponse();
            response.setProcess(process);

            return response;
        } catch (Exception e) {
            throw createApplicationFailure(e);
        }
    }

    @Nonnull
    @Override
    public ProcessItemFindResponse findProcessItems(ProcessItemFindRequest request) {
        try {
            ProcessItemFindOptions options = new ProcessItemFindOptions()
                .setSize(request.getSize())
                .setPage(request.getPage())
                .setSorts(request.getSorts())
                .setTenantIds(request.getTenantIds())
                .setProcessIds(request.getProcessIds())
                .setTypes(request.getTypes())
                .setTaskStates(request.getTaskStates())
                .setProcessItemDefinitionCodes(request.getProcessItemDefinitionCodes())
                .setProcessDefinitionIds(request.getProcessDefinitionIds())
                .setProcessDefinitionCodes(request.getProcessDefinitionCodes())
                .setDeleted(request.getDeleted());

            ProcessItemPage processItems = this.processItemOperations.findProcessItems(options);

            ProcessItemFindResponse response = new ProcessItemFindResponse();
            response.setProcessItems(processItems);

            return response;
        } catch (Exception e) {
            throw createApplicationFailure(e);
        }
    }

    @Nonnull
    @Override
    public ProcessItemRetrieveResponse retrieveProcessItem(@Nonnull ProcessItemRetrieveRequest request) {
        try {
            validateProcessItemRetrieve(request);

            ProcessItem processItem = this.processItemOperations.retrieveProcessItem(request.getProcessItemId());

            ProcessItemRetrieveResponse response = new ProcessItemRetrieveResponse();
            response.setProcessItem(processItem);

            return response;
        } catch (Exception e) {
            throw createApplicationFailure(e);
        }
    }

    @Nonnull
    @Override
    public ProcessItemCreateResponse createProcessItem(@Nonnull ProcessItemCreateRequest request) {
        try {
            validateProcessItemCreateRequest(request);

            ProcessItemCreateParams params = new ProcessItemCreateParams()
                .setId(request.getId())
                .setType(request.getType())
                .setProcessId(request.getProcessId())
                .setProcessItemThreadId(request.getProcessItemThreadId())
                .setOwnerId(request.getOwnerId())
                .setOwnerEmail(request.getOwnerEmail())
                .setProcessItemDefinitionCode(request.getProcessItemDefinitionCode())
                .setTask(request.getTask())
                .setMessage(request.getMessage());

            ProcessItem processItem = this.processItemOperations.createProcessItem(params);

            ProcessItemCreateResponse response = new ProcessItemCreateResponse();
            response.setProcessItem(processItem);

            return response;
        } catch (Exception e) {
            throw createApplicationFailure(e);
        }
    }

    @Nonnull
    @Override
    public ProcessItemTaskCompleteResponse completeProcessItemTask(@Nonnull ProcessItemTaskCompleteRequest request) {
        try {
            validateProcessItemTaskCompleteRequest(request);

            ProcessItem processItem = this.processItemOperations.completeProcessItemTask(request.getProcessItemId());

            ProcessItemTaskCompleteResponse response = new ProcessItemTaskCompleteResponse();
            response.setProcessItem(processItem);

            return response;
        } catch (Exception e) {
            throw createApplicationFailure(e);
        }
    }

    @Nonnull
    @Override
    public ProcessItemTaskClaimResponse claimProcessItemTask(@Nonnull ProcessItemTaskClaimRequest request) {
        try {
            validateClaimTaskRequest(request);

            ProcessItem processItem = this.processItemOperations.claimProcessItemTask(request.getProcessItemId());

            ProcessItemTaskClaimResponse response = new ProcessItemTaskClaimResponse();
            response.setProcessItem(processItem);

            return response;
        } catch (Exception e) {
            throw createApplicationFailure(e);
        }
    }

    @Nonnull
    @Override
    public ProcessItemTaskAssignResponse assignProcessItemTask(@Nonnull ProcessItemTaskAssignRequest request) {
        try {
            validateProcessItemTaskAssignRequest(request);

            ProcessItemTaskAssignParams command = new ProcessItemTaskAssignParams()
                .setOwnerEmail(request.getOwnerEmail())
                .setOwnerId(request.getOwnerId());

            ProcessItem processItem = this.processItemOperations.assignProcessItemTask(request.getProcessItemId(), command);

            ProcessItemTaskAssignResponse response = new ProcessItemTaskAssignResponse();
            response.setProcessItem(processItem);

            return response;
        } catch (Exception e) {
            throw createApplicationFailure(e);
        }
    }

    @Nonnull
    @Override
    public ProcessItemTaskDataUpdateResponse updateProcessItemTaskData(@Nonnull ProcessItemTaskDataUpdateRequest request) {
        try {
            validateProcessItemTaskDataUpdateRequest(request);

            ProcessItemTaskDataUpdateParams params = new ProcessItemTaskDataUpdateParams().setData(request.getData());

            ProcessItem processItem = this.processItemOperations.updateProcessItemTaskData(request.getProcessItemId(), params);

            ProcessItemTaskDataUpdateResponse response = new ProcessItemTaskDataUpdateResponse();
            response.setProcessItem(processItem);

            return response;
        } catch (Exception e) {
            throw createApplicationFailure(e);
        }
    }

    @Nonnull
    @Override
    public ProcessItemTaskContextDataUpdateResponse updateProcessItemTaskContextData(
        @Nonnull ProcessItemTaskContextDataUpdateRequest request
    ) {
        try {
            validateProcessItemTaskContextDataUpdateRequest(request);

            ProcessItemTaskContextDataUpdateParams params = new ProcessItemTaskContextDataUpdateParams().setData(request.getData());

            ProcessItem processItem = this.processItemOperations.updateProcessItemTaskContextData(request.getProcessItemId(), params);

            ProcessItemTaskContextDataUpdateResponse response = new ProcessItemTaskContextDataUpdateResponse();
            response.setProcessItem(processItem);

            return response;
        } catch (Exception e) {
            throw createApplicationFailure(e);
        }
    }

    @Nonnull
    @Override
    public ProcessItemTaskDataPatchResponse patchProcessItemTaskData(@Nonnull ProcessItemTaskDataPatchRequest request) {
        try {
            validateProcessItemTaskDataPatchRequest(request);

            ProcessItem processItem = this.processItemOperations.patchProcessItemTaskData(
                request.getProcessItemId(),
                request.getJsonPatch()
            );

            ProcessItemTaskDataPatchResponse response = new ProcessItemTaskDataPatchResponse();
            response.setProcessItem(processItem);

            return response;
        } catch (Exception e) {
            throw createApplicationFailure(e);
        }
    }

    @Nonnull
    @Override
    public ProcessItemTaskLoggAppendResponse appendProcessItemTaskLog(@Nonnull ProcessItemTaskLoggAppendRequest request) {
        try {
            validateProcessItemTaskLoggAppendRequest(request);

            ProcessItemTaskAppendLogParams params = new ProcessItemTaskAppendLogParams()
                .setMessage(request.getMessage())
                .setLevel(request.getLevel());

            ProcessItem processItem = this.processItemOperations.appendProcessItemTaskLog(request.getProcessItemId(), params);

            ProcessItemTaskLoggAppendResponse response = new ProcessItemTaskLoggAppendResponse();
            response.setProcessItem(processItem);

            return response;
        } catch (Exception e) {
            throw createApplicationFailure(e);
        }
    }

    @Nonnull
    @Override
    public ProcessItemAiAssistanceGenerateResponse generateProcessItemAiAssistance(
        @Nonnull ProcessItemAiAssistanceGenerateRequest request
    ) {
        try {
            validateProcessItemAiAssistanceGenerateRequest(request);

            ProcessItemAiAssistanceGenerateParams params = new ProcessItemAiAssistanceGenerateParams().setRequestId(request.getRequestId());

            ProcessItemAiAssistance aiAssistance = this.processItemOperations.generateProcessItemAiAssistance(
                request.getProcessItemId(),
                params
            );

            ProcessItemAiAssistanceGenerateResponse response = new ProcessItemAiAssistanceGenerateResponse();
            response.setProcessItemAiAssistance(aiAssistance);

            return response;
        } catch (Exception e) {
            throw createApplicationFailure(e);
        }
    }

    @Nonnull
    @Override
    public ProcessItemAiAssistanceRetrieveResponse retrieveProcessItemAiAssistance(
        @Nonnull ProcessItemAiAssistanceRetrieveRequest request
    ) {
        try {
            validateProcessItemAiAssistanceRetrieveRequest(request);

            ProcessItemAiAssistance aiAssistance = this.processItemOperations.retrieveProcessItemAiAssistance(request.getProcessItemId());

            ProcessItemAiAssistanceRetrieveResponse response = new ProcessItemAiAssistanceRetrieveResponse();
            response.setProcessItemAiAssistance(aiAssistance);

            return response;
        } catch (Exception e) {
            throw createApplicationFailure(e);
        }
    }

    @Nonnull
    @Override
    public BusinessArtifactFindResponse findBusinessArtifacts(BusinessArtifactFindRequest request) {
        try {
            BusinessArtifactFindOptions options = new BusinessArtifactFindOptions()
                .setSize(request.getSize())
                .setPage(request.getPage())
                .setSorts(request.getSorts())
                .setTenantIds(request.getTenantIds())
                .setApplicationCodes(request.getApplicationCodes())
                .setBusinessArtifactDefinitionIds(request.getBusinessArtifactDefinitionIds())
                .setBusinessArtifactDefinitionCodes(request.getBusinessArtifactDefinitionCodes())
                .setValues(request.getValues())
                .setDeleted(request.getDeleted());

            BusinessArtifactPage businessArtifacts = this.businessArtifactOperations.findBusinessArtifacts(options);

            BusinessArtifactFindResponse response = new BusinessArtifactFindResponse();
            response.setBusinessArtifacts(businessArtifacts);

            return response;
        } catch (Exception e) {
            throw createApplicationFailure(e);
        }
    }

    @Nonnull
    @Override
    public BusinessArtifactCreateResponse createBusinessArtifact(@Nonnull BusinessArtifactCreateRequest request) {
        try {
            validateBusinessArtifactCreateRequest(request);

            BusinessArtifactCreateParams params = new BusinessArtifactCreateParams()
                .setId(request.getId())
                .setBusinessArtifactDefinitionId(request.getBusinessArtifactDefinitionId())
                .setTenantId(request.getTenantId())
                .setApplicationCode(request.getApplicationCode())
                .setBusinessArtifactDefinitionCode(request.getBusinessArtifactDefinitionCode())
                .setData(request.getData());

            BusinessArtifact businessArtifact = this.businessArtifactOperations.createBusinessArtifact(params);

            BusinessArtifactCreateResponse response = new BusinessArtifactCreateResponse();
            response.setBusinessArtifact(businessArtifact);

            return response;
        } catch (Exception e) {
            throw createApplicationFailure(e);
        }
    }

    @Nonnull
    @Override
    public BusinessArtifactRetrieveResponse retrieveBusinessArtifact(@Nonnull BusinessArtifactRetrieveRequest request) {
        try {
            validateBusinessArtifactRetrieveRequest(request);

            BusinessArtifact businessArtifact = this.businessArtifactOperations.retrieveBusinessArtifact(request.getBusinessArtifactId());

            BusinessArtifactRetrieveResponse response = new BusinessArtifactRetrieveResponse();
            response.setBusinessArtifact(businessArtifact);

            return response;
        } catch (Exception e) {
            throw createApplicationFailure(e);
        }
    }

    @Nonnull
    @Override
    public BusinessArtifactDeleteResponse deleteBusinessArtifact(@Nonnull BusinessArtifactDeleteRequest request) {
        try {
            validateBusinessArtifactDeleteRequest(request);

            this.businessArtifactOperations.deleteBusinessArtifact(request.getBusinessArtifactId());

            return new BusinessArtifactDeleteResponse();
        } catch (Exception e) {
            throw createApplicationFailure(e);
        }
    }

    @Nonnull
    @Override
    public BusinessArtifactUpdateResponse updateBusinessArtifact(@Nonnull BusinessArtifactUpdateRequest request) {
        try {
            validateBusinessArtifactUpdateRequest(request);

            BusinessArtifactDataUpdateParams params = new BusinessArtifactDataUpdateParams().setData(request.getData());

            BusinessArtifact businessArtifact = this.businessArtifactOperations.updateBusinessArtifactData(
                request.getBusinessArtifactId(),
                params
            );

            BusinessArtifactUpdateResponse response = new BusinessArtifactUpdateResponse();
            response.setBusinessArtifact(businessArtifact);

            return response;
        } catch (Exception e) {
            throw createApplicationFailure(e);
        }
    }

    @Nonnull
    @Override
    public BusinessArtifactPatchResponse patchBusinessArtifact(@Nonnull BusinessArtifactPatchRequest request) {
        try {
            validateBusinessArtifactPatchRequest(request);

            BusinessArtifact businessArtifact = this.businessArtifactOperations.patchBusinessArtifactData(
                request.getBusinessArtifactId(),
                request.getJsonPatch()
            );

            BusinessArtifactPatchResponse response = new BusinessArtifactPatchResponse();
            response.setBusinessArtifact(businessArtifact);

            return response;
        } catch (Exception e) {
            throw createApplicationFailure(e);
        }
    }

    @Nonnull
    @Override
    public BusinessArtifactActionCreateResponse createBusinessArtifactAction(@Nonnull BusinessArtifactActionCreateRequest request) {
        try {
            validateBusinessArtifactActionCreateRequest(request);

            BusinessArtifactActionCreateParams params = new BusinessArtifactActionCreateParams()
                .setId(request.getId())
                .setBusinessArtifactActionDefinitionCode(request.getBusinessArtifactActionDefinitionCode())
                .setStartWorkflow(request.getStartWorkflow())
                .setDownloadable(request.getDownloadable())
                .setStartProcess(request.getStartProcess())
                .setCreateArtifact(request.getCreateArtifact());

            BusinessArtifactAction businessArtifactAction = this.businessArtifactOperations.createBusinessArtifactAction(
                request.getBusinessArtifactId(),
                params
            );

            BusinessArtifactActionCreateResponse response = new BusinessArtifactActionCreateResponse();
            response.setBusinessArtifactAction(businessArtifactAction);

            return response;
        } catch (Exception e) {
            throw createApplicationFailure(e);
        }
    }

    @Nonnull
    @Override
    public BusinessArtifactActionRetrieveResponse retrieveBusinessArtifactAction(@Nonnull BusinessArtifactActionRetrieveRequest request) {
        try {
            validateBusinessArtifactActionRetrieveRequest(request);

            BusinessArtifactAction businessArtifactAction = this.businessArtifactOperations.retrieveBusinessArtifactAction(
                request.getBusinessArtifactId(),
                request.getBusinessArtifactActionId()
            );

            BusinessArtifactActionRetrieveResponse response = new BusinessArtifactActionRetrieveResponse();
            response.setBusinessArtifactAction(businessArtifactAction);

            return response;
        } catch (Exception e) {
            throw createApplicationFailure(e);
        }
    }

    @Nonnull
    @Override
    public BusinessArtifactActionCancelResponse cancelBusinessArtifactAction(@Nonnull BusinessArtifactActionCancelRequest request) {
        try {
            validateBusinessArtifactActionCancelRequest(request);

            BusinessArtifactAction businessArtifactAction = this.businessArtifactOperations.cancelBusinessArtifactAction(
                request.getBusinessArtifactId(),
                request.getBusinessArtifactActionId()
            );

            BusinessArtifactActionCancelResponse response = new BusinessArtifactActionCancelResponse();
            response.setBusinessArtifactAction(businessArtifactAction);

            return response;
        } catch (Exception e) {
            throw createApplicationFailure(e);
        }
    }

    @Nonnull
    @Override
    public BusinessArtifactActionCreateArtifactPrepareResponse prepareBusinessArtifactActionCreateArtifact(
        @Nonnull BusinessArtifactActionCreateArtifactPrepareRequest request
    ) {
        try {
            validateBusinessArtifactActionCreateArtifactPrepareRequest(request);

            BusinessArtifactActionCreateArtifactPrepareParams params =
                new BusinessArtifactActionCreateArtifactPrepareParams().setBusinessArtifactActionDefinitionCode(
                    request.getBusinessArtifactActionDefinitionCode()
                );

            BusinessArtifactActionCreateArtifactPrepare prepare =
                this.businessArtifactOperations.prepareBusinessArtifactActionCreateArtifact(request.getBusinessArtifactId(), params);

            BusinessArtifactActionCreateArtifactPrepareResponse response = new BusinessArtifactActionCreateArtifactPrepareResponse();
            response.setBusinessArtifactActionCreateArtifactPrepare(prepare);

            return response;
        } catch (Exception e) {
            throw createApplicationFailure(e);
        }
    }

    @Nonnull
    @Override
    public BusinessArtifactActionStartProcessPrepareResponse prepareBusinessArtifactActionStartProcess(
        @Nonnull BusinessArtifactActionStartProcessPrepareRequest request
    ) {
        try {
            validateBusinessArtifactActionStartProcessPrepareRequest(request);

            BusinessArtifactActionStartProcessPrepareParams params =
                new BusinessArtifactActionStartProcessPrepareParams().setBusinessArtifactActionDefinitionCode(
                    request.getBusinessArtifactActionDefinitionCode()
                );

            BusinessArtifactActionStartProcessPrepare prepare = this.businessArtifactOperations.prepareBusinessArtifactActionStartProcess(
                request.getBusinessArtifactId(),
                params
            );

            BusinessArtifactActionStartProcessPrepareResponse response = new BusinessArtifactActionStartProcessPrepareResponse();
            response.setBusinessArtifactActionStartProcessPrepare(prepare);

            return response;
        } catch (Exception e) {
            throw createApplicationFailure(e);
        }
    }

    @Nonnull
    @Override
    public BusinessArtifactFeedItemCreateResponse createBusinessArtifactFeedItem(@Nonnull BusinessArtifactFeedItemCreateRequest request) {
        try {
            validateBusinessArtifactFeedItemCreateRequest(request);

            BusinessArtifactFeedItemCreateParams params = new BusinessArtifactFeedItemCreateParams()
                .setId(request.getId())
                .setType(request.getType())
                .setTenantId(request.getTenantId())
                .setBusinessArtifactDefinitionId(request.getBusinessArtifactDefinitionId())
                .setApplicationCode(request.getApplicationCode())
                .setBusinessArtifactDefinitionCode(request.getBusinessArtifactDefinitionCode())
                .setBusinessArtifactFeedItemThreadId(request.getBusinessArtifactFeedItemThreadId())
                .setStatus(request.getStatus())
                .setProgress(request.getProgress())
                .setThread(request.getThread())
                .setMessage(request.getMessage());

            BusinessArtifactFeedItem businessArtifactFeedItem = this.businessArtifactOperations.createBusinessArtifactFeedItem(params);

            BusinessArtifactFeedItemCreateResponse response = new BusinessArtifactFeedItemCreateResponse();
            response.setBusinessArtifactFeedItem(businessArtifactFeedItem);

            return response;
        } catch (Exception e) {
            throw createApplicationFailure(e);
        }
    }

    @Nonnull
    @Override
    public BusinessArtifactFeedItemRetrieveResponse retrieveBusinessArtifactFeedItem(
        @Nonnull BusinessArtifactFeedItemRetrieveRequest request
    ) {
        try {
            validateBusinessArtifactFeedItemRetrieveRequest(request);

            BusinessArtifactFeedItem businessArtifactFeedItem = this.businessArtifactOperations.retrieveBusinessArtifactFeedItem(
                request.getBusinessArtifactFeedItemId()
            );

            BusinessArtifactFeedItemRetrieveResponse response = new BusinessArtifactFeedItemRetrieveResponse();
            response.setBusinessArtifactFeedItem(businessArtifactFeedItem);

            return response;
        } catch (Exception e) {
            throw createApplicationFailure(e);
        }
    }

    @Nonnull
    @Override
    public BusinessArtifactFeedItemUpdateResponse updateBusinessArtifactFeedItem(@Nonnull BusinessArtifactFeedItemUpdateRequest request) {
        try {
            validateBusinessArtifactFeedItemUpdateRequest(request);

            BusinessArtifactFeedItemUpdateParams params = new BusinessArtifactFeedItemUpdateParams()
                .setStatus(request.getStatus())
                .setProgress(request.getProgress())
                .setThread(request.getThread())
                .setMessage(request.getMessage());

            BusinessArtifactFeedItem businessArtifactFeedItem = this.businessArtifactOperations.updateBusinessArtifactFeedItem(
                request.getBusinessArtifactFeedItemId(),
                params
            );

            BusinessArtifactFeedItemUpdateResponse response = new BusinessArtifactFeedItemUpdateResponse();
            response.setBusinessArtifactFeedItem(businessArtifactFeedItem);

            return response;
        } catch (Exception e) {
            throw createApplicationFailure(e);
        }
    }
}
