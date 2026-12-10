package com.rpgmetanoia.src.common.models;

import com.rpgmetanoia.src.common.models.submodels.location.Environment;
import com.rpgmetanoia.src.common.models.submodels.location.Stability;
import com.rpgmetanoia.src.common.models.submodels.location.Weather;
import com.rpgmetanoia.src.models.Identity;

public class Location {
    private final Identity identity = new Identity();
    private int environmentCounter;
    private int stabilityCounter;
    private int weatherCounter;
    private final Environment[] environments;
    private final Stability[] stabilities;
    private final Weather[] weathers;

    public Location() {
        this(0, 0, 0);
    }

    public Location(int environmentCapacity, int stabilityCapacity, int weatherCapacity) {
        environments = new Environment[Math.max(0, environmentCapacity)];
        stabilities = new Stability[Math.max(0, stabilityCapacity)];
        weathers = new Weather[Math.max(0, weatherCapacity)];
    }

    private void generateIdentity(int id, String name) {
        identity.setId(id);
        identity.setName(name);
    }

    public void generateId(int id, String name) {
        generateIdentity(id, name);
    }

    public Identity getIdentity() { return identity; }
    public int getEnvironmentCount() { return environmentCounter; }
    public int getStabilityCount() { return stabilityCounter; }
    public int getWeatherCount() { return weatherCounter; }

    private void pushEnvironment(Environment environment) {
        if (environment != null && environmentCounter < environments.length) {
            environments[environmentCounter++] = environment;
        }
    }

    private void pushStability(Stability stability) {
        if (stability != null && stabilityCounter < stabilities.length) {
            stabilities[stabilityCounter++] = stability;
        }
    }

    private void pushWeather(Weather weather) {
        if (weather != null && weatherCounter < weathers.length) {
            weathers[weatherCounter++] = weather;
        }
    }

    public void pushEnv(Environment environment) { pushEnvironment(environment); }
    public void pushStblt(Stability stability) { pushStability(stability); }
    public void pushWthr(Weather weather) { pushWeather(weather); }

    private Environment returnEnvironment(int slot) {
        if (slot < 0 || slot >= environmentCounter) return null;
        return environments[slot];
    }

    private Stability returnStability(int slot) {
        if (slot < 0 || slot >= stabilityCounter) return null;
        return stabilities[slot];
    }

    private Weather returnWeather(int slot) {
        if (slot < 0 || slot >= weatherCounter) return null;
        return weathers[slot];
    }

    public Environment returnEnv(int slot) { return returnEnvironment(slot); }
    public Stability returnStblt(int slot) { return returnStability(slot); }
    public Weather returnWthr(int slot) { return returnWeather(slot); }

    private Environment popAndReturnEnvironment() {
        if (environmentCounter <= 0) return null;
        Environment temp = environments[--environmentCounter];
        environments[environmentCounter] = null;
        return temp;
    }

    private Stability popAndReturnStability() {
        if (stabilityCounter <= 0) return null;
        Stability temp = stabilities[--stabilityCounter];
        stabilities[stabilityCounter] = null;
        return temp;
    }

    private Weather popAndReturnWeather() {
        if (weatherCounter <= 0) return null;
        Weather temp = weathers[--weatherCounter];
        weathers[weatherCounter] = null;
        return temp;
    }

    public Environment popAndReturnEnv() { return popAndReturnEnvironment(); }
    public Stability popAndReturnStblt() { return popAndReturnStability(); }
    public Weather popAndReturnWthr() { return popAndReturnWeather(); }

    private void popEnvironment() {
        if (environmentCounter > 0) environments[--environmentCounter] = null;
    }

    private void popStability() {
        if (stabilityCounter > 0) stabilities[--stabilityCounter] = null;
    }

    private void popWeather() {
        if (weatherCounter > 0) weathers[--weatherCounter] = null;
    }

    public void popEnv() { popEnvironment(); }
    public void popStblt() { popStability(); }
    public void popWthr() { popWeather(); }
}
