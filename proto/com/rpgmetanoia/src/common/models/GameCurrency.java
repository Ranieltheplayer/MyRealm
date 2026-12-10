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

    public void genId(int id, String name) {
        generateId(id, name);
    }

    public Identity getIdentity() {
        return this.identity;
    }

    public Identity getId() {
        return getIdentity();
    }

    public int getCurrencyEquivalence() { return currencyEquivalence; }

    public int getEquivalence() {
        return getCurrencyEquivalence();
    }

    public double getCurrencyRatioTo(GameCurrency currency) {
        if (currency == null) {
            throw new IllegalArgumentException("Currency cannot be null.");
        }
        if (currency.currencyEquivalence <= 0 || currencyEquivalence <= 0) {
            throw new IllegalStateException("Both currency equivalences must be positive.");
        }
        return currencyEquivalence / (double) currency.currencyEquivalence;
    }

    public double getRatioTo(GameCurrency currency) {
        return getCurrencyRatioTo(currency);
    }

    public int getTotalCurrencyMaxAmount() { return totalCurrencyMaxAmount; }
    public int getOccupiedCurrencyAmount() { return occupiedCurrencyAmount; }
    public int getAvailableCurrencyAmount() { return calculateCurrentAvailableCurrencyAmount(); }

    public int getTotalMaxAmount() { return getTotalCurrencyMaxAmount(); }
    public int getOccupiedAmount() { return getOccupiedCurrencyAmount(); }
    public int getAvailableAmount() { return getAvailableCurrencyAmount(); }

    public void setCurrencyEquivalence(int newEquivalence) {
        if (newEquivalence <= 0) {
            throw new IllegalArgumentException("Currency equivalence must be positive.");
        }
        currencyEquivalence = newEquivalence;
    }

    public void setEquivalence(int newEquivalence) {
        setCurrencyEquivalence(newEquivalence);
    }

    public void setTotalCurrencyMaxAmount(int newAmount) {
        if (newAmount < 0 || newAmount < occupiedCurrencyAmount) {
            throw new IllegalArgumentException("Maximum amount cannot be less than the occupied amount.");
        }
        totalCurrencyMaxAmount = newAmount;
    }

    public void setTotalMaxAmount(int newAmount) {
        setTotalCurrencyMaxAmount(newAmount);
    }

    public void modifyCurrencyEquivalence(int modifier) {
        setCurrencyEquivalence(Math.addExact(currencyEquivalence, modifier));
    }

    public void modifyEquivalence(int modifier) {
        modifyCurrencyEquivalence(modifier);
    }

    public void modifyTotalCurrencyMaxAmount(int modifier) {
        setTotalCurrencyMaxAmount(Math.addExact(totalCurrencyMaxAmount, modifier));
    }

    public void modifyTotalMaxAmount(int modifier) {
        modifyTotalCurrencyMaxAmount(modifier);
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

    public void occupyAmount(int amount) {
        occupyCurrencyAmount(amount);
    }

    public boolean releaseCurrencyAmount(int amount) {
        if (amount < 0 || amount > occupiedCurrencyAmount) return false;
        occupiedCurrencyAmount -= amount;
        return true;
    }

    public void releaseAmount(int amount) {
        releaseCurrencyAmount(amount);
    }
}
