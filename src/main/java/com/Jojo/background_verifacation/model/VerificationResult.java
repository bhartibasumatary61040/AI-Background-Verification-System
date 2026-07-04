package com.Jojo.background_verifacation.model;
import java.time.LocalDateTime;

public class VerificationResult {

    private String agentName;
    private String status;
    private String message;
    private boolean cached;
    private LocalDateTime executionTime;

    public VerificationResult() {
    }

    public VerificationResult(String agentName, String status,
                              String message,
                              boolean cached,
                              LocalDateTime executionTime) {
        this.agentName = agentName;
        this.status = status;
        this.message = message;
        this.cached = cached;
        this.executionTime = executionTime;
    }

    public String getAgentName() {
        return agentName;
    }

    public void setAgentName(String agentName) {
        this.agentName = agentName;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public boolean isCached() {
        return cached;
    }

    public void setCached(boolean cached) {
        this.cached = cached;
    }

    public LocalDateTime getExecutionTime() {
        return executionTime;
    }

    public void setExecutionTime(LocalDateTime executionTime) {
        this.executionTime = executionTime;
    }
}

