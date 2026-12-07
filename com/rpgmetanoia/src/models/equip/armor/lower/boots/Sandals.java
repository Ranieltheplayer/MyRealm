package com.rpgmetanoia.src.models.equip.armor.upper.leggings;

import com.rpgmetanoia.src.models.Identity;
import com.rpgmetanoia.src.blueprints.models.equipment.*;
import com.rpgmetanoia.src.models.equip.armor.ArmorEquipment;
import com.rpgmetanoia.src.models.family.equipment.*;

public class Sandals extends ArmorEquipment 
implements 
Cloth,
LowerArmor
{

    public Sandals() {
        super();
        setDurability(1);
    }

    @Override
    public int getArmorValue() { return 1 + getEnhanceAmount(); }

    public void genID(int id, String name) { generateID(id, name); }
    public Identity getID() { return getIdentity(); }
    public int getDura() { return getDurability(); }
 public int getEnhAmount() { return getEnhanceAmount(); }
    public void setEnhAmount(int newAmount) { setEnhanceAmount(newAmount); }
    public void addEnhAmount(int adder) { addEnhanceAmount(adder); }
}