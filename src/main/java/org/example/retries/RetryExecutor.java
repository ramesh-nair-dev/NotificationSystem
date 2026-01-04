package org.example.retries;

import java.util.function.Supplier;

public class RetryExecutor {
    private final int maxRetries;

    public RetryExecutor(int maxRetries) {
        this.maxRetries = maxRetries;
    }

    public boolean execute(Supplier<Boolean> operation) {
        for (int attempt = 1; attempt <= maxRetries; attempt++) {
            if (operation.get()) {
                return true;
            }
        }
        return false;
    }
}
