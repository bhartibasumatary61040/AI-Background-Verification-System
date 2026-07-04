package com.Jojo.background_verifacation.controller;

import com.Jojo.background_verifacation.model.FeedbackRequest;
import com.Jojo.background_verifacation.model.SmartReport;
import com.Jojo.background_verifacation.model.VerificationResult;
import com.Jojo.background_verifacation.report.ReportService;
import com.Jojo.background_verifacation.service.VerificationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class VerificationController {

    @Autowired
    private VerificationService verificationService;

    @Autowired
    ReportService reportService;

    @GetMapping("/verify")
    public List<VerificationResult> verify() {
        return verificationService.verifyAll();
    }

    @PostMapping ("/feedback")
    public VerificationResult feedback(@RequestBody FeedbackRequest request) {

        return verificationService.processFeedback(request.getFeedback());

    }
    @GetMapping("/report")
    public SmartReport report() {

        return reportService.generateReport();

    }
}
