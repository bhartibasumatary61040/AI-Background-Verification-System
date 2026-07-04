package com.Jojo.background_verifacation.report;

import com.Jojo.background_verifacation.model.SmartReport;
import com.Jojo.background_verifacation.model.VerificationResult;
import com.Jojo.background_verifacation.service.VerificationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ReportService {

    @Autowired
    private VerificationService verificationService;

    public SmartReport generateReport() {

        List<VerificationResult> results =
                verificationService.verifyAll();

        int riskScore = 0;

        for (VerificationResult result : results) {

            if ("PASS".equalsIgnoreCase(result.getStatus())) {
                riskScore += 10;
            } else {
                riskScore += 50;
            }
        }

//        SmartReport report = new SmartReport();
//
//        report.setSummary("Background Verification Completed Successfully");
//
//        report.setRiskScore(riskScore);
//
//        report.setResults(results);
//
//        return report;

        return new SmartReport(
                "Background Verification Completed",
                10,
                results
        );

    }
}
