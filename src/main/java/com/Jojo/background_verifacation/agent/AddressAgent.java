package com.Jojo.background_verifacation.agent;

import com.Jojo.background_verifacation.model.VerificationResult;

import java.time.LocalDateTime;

public class AddressAgent  implements VerificationAgent {

    @Override
    public VerificationResult execute() {

        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        return new VerificationResult(
                getAgentName(),
                "PASS",
                "Address Verification Completed Successfully",
                false,
                LocalDateTime.now()
        );
    }

    @Override
    public String getAgentName() {
        return "Address Verification";
    }
}
