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
import com.azure.core.annotation.PathParam;
import com.azure.core.annotation.Put;
import com.azure.core.annotation.QueryParam;
import com.azure.core.annotation.ReturnType;
import com.azure.core.annotation.ServiceInterface;
import com.azure.core.annotation.ServiceMethod;
import com.azure.core.annotation.UnexpectedResponseExceptionType;
import com.azure.core.http.rest.Response;
import com.azure.core.http.rest.RestProxy;
import com.azure.core.util.Context;
import com.azure.core.util.FluxUtil;
import com.kuflow.rest.model.Application;
import com.kuflow.rest.model.ApplicationPage;
import com.kuflow.rest.model.DefaultErrorException;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import java.util.stream.Collectors;
import reactor.core.publisher.Mono;

/**
 * An instance of this class provides access to all the operations defined in ApplicationOperations.
 */
public final class ApplicationOperationsImpl {

    /**
     * The proxy service used to perform REST calls.
     */
    private final ApplicationOperationsService service;

    /**
     * The service client containing this operation class.
     */
    private final KuFlowClientImpl client;

    /**
     * Initializes an instance of ApplicationOperationsImpl.
     *
     * @param client the instance of the service client containing this operation class.
     */
    ApplicationOperationsImpl(KuFlowClientImpl client) {
        this.service = RestProxy.create(ApplicationOperationsService.class, client.getHttpPipeline(), client.getSerializerAdapter());
        this.client = client;
    }

    /**
     * The interface defining all the services for KuFlowClientApplicationOperations to be used by the proxy service to
     * perform REST calls.
     */
    @Host("{$host}")
    @ServiceInterface(name = "KuFlowClientApplicationOperations")
    public interface ApplicationOperationsService {
        @Get("/applications")
        @ExpectedResponses({ 200 })
        @UnexpectedResponseExceptionType(DefaultErrorException.class)
        Mono<Response<ApplicationPage>> findApplications(
            @HostParam("$host") String host,
            @QueryParam("size") Integer size,
            @QueryParam("page") Integer page,
            @QueryParam(value = "sort", multipleQueryParams = true) List<String> sort,
            @QueryParam(value = "tenantId", multipleQueryParams = true) List<String> tenantId,
            @QueryParam(value = "applicationCode", multipleQueryParams = true) List<String> applicationCode,
            @HeaderParam("Accept") String accept,
            Context context
        );

        @Get("/applications")
        @ExpectedResponses({ 200 })
        @UnexpectedResponseExceptionType(DefaultErrorException.class)
        Response<ApplicationPage> findApplicationsSync(
            @HostParam("$host") String host,
            @QueryParam("size") Integer size,
            @QueryParam("page") Integer page,
            @QueryParam(value = "sort", multipleQueryParams = true) List<String> sort,
            @QueryParam(value = "tenantId", multipleQueryParams = true) List<String> tenantId,
            @QueryParam(value = "applicationCode", multipleQueryParams = true) List<String> applicationCode,
            @HeaderParam("Accept") String accept,
            Context context
        );

        @Get("/applications/{id}")
        @ExpectedResponses({ 200 })
        @UnexpectedResponseExceptionType(DefaultErrorException.class)
        Mono<Response<Application>> retrieveApplication(
            @HostParam("$host") String host,
            @PathParam("id") UUID id,
            @HeaderParam("Accept") String accept,
            Context context
        );

        @Get("/applications/{id}")
        @ExpectedResponses({ 200 })
        @UnexpectedResponseExceptionType(DefaultErrorException.class)
        Response<Application> retrieveApplicationSync(
            @HostParam("$host") String host,
            @PathParam("id") UUID id,
            @HeaderParam("Accept") String accept,
            Context context
        );

        @Put("/applications/{id}")
        @ExpectedResponses({ 200 })
        @UnexpectedResponseExceptionType(DefaultErrorException.class)
        Mono<Response<Application>> updateApplication(
            @HostParam("$host") String host,
            @PathParam("id") UUID id,
            @QueryParam("dryRun") Boolean dryRun,
            @BodyParam("application/json") Application application,
            @HeaderParam("Accept") String accept,
            Context context
        );

