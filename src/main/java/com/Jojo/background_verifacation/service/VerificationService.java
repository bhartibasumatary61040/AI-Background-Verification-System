package com.Jojo.background_verifacation.service;

import com.Jojo.background_verifacation.agent.AddressAgent;
import com.Jojo.background_verifacation.agent.CriminalAgent;
import com.Jojo.background_verifacation.agent.FinancialAgent;
import com.Jojo.background_verifacation.agent.IdentityAgent;
import com.Jojo.background_verifacation.cache.CacheManager;
import com.Jojo.background_verifacation.model.VerificationResult;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletableFuture;

@Service
public class VerificationService {


        @Autowired
        private CacheManager cacheManager;
    public List<VerificationResult> verifyAll() {

        CompletableFuture<VerificationResult> identityFuture =
                CompletableFuture.supplyAsync(() -> {
                    VerificationResult cached = cacheManager.get("Identity");
                    if (cached != null) {
                        cached.setCached(true);
                        return cached;
                    }

                    VerificationResult result = new IdentityAgent().execute();
                    cacheManager.save("Identity", result);
                    return result;
                });

        CompletableFuture<VerificationResult> criminalFuture =
                CompletableFuture.supplyAsync(() -> {
                    VerificationResult cached = cacheManager.get("Criminal");
                    if (cached != null) {
                        cached.setCached(true);
                        return cached;
                    }

                    VerificationResult result = new CriminalAgent().execute();
                    cacheManager.save("Criminal", result);
                    return result;
                });

        CompletableFuture<VerificationResult> financialFuture =
                CompletableFuture.supplyAsync(() -> {
                    VerificationResult cached = cacheManager.get("Financial");
                    if (cached != null) {
                        cached.setCached(true);
                        return cached;
                    }

                    VerificationResult result = new FinancialAgent().execute();
                    cacheManager.save("Financial", result);
                    return result;
                });
        CompletableFuture<VerificationResult> addressFuture =
                CompletableFuture.supplyAsync(() -> {

                    VerificationResult cached = cacheManager.get("Address");

                    if (cached != null) {
                        cached.setCached(true);
                        return cached;
                    }

                    VerificationResult result = new AddressAgent().execute();
                    cacheManager.save("Address", result);

                    return result;
                });

        CompletableFuture.allOf(identityFuture, criminalFuture, financialFuture).join();

        List<VerificationResult> results = new ArrayList<>();
        results.add(identityFuture.join());
        results.add(criminalFuture.join());
        results.add(financialFuture.join());
        results.add(addressFuture.join());


        return results;

    }

    public VerificationResult processFeedback(String feedback) {

        if (feedback.toLowerCase().contains("address")) {

            VerificationResult result = new IdentityAgent().execute();

            cacheManager.save("Identity", result);

            return result;
        }

        if (feedback.toLowerCase().contains("criminal")) {

            VerificationResult result = new CriminalAgent().execute();

            cacheManager.save("Criminal", result);

            return result;
        }

        if (feedback.toLowerCase().contains("financial")) {

            VerificationResult result = new FinancialAgent().execute();

            cacheManager.save("Financial", result);

            return result;
        }

        return null;
    }
}
