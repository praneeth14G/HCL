package com.praneeth.fakestore.dto;

import com.fasterxml.jackson.annotation.JsonInclude;

import java.time.LocalDateTime;
import java.util.Map;

// errors is only sent for validation failures
public record ApiError(LocalDateTime timestamp, int status, String error, String message, String path,
                       @JsonInclude(JsonInclude.Include.NON_EMPTY) Map<String, String> errors) {
}
