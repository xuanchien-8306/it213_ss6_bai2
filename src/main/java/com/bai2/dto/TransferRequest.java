package com.bai2.dto;

import jakarta.validation.constraints.*;

import java.math.BigDecimal;

public record TransferRequest(
        @NotBlank(message = "ID tài khoản nguồn không được để trống")
        String senderAccountId,

        @NotBlank(message = "Số tài khoản người nhận không được để trống")
        String receiverAccountNumber,

        @NotBlank(message = "Mã ngân hàng không được để trống")
        @Pattern(regexp = "^(VCB|TCB|MB|BIDV|VPB|ACB|VIB)$", message = "Mã ngân hàng không hợp lệ (Ví dụ hỗ trợ: VCB, TCB, MB, BIDV,...)")
        String bankCode,

        @NotNull(message = "Số tiền chuyển khoản không được để trống")
        @DecimalMin(value = "10000.0", inclusive = false, message = "Số tiền chuyển khoản phải lớn hơn 10,000 VND")
        BigDecimal amount,

        @Size(max = 255, message = "Nội dung chuyển khoản tối đa 255 ký tự")
        String description
) {}