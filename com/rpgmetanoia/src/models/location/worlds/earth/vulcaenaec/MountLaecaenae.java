package com.rpgmetanoia.src.models.location.worlds.earth.
vulcaenaec;

import com.rpgmetanoia.src.models.Identity;
import com.rpgmetanoia.src.common.models.submodels.location.Weather;
import com.rpgmetanoia.src.common.models.submodels.location.Environment;
import com.rpgmetanoia.src.common.models.submodels.location.Stability;
import com.rpgmetanoia.src.common.models.*;

public class MountLaecaenae extends Location {

    public MountLaecaenae(int environmentCapacity, int stabilityCapacity, int weatherCapacity) {
        super(environmentCapacity, stabilityCapacity, weatherCapacity);
    }

    public void genID(int id, String name) { generateID(id, name); }
    public Identity getID() { return getIdentity(); }

    public int getEnviCount() { return getEnvironmentCount(); }
    public int getStabiCount() { return getStabilityCount();; }
    public int getWeathCount() { return getWeatherCount(); }

    public void pushEnvi(Environment environment) { pushEnv(environment); }
    public void pushStabi(Stability stability) { pushStblt(stability); }
    public void pushWeath(Weather weather) { pushWthr(weather); }

    public Environment returnEnvi(int slot) { return returnEnv(slot); }
    public Stability returnStabi(int slot) { return returnStblt(slot); }
    public Weather returnWeath(int slot) { return returnWthr(slot); }

    public Environment popAndReturnEnvi() { return popAndReturnEnv(); }
    public Stability popAndReturnStabi() { return popAndReturnStblt(); }
    public Weather popAndReturnWeath() { return popAndReturnWthr(); }

    public void popEnvi() { popEnv(); }
    public void popStabi() { popStblt(); }
    public void popWeath() { popWthr(); }
}