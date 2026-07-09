package com.gws.project_crew_management.exception;

import lombok.Getter;

@Getter
public class BadRequestException extends RuntimeException {
    private final String path;

    public BadRequestException(String message) {
        super(message);
        this.path = null;
    }

    public BadRequestException(String message, String path) {
        super(message);
        this.path = path;
    }
}