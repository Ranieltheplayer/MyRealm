package com.rpgmetanoia.src.models.gamecurrency;

import com.rpgmetanoia.src.common.models.GameCurrency;
import com.rpgmetanoia.src.models.Identity;
import com.rpgmetanoia.src.blueprints.models.gamecurrency.*;

public class UsedDiamond extends GameCurrency 
implements 
Accessable,
Bankable,
Obtainable,
Tradable,
Transferrable,
Usable
{

    public UsedDiamond() {}

    public void genId(int id, String name) {
        generateId(id, name);
    }
    public Identity getId() {
        return getIdentity();
    }

    public int getEquivalence() { 
        return getCurrencyEquivalence(); 
    }
    public double getRatioTo(GameCurrency currency) {
        return getCurrencyRatioTo(currency);
    }

    public int getTotalMaxAmount() { return getTotalCurrencyMaxAmount(); }
    public int getOccupiedAmount() { return getOccupiedCurrencyAmount(); }
    public int getAvailableAmount() { return getAvailableCurrencyAmount(); }

    public void setEquivalence(int newEquivalence) {
        setCurrencyEquivalence(newEquivalence);
    }
    public void setTotalMaxAmount(int newAmount) {
        setTotalCurrencyMaxAmount(newAmount);
    }
    public void modifyEquivalence(int modifier) {
        modifyCurrencyEquivalence(modifier);
    }
    public void modifyTotalMaxAmount(int modifier) {
        modifyTotalCurrencyMaxAmount(modifier);
    }
    public void occupyAmount(int amount) {
        occupyCurrencyAmount(amount);
    }
    public void releaseAmount(int amount) {
        releaseCurrencyAmount(amount);
    }
}