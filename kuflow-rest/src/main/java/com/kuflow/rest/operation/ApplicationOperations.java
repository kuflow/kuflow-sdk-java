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
import com.azure.core.util.Context;
import com.kuflow.rest.implementation.ApplicationOperationsImpl;
import com.kuflow.rest.implementation.KuFlowClientImpl;
import com.kuflow.rest.model.Application;
import com.kuflow.rest.model.ApplicationFindOptions;
import com.kuflow.rest.model.ApplicationPage;
import com.kuflow.rest.model.DefaultErrorException;
import java.util.List;
import java.util.UUID;

/**
 * An instance of this class provides access to all the operations defined in ApplicationOperations.
 */
public class ApplicationOperations {

    /** The service. */
    private final ApplicationOperationsImpl service;

    /**
     * Initializes an instance of ApplicationOperations.
     *
     * @param client the instance of the service client containing this operation class.
     */
    public ApplicationOperations(KuFlowClientImpl client) {
        this.service = client.getApplicationOperations();
    }

    /**
     * Find the Applications that the credentials administer
     *
     * List the live Applications that the credentials used can update. Archived ones are not listed.
     *
     * Available sort query values: name, code.
     *
     * @param options The options parameters.
     * @param context The context to associate with this operation.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the response body along with {@link Response}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Response<ApplicationPage> findApplicationsWithResponse(ApplicationFindOptions options, Context context) {
        options = options != null ? options : new ApplicationFindOptions();

        Integer size = options.getSize();
        Integer page = options.getPage();
        List<String> sort = !options.getSorts().isEmpty() ? options.getSorts() : null;
        List<UUID> tenantId = !options.getTenantIds().isEmpty() ? options.getTenantIds() : null;
        List<String> applicationCode = !options.getApplicationCodes().isEmpty() ? options.getApplicationCodes() : null;

        return this.service.findApplicationsWithResponse(size, page, sort, tenantId, applicationCode, context);
    }

    /**
     * Find the Applications that the credentials administer
     *
     * List the live Applications that the credentials used can update. Archived ones are not listed.
     *
     * Available sort query values: name, code.
     *
     * @param options The options parameters.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the response.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public ApplicationPage findApplications(ApplicationFindOptions options) {
        return this.findApplicationsWithResponse(options, Context.NONE).getValue();
    }

    /**
     * Find the Applications that the credentials administer
     *
     * List the live Applications that the credentials used can update. Archived ones are not listed.
     *
     * Available sort query values: name, code.
     *
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the response.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public ApplicationPage findApplications() {
        return this.findApplicationsWithResponse(null, Context.NONE).getValue();
    }

    /**
     * Get an Application by ID
     *
     * Returns the whole Application when the credentials used can update it: its live business artifact definitions,
     * in their order, each one with its form, its actions, its default filter and sort, and its permissions; and the
     * permissions of the Application. An archived one is not found.
     *
     * @param id The resource ID.
     * @param context The context to associate with this operation.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the response body along with {@link Response}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Response<Application> retrieveApplicationWithResponse(UUID id, Context context) {
        return this.service.retrieveApplicationWithResponse(id, context);
    }

    /**
     * Get an Application by ID
     *
     * Returns the whole Application when the credentials used can update it: its live business artifact definitions,
     * in their order, each one with its form, its actions, its default filter and sort, and its permissions; and the
     * permissions of the Application. An archived one is not found.
     *
     * @param id The resource ID.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the response.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Application retrieveApplication(UUID id) {
        return this.retrieveApplicationWithResponse(id, Context.NONE).getValue();
    }

    /**
     * Update an Application
     *
     * Replaces the Application with the one given, whole, as `retrieveApplication` returns it, when the credentials
     * used can update it. Its `revision` has to be the one that the Application has now: otherwise the answer is a
     * conflict (409), because it changed after it was read. One equal to the one that the Application has changes
     * nothing and is not a conflict, whatever its revision.
     *
     * Strict, and all or nothing: a property that is not known, a value that is not valid or a change outside what can
     * be changed yet is a bad request (400) with one error for each, whose location is the JSON Pointer of the change in
     * the Application given, and nothing is applied.
     *
     * An Application has no draft: every change applies at once, for everyone who uses it. What can be changed yet:
     * - Its business artifact definitions (`businessArtifactDefinitions`): add them or change them. They are matched by
     *   their `id`, and a new one comes with a new UUID that the client gives, at the end of the list.
     * - Of a business artifact definition, its form (its `valueDefinition`, but its `type`), its name, description and
     *   icon, its actions (`actionDefinitions`), and its default filter and sort.
     * - Of the Application, its name, description and icon.
     *
     * Codes, `encrypted`, permissions (`rbacEntries`) and the order of the business artifact definitions do not change.
     * A new business artifact definition has no permissions. One that is left out is a bad request: nothing is
     * archived. The business artifacts that exist are not changed: they are checked against a changed form the next
     * time they are saved.
     *
     * With `dryRun`, nothing is applied, and the answer is the Application as it would be.
     *
     * @param id The resource ID.
     * @param application The whole Application, as it has to be.
     * @param dryRun When true, nothing is applied, and the answer is what it would be.
     * @param context The context to associate with this operation.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the response body along with {@link Response}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Response<Application> updateApplicationWithResponse(UUID id, Application application, Boolean dryRun, Context context) {
        return this.service.updateApplicationWithResponse(id, application, dryRun, context);
    }

    /**
     * Update an Application
     *
     * Replaces the Application with the one given, or, with `dryRun`, answers it as it would be without applying
     * anything.
     *
     * @param id The resource ID.
     * @param application The whole Application, as it has to be.
     * @param dryRun When true, nothing is applied, and the answer is what it would be.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the response.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Application updateApplication(UUID id, Application application, boolean dryRun) {
        return this.updateApplicationWithResponse(id, application, dryRun, Context.NONE).getValue();
    }

    /**
     * Update an Application
     *
     * Replaces the Application with the one given. Every change applies at once, for everyone who uses it.
     *
     * @param id The resource ID.
     * @param application The whole Application, as it has to be.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the response.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Application updateApplication(UUID id, Application application) {
        return this.updateApplicationWithResponse(id, application, null, Context.NONE).getValue();
    }
}
