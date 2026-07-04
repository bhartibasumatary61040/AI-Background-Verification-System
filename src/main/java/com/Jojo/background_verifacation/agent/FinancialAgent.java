package com.Jojo.background_verifacation.agent;

import com.Jojo.background_verifacation.model.VerificationResult;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.LocalDateTime;

public class FinancialAgent implements VerificationAgent {
    private static final Logger log = LoggerFactory.getLogger(FinancialAgent.class);

    @Override
    public VerificationResult execute() {

        log.info("Financial Verification Started");

        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            log.error("Error while executing Financial Verification", e);
        }

        return new VerificationResult(
                getAgentName(),
                "PASS",
                "Financial Verification completed successfully",
                false,
                LocalDateTime.now()
        );
    }

    @Override
    public String getAgentName() {
        return "Financial Verification";
    }
}