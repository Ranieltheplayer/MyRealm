package com.rpgmetanoia.src.models.location.worlds;

import com.rpgmetanoia.src.models.Identity;
import com.rpgmetanoia.src.common.models.*;

public class Earth extends World {
    public Earth(int capacity) {
      super(capacity);
    }
    
    public void genId(int id, String name) {
      generateId(id, name);
    }
    public Identity getId() {
      return getIdentity();
    }
    
    public int getConCount() {
      return getContinentCount();
    }
    
    public void pushCon(Continent continent) {
      pushContinent(continent);
    }
    public Continent returnCon() {
      return returnContinent(0);
    }
    public Continent popAndReturnCon() {
      return popAndReturnContinent();
    }
    public void popCon() {
      popContinent();
    }
}