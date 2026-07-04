package com.Jojo.background_verifacation.agent;

import com.Jojo.background_verifacation.model.VerificationResult;

public interface VerificationAgent {
    VerificationResult execute();

    String getAgentName();


}
