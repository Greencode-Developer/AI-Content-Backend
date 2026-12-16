package com.ai_content.common.error;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum ErrorCode {
    // Sample
    SAMPLE_ERROR("SAMPLE", "Sample Error Message"),

    // Common
    METHOD_ARGUMENT_TYPE_MISMATCH("COMMON-001", "Method argument type mismatch"),
    METHOD_NOT_ALLOWED("COMMON-003", "Method not allowed"),
    INTERNAL_SERVER_ERROR("COMMON-500", "Internal server error"),

    // User Auth
    USER_TOKEN_INVALID("AUTH-001", "Invalid token"),
    USER_TOKEN_EXPIRED("AUTH-002", "Token expired"),
    USER_UNAUTHORIZED("AUTH-003","Unauthorized"),
    USER_FORBIDDEN("AUTH-004","FORBIDDEN" ),
    USER_NOTFOUND("AUTH-005","NOTFOUND" ),
    USER_INVALID_PASSWORD("AUTH-006", "USER_INVALID_PASSWORD"),
    EMAIL_ALREADY_EXISTS("AUTH-007","EMAIL_ALREADY_EXISTS"),

    // Persona
    PERSONA_NOT_FOUND("PERSONA-001", "Persona not found"),
    PERSONA_FORBIDDEN("PERSONA-002", "You do not have permission to access this persona"),

    // Channel
    CHANNEL_NOT_FOUND("CHANNEL-001", "Channel not found"),
    CHANNEL_URL_ALREADY_EXISTS("CHANNEL-002", "Channel URL already exists"),
    FOLLOWED_CHANNEL_NOT_FOUND("FOLLOWED-CHANNEL-001", "Followed channel not found"),
    FOLLOWED_CHANNEL_URL_ALREADY_EXISTS("FOLLOWED-CHANNEL-002", "Followed channel URL already exists");

    private final String code;

    private final String message;

}