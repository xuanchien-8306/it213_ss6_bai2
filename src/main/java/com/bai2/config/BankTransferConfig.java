package com.bai2.config;

import com.bai2.dto.TransferRequest;
import com.bai2.dto.TransferResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Description;

import java.math.BigDecimal;
import java.util.UUID;
import java.util.function.Function;

@Configuration
public class BankTransferConfig {

    private static final Logger log = LoggerFactory.getLogger(BankTransferConfig.class);
    private static final BigDecimal MOCK_ACCOUNT_BALANCE = new BigDecimal("10000000.0");

    @Bean
    @Description("Thực hiện giao dịch chuyển khoản ngân hàng. " +
            "Công cụ này nhận vào thông tin chuyển khoản bao gồm: ID tài khoản nguồn (senderAccountId), " +
            "số tài khoản nhận (receiverAccountNumber), mã ngân hàng nhận (bankCode), " +
            "số tiền (amount) và nội dung (description). " +
            "Nó sẽ giao tiếp với Core Banking để thực hiện trừ tiền và trả về trạng thái giao dịch.")
    public Function<TransferRequest, TransferResponse> bankTransferTool(){
        return request -> {
            log.info(" AI Agent đang kích hoạt Tool 'bankTransferTool' với dữ liệu: {}", request);

            if (request.amount().compareTo(MOCK_ACCOUNT_BALANCE) > 0) {
                return new TransferResponse(null, "FAILED", "Giao dịch thất bại: Số dư tài khoản không đủ.");
            }

            String transactionId = "TXN-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
            return new TransferResponse(
                    transactionId,
                    "SUCCESS",
                    String.format("Chuyển khoản thành công %s VND tới số tài khoản %s tại ngân hàng %s.",
                            request.amount(), request.receiverAccountNumber(), request.bankCode())
            );
        };
    }
}