package com.foodie.util;

public final class ErrorMessages {

    private ErrorMessages() {
    }

    public static final String FAILED_TO_CREATE_ORDER = "Failed to create order";
    public static final String INVALID_ORDER_ID = "Order id must be a positive number";
    public static final String ORDER_NOT_FOUND_WITH_ID = "Order not found with id: %s";
    public static final String FAILED_TO_SAVE_ORDER = "Failed to save order: %s";

    public static final String INVALID_REQUEST_BODY = "Invalid request body";
    public static final String INTERNAL_SERVER_ERROR = "Internal server error";
    public static final String BAD_REQUEST = "Bad Request";
    public static final String UNEXPECTED_ERROR_CONTACT_SUPPORT = "An unexpected error occurred. Please contact support.";
}


