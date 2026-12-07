/**
 * Web layer of the identity module: REST controllers and their request/response DTOs.
 * <p>
 * Handles HTTP only (paths, status codes, input format) and delegates all work to
 * the application layer. Internal: depends only on {@code identity.application}.
 */
package com.berina.fitflow.identity.api;