package com.atm.util;

public class ATMUtil {
	 
    private int balance = 0;
    private int dailyLimit = Integer.MAX_VALUE; // no limit by default
    private int withdrawnToday = 0;
    private boolean enforceHundredMultiple = true;
 
    // --- Configuration ---
 
    public void setBalance(int balance) {
        this.balance = Math.max(0, balance);
    }
 
    public int getBalance() {
        return balance;
    }
 
    /** Enable a daily limit; zero/negative disables it. */
    public void setDailyLimit(int limit) {
        this.dailyLimit = (limit > 0) ? limit : Integer.MAX_VALUE;
    }
 
    /** Toggle enforcing multiple-of-100 rule. */
    public void setEnforceHundredMultiple(boolean enforce) {
        this.enforceHundredMultiple = enforce;
    }
 
    /** Simulate start of a new day. */
    public void resetDay() {
        withdrawnToday = 0;
    }
 
    // --- Core Operation ---
 
    public TransactionResult attemptWithdraw(int amount) {
        if (amount <= 0) {
            return fail("Amount must be positive");
        }
        if (enforceHundredMultiple && (amount % 100 != 0)) {
            return fail("Invalid denomination (must be multiple of 100)");
        }
        if (amount > balance) {
            return fail("Insufficient funds");
        }
        if ((withdrawnToday + amount) > dailyLimit) {
            return fail("Exceeds daily limit");
        }
 
        balance -= amount;
        withdrawnToday += amount;
        return success(balance);
    }
 
    // --- Helpers ---
 
    private TransactionResult success(int newBalance) {
        return new TransactionResult(true, newBalance, null);
    }
 
    private TransactionResult fail(String reason) {
        return new TransactionResult(false, balance, reason);
    }
 
    // --- DTO ---
 
    public static class TransactionResult {
        public final boolean success;
        public final int newBalance;
        public final String message;
 
        public TransactionResult(boolean success, int newBalance, String message) {
            this.success = success;
            this.newBalance = newBalance;
            this.message = message;
        }
    }
}