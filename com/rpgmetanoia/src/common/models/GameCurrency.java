package com.rpgmetanoia.src.common.models;

import com.rpgmetanoia.src.models.Identity;

public class GameCurrency {
    public final Identity identity = new Identity();

    private int currencyEquivalence;
    private int totalCurrencyMaxAmount;
    private int occupiedCurrencyAmount;

    private void generateIdentity(int id, String name) {
        identity.setId(id);
        identity.setName(name);
    }

    public void generateId(int id, String name) {
        generateIdentity(id, name);
    }

    public Identity getIdentity() {
        return this.identity;
    }

    public int getCurrencyEquivalence() { return currencyEquivalence; }

    public double getCurrencyRatioTo(GameCurrency currency) {
        if (currency == null) {
            throw new IllegalArgumentException("Currency cannot be null.");
        }
        if (currency.currencyEquivalence <= 0 || currencyEquivalence <= 0) {
            throw new IllegalStateException("Both currency equivalences must be positive.");
        }
        return currencyEquivalence / (double) currency.currencyEquivalence;
    }

    public int getTotalCurrencyMaxAmount() { return totalCurrencyMaxAmount; }
    public int getOccupiedCurrencyAmount() { return occupiedCurrencyAmount; }
    public int getAvailableCurrencyAmount() { return calculateCurrentAvailableCurrencyAmount(); }

    public void setCurrencyEquivalence(int newEquivalence) {
        if (newEquivalence <= 0) {
            throw new IllegalArgumentException("Currency equivalence must be positive.");
        }
        currencyEquivalence = newEquivalence;
    }

    public void setTotalCurrencyMaxAmount(int newAmount) {
        if (newAmount < 0 || newAmount < occupiedCurrencyAmount) {
            throw new IllegalArgumentException("Maximum amount cannot be less than the occupied amount.");
        }
        totalCurrencyMaxAmount = newAmount;
    }

    public void modifyCurrencyEquivalence(int modifier) {
        setCurrencyEquivalence(Math.addExact(currencyEquivalence, modifier));
    }

    public void modifyTotalCurrencyMaxAmount(int modifier) {
        setTotalCurrencyMaxAmount(Math.addExact(totalCurrencyMaxAmount, modifier));
    }

    public int calculateCurrentAvailableCurrencyAmount() {
        return totalCurrencyMaxAmount - occupiedCurrencyAmount;
    }

    public boolean checkIfCanOccupyAmount(int amount) {
        return amount >= 0 && amount <= calculateCurrentAvailableCurrencyAmount();
    }

    public boolean occupyCurrencyAmount(int amount) {
        if (!checkIfCanOccupyAmount(amount)) return false;
        occupiedCurrencyAmount += amount;
        return true;
    }

    public boolean releaseCurrencyAmount(int amount) {
        if (amount < 0 || amount > occupiedCurrencyAmount) return false;
        occupiedCurrencyAmount -= amount;
        return true;
    }
}
