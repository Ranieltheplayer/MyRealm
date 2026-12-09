package com.rpgmetanoia.src.models.location.worlds.earth;

import com.rpgmetanoia.src.models.Identity;
import com.rpgmetanoia.src.common.models.Location;
import com.rpgmetanoia.src.common.models.Continent;

public class Vulcaenae extends Continent {
  public Vulcaenae(int capacity) {
    super(capacity);
  }
  
  public void genId(int id, String name) {
    generateId(id, name);
  }
  public Identity getId() {
    return getIdentity();
  }
  
  public int getLocCount() {
    return getLocationCount();
  }
  
  public void pushLoc(Location location) {
    pushLocation(location);
  }
  public Location returnLoc(int slotNum) {
    return returnLocation(slotNum);
  }
  public Location popAndReturnLoc() {
    return popAndReturnLocation();
  }
  public void popLoc() {
    popLocation();
  }
}