        @Put("/applications/{id}")
        @ExpectedResponses({ 200 })
        @UnexpectedResponseExceptionType(DefaultErrorException.class)
        Response<Application> updateApplicationSync(
            @HostParam("$host") String host,
            @PathParam("id") UUID id,
            @QueryParam("dryRun") Boolean dryRun,
            @BodyParam("application/json") Application application,
            @HeaderParam("Accept") String accept,
            Context context
        );
    }

    /**
     * Find the Applications that the credentials administer
     *
     * List the live Applications that the credentials used can update. Archived ones are not listed.
     *
     * Available sort query values: name, code.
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
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the response body along with {@link Response} on successful completion of {@link Mono}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Mono<Response<ApplicationPage>> findApplicationsWithResponseAsync(
        Integer size,
        Integer page,
        List<String> sort,
        List<UUID> tenantId,
        List<String> applicationCode
    ) {
        return FluxUtil.withContext(context -> findApplicationsWithResponseAsync(size, page, sort, tenantId, applicationCode, context));
    }

    /**
     * Find the Applications that the credentials administer
     *
     * List the live Applications that the credentials used can update. Archived ones are not listed.
     *
     * Available sort query values: name, code.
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
     * @param context The context to associate with this operation.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the response body along with {@link Response} on successful completion of {@link Mono}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Mono<Response<ApplicationPage>> findApplicationsWithResponseAsync(
        Integer size,
        Integer page,
        List<String> sort,
        List<UUID> tenantId,
        List<String> applicationCode,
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
        return service.findApplications(
            this.client.getHost(),
            size,
            page,
            sortConverted,
            tenantIdConverted,
            applicationCodeConverted,
            accept,
            context
        );
    }

    /**
     * Find the Applications that the credentials administer
     *
     * List the live Applications that the credentials used can update. Archived ones are not listed.
     *
     * Available sort query values: name, code.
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
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the response body on successful completion of {@link Mono}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Mono<ApplicationPage> findApplicationsAsync(
        Integer size,
        Integer page,
        List<String> sort,
        List<UUID> tenantId,
        List<String> applicationCode
    ) {
        return findApplicationsWithResponseAsync(size, page, sort, tenantId, applicationCode).flatMap(res ->
            Mono.justOrEmpty(res.getValue())
        );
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
     * @return the response body on successful completion of {@link Mono}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Mono<ApplicationPage> findApplicationsAsync() {
        final Integer size = null;
        final Integer page = null;
        final List<String> sort = null;
        final List<UUID> tenantId = null;
        final List<String> applicationCode = null;
        return findApplicationsWithResponseAsync(size, page, sort, tenantId, applicationCode).flatMap(res ->
            Mono.justOrEmpty(res.getValue())
        );
    }

    /**
     * Find the Applications that the credentials administer
     *
     * List the live Applications that the credentials used can update. Archived ones are not listed.
     *
     * Available sort query values: name, code.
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
     * @param context The context to associate with this operation.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the response body on successful completion of {@link Mono}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Mono<ApplicationPage> findApplicationsAsync(
        Integer size,
        Integer page,
        List<String> sort,
        List<UUID> tenantId,
        List<String> applicationCode,
        Context context
    ) {
        return findApplicationsWithResponseAsync(size, page, sort, tenantId, applicationCode, context).flatMap(res ->
            Mono.justOrEmpty(res.getValue())
        );
    }

    /**
     * Find the Applications that the credentials administer
     *
     * List the live Applications that the credentials used can update. Archived ones are not listed.
     *
     * Available sort query values: name, code.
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
     * @param context The context to associate with this operation.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the response body along with {@link Response}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Response<ApplicationPage> findApplicationsWithResponse(
        Integer size,
        Integer page,
        List<String> sort,
        List<UUID> tenantId,
        List<String> applicationCode,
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
        return service.findApplicationsSync(
            this.client.getHost(),
            size,
            page,
            sortConverted,
            tenantIdConverted,
            applicationCodeConverted,
            accept,
            context
        );
    }

    /**
     * Find the Applications that the credentials administer
     *
     * List the live Applications that the credentials used can update. Archived ones are not listed.
     *
     * Available sort query values: name, code.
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
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return the response.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public ApplicationPage findApplications(
        Integer size,
        Integer page,
        List<String> sort,
        List<UUID> tenantId,
        List<String> applicationCode
    ) {
        return findApplicationsWithResponse(size, page, sort, tenantId, applicationCode, Context.NONE).getValue();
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
        final Integer size = null;
        final Integer page = null;
        final List<String> sort = null;
        final List<UUID> tenantId = null;
        final List<String> applicationCode = null;
        return findApplicationsWithResponse(size, page, sort, tenantId, applicationCode, Context.NONE).getValue();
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
     * @return a whole Application: the business artifact definitions that it groups, live and in their order, and the
     * permissions of each one and of the Application along with {@link Response} on successful completion of
     * {@link Mono}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Mono<Response<Application>> retrieveApplicationWithResponseAsync(UUID id) {
        return FluxUtil.withContext(context -> retrieveApplicationWithResponseAsync(id, context));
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
     * @return a whole Application: the business artifact definitions that it groups, live and in their order, and the
     * permissions of each one and of the Application along with {@link Response} on successful completion of
     * {@link Mono}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Mono<Response<Application>> retrieveApplicationWithResponseAsync(UUID id, Context context) {
        final String accept = "application/json";
        return service.retrieveApplication(this.client.getHost(), id, accept, context);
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
     * @return a whole Application: the business artifact definitions that it groups, live and in their order, and the
     * permissions of each one and of the Application on successful completion of {@link Mono}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Mono<Application> retrieveApplicationAsync(UUID id) {
        return retrieveApplicationWithResponseAsync(id).flatMap(res -> Mono.justOrEmpty(res.getValue()));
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
     * @return a whole Application: the business artifact definitions that it groups, live and in their order, and the
     * permissions of each one and of the Application on successful completion of {@link Mono}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Mono<Application> retrieveApplicationAsync(UUID id, Context context) {
        return retrieveApplicationWithResponseAsync(id, context).flatMap(res -> Mono.justOrEmpty(res.getValue()));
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
     * @return a whole Application: the business artifact definitions that it groups, live and in their order, and the
     * permissions of each one and of the Application along with {@link Response}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Response<Application> retrieveApplicationWithResponse(UUID id, Context context) {
        final String accept = "application/json";
        return service.retrieveApplicationSync(this.client.getHost(), id, accept, context);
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
     * @return a whole Application: the business artifact definitions that it groups, live and in their order, and the
     * permissions of each one and of the Application.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Application retrieveApplication(UUID id) {
        return retrieveApplicationWithResponse(id, Context.NONE).getValue();
    }

    /**
     * Update an Application
     *
     * Replaces the Application with the one given, whole, as `GET` returns it, when the credentials used can update
     * it. Its `revision` has to be the one that the Application has now: otherwise the answer is a conflict (409),
     * because it changed after it was read. One equal to the one that the Application has changes nothing and is
     * not a conflict, whatever its revision.
     *
     * Strict, and all or nothing: a property that is not known, a value that is not valid or a change outside what
     * can be changed yet is a bad request (400) with one error for each, whose location is the JSON Pointer of the
     * change in the Application given, and nothing is applied.
     *
     * An Application has no draft: every change applies at once, for everyone who uses it. What can be changed yet:
     * - Its business artifact definitions (`businessArtifactDefinitions`): add them or change them. They are matched
     * by their `id`, and a new one comes with a new UUID that the client gives, at the end of the list.
     * - Of a business artifact definition, its form (its `valueDefinition`, but its `type`), its name, description
     * and icon, its actions (`actionDefinitions`), and its default filter and sort.
     * - Of the Application, its name, description and icon.
     *
     * Codes, `encrypted`, permissions (`rbacEntries`) and the order of the business artifact definitions do not
     * change. A new business artifact definition has no permissions. One that is left out is a bad request: nothing
     * is archived. The business artifacts that exist are not changed: they are checked against a changed form the
     * next time they are saved.
     *
     * With `dryRun`, nothing is applied, and the answer is the Application as it would be.
     *
     * @param id The resource ID.
     * @param application The whole Application, as it has to be.
     * @param dryRun When true, nothing is applied, and the answer is what it would be.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return a whole Application: the business artifact definitions that it groups, live and in their order, and the
     * permissions of each one and of the Application along with {@link Response} on successful completion of
     * {@link Mono}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Mono<Response<Application>> updateApplicationWithResponseAsync(UUID id, Application application, Boolean dryRun) {
        return FluxUtil.withContext(context -> updateApplicationWithResponseAsync(id, application, dryRun, context));
    }

    /**
     * Update an Application
     *
     * Replaces the Application with the one given, whole, as `GET` returns it, when the credentials used can update
     * it. Its `revision` has to be the one that the Application has now: otherwise the answer is a conflict (409),
     * because it changed after it was read. One equal to the one that the Application has changes nothing and is
     * not a conflict, whatever its revision.
     *
     * Strict, and all or nothing: a property that is not known, a value that is not valid or a change outside what
     * can be changed yet is a bad request (400) with one error for each, whose location is the JSON Pointer of the
     * change in the Application given, and nothing is applied.
     *
     * An Application has no draft: every change applies at once, for everyone who uses it. What can be changed yet:
     * - Its business artifact definitions (`businessArtifactDefinitions`): add them or change them. They are matched
     * by their `id`, and a new one comes with a new UUID that the client gives, at the end of the list.
     * - Of a business artifact definition, its form (its `valueDefinition`, but its `type`), its name, description
     * and icon, its actions (`actionDefinitions`), and its default filter and sort.
     * - Of the Application, its name, description and icon.
     *
     * Codes, `encrypted`, permissions (`rbacEntries`) and the order of the business artifact definitions do not
     * change. A new business artifact definition has no permissions. One that is left out is a bad request: nothing
     * is archived. The business artifacts that exist are not changed: they are checked against a changed form the
     * next time they are saved.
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
     * @return a whole Application: the business artifact definitions that it groups, live and in their order, and the
     * permissions of each one and of the Application along with {@link Response} on successful completion of
     * {@link Mono}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Mono<Response<Application>> updateApplicationWithResponseAsync(
        UUID id,
        Application application,
        Boolean dryRun,
        Context context
    ) {
        final String accept = "application/json";
        return service.updateApplication(this.client.getHost(), id, dryRun, application, accept, context);
    }

    /**
     * Update an Application
     *
     * Replaces the Application with the one given, whole, as `GET` returns it, when the credentials used can update
     * it. Its `revision` has to be the one that the Application has now: otherwise the answer is a conflict (409),
     * because it changed after it was read. One equal to the one that the Application has changes nothing and is
     * not a conflict, whatever its revision.
     *
     * Strict, and all or nothing: a property that is not known, a value that is not valid or a change outside what
     * can be changed yet is a bad request (400) with one error for each, whose location is the JSON Pointer of the
     * change in the Application given, and nothing is applied.
     *
     * An Application has no draft: every change applies at once, for everyone who uses it. What can be changed yet:
     * - Its business artifact definitions (`businessArtifactDefinitions`): add them or change them. They are matched
     * by their `id`, and a new one comes with a new UUID that the client gives, at the end of the list.
     * - Of a business artifact definition, its form (its `valueDefinition`, but its `type`), its name, description
     * and icon, its actions (`actionDefinitions`), and its default filter and sort.
     * - Of the Application, its name, description and icon.
     *
     * Codes, `encrypted`, permissions (`rbacEntries`) and the order of the business artifact definitions do not
     * change. A new business artifact definition has no permissions. One that is left out is a bad request: nothing
     * is archived. The business artifacts that exist are not changed: they are checked against a changed form the
     * next time they are saved.
     *
     * With `dryRun`, nothing is applied, and the answer is the Application as it would be.
     *
     * @param id The resource ID.
     * @param application The whole Application, as it has to be.
     * @param dryRun When true, nothing is applied, and the answer is what it would be.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return a whole Application: the business artifact definitions that it groups, live and in their order, and the
     * permissions of each one and of the Application on successful completion of {@link Mono}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Mono<Application> updateApplicationAsync(UUID id, Application application, Boolean dryRun) {
        return updateApplicationWithResponseAsync(id, application, dryRun).flatMap(res -> Mono.justOrEmpty(res.getValue()));
    }

    /**
     * Update an Application
     *
     * Replaces the Application with the one given, whole, as `GET` returns it, when the credentials used can update
     * it. Its `revision` has to be the one that the Application has now: otherwise the answer is a conflict (409),
     * because it changed after it was read. One equal to the one that the Application has changes nothing and is
     * not a conflict, whatever its revision.
     *
     * Strict, and all or nothing: a property that is not known, a value that is not valid or a change outside what
     * can be changed yet is a bad request (400) with one error for each, whose location is the JSON Pointer of the
     * change in the Application given, and nothing is applied.
     *
     * An Application has no draft: every change applies at once, for everyone who uses it. What can be changed yet:
     * - Its business artifact definitions (`businessArtifactDefinitions`): add them or change them. They are matched
     * by their `id`, and a new one comes with a new UUID that the client gives, at the end of the list.
     * - Of a business artifact definition, its form (its `valueDefinition`, but its `type`), its name, description
     * and icon, its actions (`actionDefinitions`), and its default filter and sort.
     * - Of the Application, its name, description and icon.
     *
     * Codes, `encrypted`, permissions (`rbacEntries`) and the order of the business artifact definitions do not
     * change. A new business artifact definition has no permissions. One that is left out is a bad request: nothing
     * is archived. The business artifacts that exist are not changed: they are checked against a changed form the
     * next time they are saved.
     *
     * With `dryRun`, nothing is applied, and the answer is the Application as it would be.
     *
     * @param id The resource ID.
     * @param application The whole Application, as it has to be.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return a whole Application: the business artifact definitions that it groups, live and in their order, and the
     * permissions of each one and of the Application on successful completion of {@link Mono}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Mono<Application> updateApplicationAsync(UUID id, Application application) {
        final Boolean dryRun = null;
        return updateApplicationWithResponseAsync(id, application, dryRun).flatMap(res -> Mono.justOrEmpty(res.getValue()));
    }

    /**
     * Update an Application
     *
     * Replaces the Application with the one given, whole, as `GET` returns it, when the credentials used can update
     * it. Its `revision` has to be the one that the Application has now: otherwise the answer is a conflict (409),
     * because it changed after it was read. One equal to the one that the Application has changes nothing and is
     * not a conflict, whatever its revision.
     *
     * Strict, and all or nothing: a property that is not known, a value that is not valid or a change outside what
     * can be changed yet is a bad request (400) with one error for each, whose location is the JSON Pointer of the
     * change in the Application given, and nothing is applied.
     *
     * An Application has no draft: every change applies at once, for everyone who uses it. What can be changed yet:
     * - Its business artifact definitions (`businessArtifactDefinitions`): add them or change them. They are matched
     * by their `id`, and a new one comes with a new UUID that the client gives, at the end of the list.
     * - Of a business artifact definition, its form (its `valueDefinition`, but its `type`), its name, description
     * and icon, its actions (`actionDefinitions`), and its default filter and sort.
     * - Of the Application, its name, description and icon.
     *
     * Codes, `encrypted`, permissions (`rbacEntries`) and the order of the business artifact definitions do not
     * change. A new business artifact definition has no permissions. One that is left out is a bad request: nothing
     * is archived. The business artifacts that exist are not changed: they are checked against a changed form the
     * next time they are saved.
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
     * @return a whole Application: the business artifact definitions that it groups, live and in their order, and the
     * permissions of each one and of the Application on successful completion of {@link Mono}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Mono<Application> updateApplicationAsync(UUID id, Application application, Boolean dryRun, Context context) {
        return updateApplicationWithResponseAsync(id, application, dryRun, context).flatMap(res -> Mono.justOrEmpty(res.getValue()));
    }

    /**
     * Update an Application
     *
     * Replaces the Application with the one given, whole, as `GET` returns it, when the credentials used can update
     * it. Its `revision` has to be the one that the Application has now: otherwise the answer is a conflict (409),
     * because it changed after it was read. One equal to the one that the Application has changes nothing and is
     * not a conflict, whatever its revision.
     *
     * Strict, and all or nothing: a property that is not known, a value that is not valid or a change outside what
     * can be changed yet is a bad request (400) with one error for each, whose location is the JSON Pointer of the
     * change in the Application given, and nothing is applied.
     *
     * An Application has no draft: every change applies at once, for everyone who uses it. What can be changed yet:
     * - Its business artifact definitions (`businessArtifactDefinitions`): add them or change them. They are matched
     * by their `id`, and a new one comes with a new UUID that the client gives, at the end of the list.
     * - Of a business artifact definition, its form (its `valueDefinition`, but its `type`), its name, description
     * and icon, its actions (`actionDefinitions`), and its default filter and sort.
     * - Of the Application, its name, description and icon.
     *
     * Codes, `encrypted`, permissions (`rbacEntries`) and the order of the business artifact definitions do not
     * change. A new business artifact definition has no permissions. One that is left out is a bad request: nothing
     * is archived. The business artifacts that exist are not changed: they are checked against a changed form the
     * next time they are saved.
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
     * @return a whole Application: the business artifact definitions that it groups, live and in their order, and the
     * permissions of each one and of the Application along with {@link Response}.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Response<Application> updateApplicationWithResponse(UUID id, Application application, Boolean dryRun, Context context) {
        final String accept = "application/json";
        return service.updateApplicationSync(this.client.getHost(), id, dryRun, application, accept, context);
    }

    /**
     * Update an Application
     *
     * Replaces the Application with the one given, whole, as `GET` returns it, when the credentials used can update
     * it. Its `revision` has to be the one that the Application has now: otherwise the answer is a conflict (409),
     * because it changed after it was read. One equal to the one that the Application has changes nothing and is
     * not a conflict, whatever its revision.
     *
     * Strict, and all or nothing: a property that is not known, a value that is not valid or a change outside what
     * can be changed yet is a bad request (400) with one error for each, whose location is the JSON Pointer of the
     * change in the Application given, and nothing is applied.
     *
     * An Application has no draft: every change applies at once, for everyone who uses it. What can be changed yet:
     * - Its business artifact definitions (`businessArtifactDefinitions`): add them or change them. They are matched
     * by their `id`, and a new one comes with a new UUID that the client gives, at the end of the list.
     * - Of a business artifact definition, its form (its `valueDefinition`, but its `type`), its name, description
     * and icon, its actions (`actionDefinitions`), and its default filter and sort.
     * - Of the Application, its name, description and icon.
     *
     * Codes, `encrypted`, permissions (`rbacEntries`) and the order of the business artifact definitions do not
     * change. A new business artifact definition has no permissions. One that is left out is a bad request: nothing
     * is archived. The business artifacts that exist are not changed: they are checked against a changed form the
     * next time they are saved.
     *
     * With `dryRun`, nothing is applied, and the answer is the Application as it would be.
     *
     * @param id The resource ID.
     * @param application The whole Application, as it has to be.
     * @param dryRun When true, nothing is applied, and the answer is what it would be.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return a whole Application: the business artifact definitions that it groups, live and in their order, and the
     * permissions of each one and of the Application.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Application updateApplication(UUID id, Application application, Boolean dryRun) {
        return updateApplicationWithResponse(id, application, dryRun, Context.NONE).getValue();
    }

    /**
     * Update an Application
     *
     * Replaces the Application with the one given, whole, as `GET` returns it, when the credentials used can update
     * it. Its `revision` has to be the one that the Application has now: otherwise the answer is a conflict (409),
     * because it changed after it was read. One equal to the one that the Application has changes nothing and is
     * not a conflict, whatever its revision.
     *
     * Strict, and all or nothing: a property that is not known, a value that is not valid or a change outside what
     * can be changed yet is a bad request (400) with one error for each, whose location is the JSON Pointer of the
     * change in the Application given, and nothing is applied.
     *
     * An Application has no draft: every change applies at once, for everyone who uses it. What can be changed yet:
     * - Its business artifact definitions (`businessArtifactDefinitions`): add them or change them. They are matched
     * by their `id`, and a new one comes with a new UUID that the client gives, at the end of the list.
     * - Of a business artifact definition, its form (its `valueDefinition`, but its `type`), its name, description
     * and icon, its actions (`actionDefinitions`), and its default filter and sort.
     * - Of the Application, its name, description and icon.
     *
     * Codes, `encrypted`, permissions (`rbacEntries`) and the order of the business artifact definitions do not
     * change. A new business artifact definition has no permissions. One that is left out is a bad request: nothing
     * is archived. The business artifacts that exist are not changed: they are checked against a changed form the
     * next time they are saved.
     *
     * With `dryRun`, nothing is applied, and the answer is the Application as it would be.
     *
     * @param id The resource ID.
     * @param application The whole Application, as it has to be.
     * @throws IllegalArgumentException thrown if parameters fail the validation.
     * @throws DefaultErrorException thrown if the request is rejected by server.
     * @throws RuntimeException all other wrapped checked exceptions if the request fails to be sent.
     * @return a whole Application: the business artifact definitions that it groups, live and in their order, and the
     * permissions of each one and of the Application.
     */
    @ServiceMethod(returns = ReturnType.SINGLE)
    public Application updateApplication(UUID id, Application application) {
        final Boolean dryRun = null;
        return updateApplicationWithResponse(id, application, dryRun, Context.NONE).getValue();
    }
}
