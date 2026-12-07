/**
 * Application layer of the identity module: use cases such as creating a user
 * or assigning a role.
 * <p>
 * Owns transactions and coordinates the domain. Internal: depends only on
 * {@code identity.domain}.
 */
package com.berina.fitflow.identity.application;