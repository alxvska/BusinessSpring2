package org.barakholka.dto;

import java.time.LocalDateTime;

public class ErrorResponse {
    private int status;
    private String response;
    private LocalDateTime timeStamp;

    public ErrorResponse (int status, String response) {
        this.status = status;
        this.response = response;
        this.timeStamp = LocalDateTime.now();
    }


    public String getResponse () {
        return response;
    }
    public int getStatus () {
        return status;
    }
    public LocalDateTime getTimeStamp () {
        return timeStamp;
    }
}
