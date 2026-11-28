package com.drdonut.modules;

public record ConfigImportResult(boolean success, String resultMessage) {

    public boolean ok() {
        return this.success;
    }

    public String message() {
        return this.resultMessage;
    }
}
