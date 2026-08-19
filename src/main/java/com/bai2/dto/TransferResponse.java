package com.bai2.dto;

public record TransferResponse(
        String transactionId,
        String status, // SUCCESS, FAILED
        String message
) {}