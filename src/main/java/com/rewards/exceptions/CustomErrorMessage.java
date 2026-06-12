package com.rewards.exceptions;

import lombok.Data;

import java.time.LocalDateTime;

/*
 * This class is used to represent the error message that will be returned
 *  to the client when an exception is thrown.
 * It contains the error message, the status code and the timestamp of when the error occurred.
 */
@Data
public class CustomErrorMessage {

    private String message;
    private int statusCode;
    private LocalDateTime timestamp;

    public CustomErrorMessage(String message, int statusCode, LocalDateTime timestamp) {
        super();
        this.message = message;
        this.statusCode = statusCode;
        this.timestamp = timestamp;
    }


}
