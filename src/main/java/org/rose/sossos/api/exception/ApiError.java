package org.rose.sossos.api.exception;

import java.time.Instant;

/** A compact, stable error format returned by the REST API. */
public record ApiError(
        Instant timestamp,
        int status,
        String error,
        String message
) {
}
