package com.rpgmetanoia.src.models.equip.armor.lower.leggings;

import com.rpgmetanoia.src.models.Identity;
import com.rpgmetanoia.src.blueprints.models.equipment.*;
import com.rpgmetanoia.src.models.equip.armor.ArmorEquipment;
import com.rpgmetanoia.src.models.family.equipment.*;

public class Shorts extends ArmorEquipment 
implements 
Cloth,
LowerArmor
{

    public Shorts() {
        super(0, 0, 1);
    }

    @Override
    public int getArmorValue() { return 1 + getEnhanceAmount(); }

    public void genId(int id, String name) { generateId(id, name); }
    public Identity getId() { return getIdentity(); }
    public int getDura() { return getDurability(); }
 public int getEnhAmount() { return getEnhanceAmount(); }
    public void setEnhAmount(int newAmount) { setEnhanceAmount(newAmount); }
    public void addEnhAmount(int adder) { addEnhanceAmount(adder); }
}