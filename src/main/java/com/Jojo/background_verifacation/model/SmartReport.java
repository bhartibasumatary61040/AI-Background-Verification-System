package com.Jojo.background_verifacation.model;
import java.util.List;

public class SmartReport {
    private String summary;

    private int riskScore;

    private List<VerificationResult> results;

    public SmartReport() {
    }

    public SmartReport(String summary, int riskScore,
                       List<VerificationResult> results) {

        this.summary = summary;
        this.riskScore = riskScore;
        this.results = results;

    }

    public String getSummary() {
        return summary;
    }

    public void setSummary(String summary) {
        this.summary = summary;
    }

    public int getRiskScore() {
        return riskScore;
    }

    public void setRiskScore(int riskScore) {
        this.riskScore = riskScore;
    }

    public List<VerificationResult> getResults() {
        return results;
    }

    public void setResults(List<VerificationResult> results) {
        this.results = results;
    }
}
