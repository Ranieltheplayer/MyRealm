package cprototype.com.rpgmetanoia.src.core;

import cprototype.com.rpgmetanoia.src.services.game.*;

public class Game {
    public volatile boolean running = false;
    Updater updater = new Updater();
    Render renderer = new Render();
    
    public void start()
    {
        this.running = true;
        long previousTime = System.nanoTime();
        while(running) 
        {
            long currentTime = System.nanoTime();
            long deltaTime = (currentTime - previousTime) / 1000000L;
            previousTime = currentTime;
            updater.run(deltaTime);
            renderer.run(deltaTime);
        }
    }
    public void stop()
    {
        this.running = false;
    }
}
