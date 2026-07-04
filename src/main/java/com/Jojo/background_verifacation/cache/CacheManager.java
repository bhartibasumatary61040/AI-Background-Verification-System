package com.Jojo.background_verifacation.cache;

import com.Jojo.background_verifacation.model.VerificationResult;
import org.springframework.stereotype.Component;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Component
public class CacheManager {

    private final ConcurrentHashMap<String, VerificationResult> cache =
            new ConcurrentHashMap<>();

    public void save(String key, VerificationResult result) {
        cache.put(key, result);
    }

    public VerificationResult get(String key) {
        return cache.get(key);
    }

    public boolean contains(String key) {
        return cache.containsKey(key);
    }

    public void remove(String key) {
        cache.remove(key);
    }

    public void clear() {
        cache.clear();
    }
}
