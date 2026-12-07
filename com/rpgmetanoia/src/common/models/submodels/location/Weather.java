package com.rpgmetanoia.src.common.models.submodels.location;

import com.rpgmetanoia.src.common.models.submodels.behavior.WeatherBehavior;
import com.rpgmetanoia.src.models.Identity;

public class Weather {
    private final Identity identity = new Identity();
    private int behaviorCounter;
    private final WeatherBehavior[] behavior;

    public Weather() {
        this(0);
    }

    public Weather(int behaviorCapacity) {
        behavior = new WeatherBehavior[Math.max(0, behaviorCapacity)];
    }

    private void generateIdentity(int id, String name) {
        identity.setID(id);
        identity.setName(name);
    }

    public void generateID(int id, String name) {
        generateIdentity(id, name);
    }

    public Identity getIdentity() { return identity; }
    public int getBehaviorCount() { return behaviorCounter; }

    private void pushWthBehavior(WeatherBehavior wthBehavior) {
        if (wthBehavior == null || behaviorCounter >= behavior.length) return;
        behavior[behaviorCounter++] = wthBehavior;
    }

    public void pushBehavior(WeatherBehavior weatherBehavior) {
        pushWthBehavior(weatherBehavior);
    }

    private WeatherBehavior returnWeatherBehavior(int behaviorSlot) {
        if (behaviorSlot < 0 || behaviorSlot >= behaviorCounter) return null;
        return behavior[behaviorSlot];
    }

    public WeatherBehavior returnBehavior(int behaviorSlot) {
        return returnWeatherBehavior(behaviorSlot);
    }

    private WeatherBehavior popAndReturnWthBehavior() {
        if (behaviorCounter <= 0) return null;
        WeatherBehavior temp = behavior[--behaviorCounter];
        behavior[behaviorCounter] = null;
        return temp;
    }

    public WeatherBehavior popAndReturnBehavior() {
        return popAndReturnWthBehavior();
    }

    private void popWthBehavior() {
        if (behaviorCounter <= 0) return;
        behavior[--behaviorCounter] = null;
    }

    public void popBehavior() {
        popWthBehavior();
    }
}
