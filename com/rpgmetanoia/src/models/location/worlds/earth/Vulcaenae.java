package com.rpgmetanoia.src.models.location.worlds.earth;

import com.rpgmetanoia.src.model.Identity;
import com.rpgmetanoia.src.common.models.Location;
import com.rpgmetanoia.src.common.models.Continent;

public class Vulcaenaec extends Continent {
  public Vulcaenaec(int capacity) {
    super(capacity);
  }
  
  public Newfor(int capacity) {
    super(capacity);
  }
  
  public void genID(int id, String name) {
    generateID(id, name);
  }
  public Identity getID() {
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