package com.rpgmetanoia.src.common.models;

import com.rpgmetanoia.src.models.Identity;

public class World {
    private final Identity identity = new Identity();
    private int continentCounter;
    private final Continent[] continents;

    public World(int continentCapacity) {
        continents = new Continent[Math.max(0, continentCapacity)];
    }

    private void generateIdentity(int id, String name) {
        identity.setId(id);
        identity.setName(name);
    }

    public void generateId(int id, String name) {
        generateIdentity(id, name);
    }

    public Identity getIdentity() { return identity; }
    
    private int getWorldContinentCount() {
      return continentCounter;
    }
    
    public int getContinentCount() {
      return getWorldContinentCount();
    }

    private void pushWorldContinent(Continent continent) {
        if (continent != null && continentCounter < continents.length) {
            continents[continentCounter++] = continent;
        }
    }

    public void pushContinent(Continent continent) {
        pushWorldContinent(continent);
    }

    private Continent returnWorldContinent(int slot) {
        if (slot < 0 || slot >= continentCounter) return null;
        return continents[slot];
    }

    public Continent returnContinent(int slot) {
        return returnWorldContinent(slot);
    }

    private Continent popAndReturnWorldContinent() {
        if (continentCounter <= 0) return null;
        Continent result = continents[--continentCounter];
        continents[continentCounter] = null;
        return result;
    }

    public Continent popAndReturnContinent() {
        return popAndReturnWorldContinent();
    }

    private void popWorldContinent() {
        if (continentCounter > 0) {
            continents[--continentCounter] = null;
        }
    }

    public void popContinent() {
        popWorldContinent();
    }
}