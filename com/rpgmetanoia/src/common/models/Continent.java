package com.rpgmetanoia.src.common.models;

import com.rpgmetanoia.src.models.Identity;

public class Continent {
    private final Identity identity = new Identity();
    private int locationCounter;
    private final Location[] locations;

    public Continent(int LocationCapacity) {
        locations = new Location[Math.max(0, LocationCapacity)];
    }

    private void generateIdentity(int id, String name) {
        identity.setID(id);
        identity.setName(name);
    }

    public void generateID(int id, String name) {
        generateIdentity(id, name);
    }

    public Identity getIdentity() { return identity; }
    
    private int getContinentLocationCount() {
      return locationCounter;
    }
    
    public int getLocationCount() {
      return getContinentLocationCount();
    }

    private void pushContinentLocation(Location Location) {
        if (Location != null && locationCounter < locations.length) {
            locations[locationCounter++] = Location;
        }
    }

    public void pushLocation(Location Location) {
        pushContinentLocation(Location);
    }

    private Location returnContinentLocation(int slot) {
        if (slot < 0 || slot >= locationCounter) return null;
        return locations[slot];
    }

    public Location returnLocation(int slot) {
        return returnContinentLocation(slot);
    }

    private Location popAndReturnContinentLocation() {
        if (locationCounter <= 0) return null;
        Location result = locations[--locationCounter];
        locations[locationCounter] = null;
        return result;
    }

    public Location popAndReturnLocation() {
        return popAndReturnContinentLocation();
    }

    private void popContinentLocation() {
        if (locationCounter > 0) {
            locations[--locationCounter] = null;
        }
    }

    public void popLocation() {
        popContinentLocation();
    }
}