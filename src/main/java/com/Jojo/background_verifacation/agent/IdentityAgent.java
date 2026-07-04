package com.Jojo.background_verifacation.agent;

import com.Jojo.background_verifacation.model.VerificationResult;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.LocalDateTime;

public class IdentityAgent implements VerificationAgent{

    private static final Logger log = LoggerFactory.getLogger(IdentityAgent.class);

    @Override
    public VerificationResult execute() {

        log.info("Identity Verification Started");

        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            log.error("Error while executing Identity Verification", e);
        }

        VerificationResult result = new VerificationResult(
                getAgentName(),
                "PASS",
                "Identity Verification Completed Successfully",
                false,
                LocalDateTime.now()
        );

        log.info("Identity Verification Completed");

        return result;
    }

    @Override
    public String getAgentName() {
        return "Identity Verification";
    }
}
