package com.example.towerdefense;

import android.graphics.Canvas;
import android.graphics.Point;

import com.example.towerdefense.Entities.Enemy.Azazel;
import com.example.towerdefense.Entities.Enemy.BlueBaby;
import com.example.towerdefense.Entities.Enemy.Enemy;
import com.example.towerdefense.Entities.Enemy.PirateSprite;
import com.example.towerdefense.Entities.GameObject;

public class Wave_old extends GameObject {
    private static final int MAX_WAVE = 5;
    private static final int SPAWN_INTERVAL = 3000;

    public int wave;
    private int enemiesRemaining;

    int spawned;

    public Wave_old(GameView gv, Point position) {
        super(gv, position);
        wave = 1;
        spawned = 0;
        enemiesRemaining = wave * 2;
    }

    private boolean areAllEnemiesDead() {
        int dead = 0;
        for (GameObject go : gv.getEnemyObjects()) {
            if (go instanceof Enemy) {
                if(((Enemy) go).getHealth() > 0){
                    return false;
                }
            }
        }
        if(dead == 0) return true;
        return false;
    }

    @Override
    public void draw(Canvas c) {

    }


    long lastSpawn = 0;
    @Override
    public void update() {
       // if (wave > MAX_WAVE) return;

        long now = System.currentTimeMillis();
        if(now - lastSpawn > SPAWN_INTERVAL) {
            lastSpawn = now;

            int randomEnemy;
            int randomSpawn;


            if (spawned < enemiesRemaining) {
                int spawnIndex = spawned % gv.getBoard().getSpawnPoints().size();

                GameObject enemy = null;
                randomEnemy = (int) (Math.random() * 3);
                randomSpawn = (int) (Math.random() * spawnIndex);


                if(randomEnemy == 0){
                     enemy = new PirateSprite(gv, gv.getBoard().getSpawnPoints().get(randomSpawn));
                }else if(randomEnemy == 1){
                     enemy = new BlueBaby(gv, gv.getBoard().getSpawnPoints().get(randomSpawn));
                }else if(randomEnemy == 2){
                     enemy = new Azazel(gv, gv.getBoard().getSpawnPoints().get(randomSpawn));
                }

                gv.getEnemyObjects().add(enemy);

                spawned++;
            } else {
                if(areAllEnemiesDead()){
                    wave++;
                    gv.updateWave();
                    enemiesRemaining = wave * 2;
                    spawned = 0;
                    lastSpawn = 0;
                }
            }
        }
    }
}
