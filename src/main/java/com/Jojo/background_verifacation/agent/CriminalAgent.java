package com.Jojo.background_verifacation.agent;

import com.Jojo.background_verifacation.model.VerificationResult;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.LocalDateTime;

public class CriminalAgent implements VerificationAgent{

    private static final Logger log = LoggerFactory.getLogger(CriminalAgent.class);

    @Override
    public VerificationResult execute() {

        log.info("Criminal Verification Started");

        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            log.error("Error while executing Criminal Verification", e);
        }

        return new VerificationResult(
                getAgentName(),
                "PASS",
                "Criminal Verification completed successfully",
                false,
                java.time.LocalDateTime.now()
        );
    }

    @Override
    public String getAgentName() {
        return "Criminal Verification";
    }
}
