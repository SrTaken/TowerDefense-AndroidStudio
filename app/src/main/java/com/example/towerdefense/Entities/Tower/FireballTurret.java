package com.example.towerdefense.Entities.Tower;

import android.graphics.Point;

import com.example.towerdefense.Entities.Enemy.Enemy;
import com.example.towerdefense.Entities.Enemy.Flier;
import com.example.towerdefense.Entities.Tower.Bullets.Fireball;
import com.example.towerdefense.Entities.GameObject;
import com.example.towerdefense.GameView;
import com.example.towerdefense.R;
import com.example.towerdefense.Entities.Sprite;
import com.example.towerdefense.utils.SoundsMediaPlayerEntities;

import java.util.List;

public class FireballTurret extends Sprite implements Tower{

    private int range;

    private static int cost = 4;

    private static int[] sounds = {R.raw.explosion, R.raw.phuaa, R.raw.fireballwhoosh};

    public FireballTurret(GameView gv, Point position) {
        super(gv, position);
        range = (int) (gv.getBoard().H *0.2);
    }

    @Override
    public int getSpriteResource() {
        return R.drawable.building_inferno_tower_sprite_2;
    }

    @Override
    public int getNumFrames() {
        return 1;
    }

    @Override
    public boolean centerOnFoot() {
        return false;
    }

    @Override
    public float getScale() {
        return 0.4f;
    }

    long lastShot = 0;
    @Override
    public void update() {
        super.update();
        long now = System.currentTimeMillis();
        if(now - lastShot > 3000){
            lastShot = now;

            int minDistance = Integer.MAX_VALUE;
            GameObject closestEnemy = null;

            List<GameObject> gameObjects =  this.getGameView().getEnemyObjects();
            for (GameObject o : gameObjects) {
                if(o instanceof Enemy && ((Enemy) o).getHealth()>0 && !(o instanceof Flier)){

                    int dx = o.getPosition().x - getPosition().x;
                    int dy = o.getPosition().y - getPosition().y;

                    int distance = (int) Math.sqrt(dx*dx + dy*dy);
                    if(distance < minDistance){
                        minDistance = distance;
                        closestEnemy = o;
                    }
                }
            }

            if(closestEnemy != null){
                //range calculator
                int dx = closestEnemy.getPosition().x - getPosition().x;
                int dy = closestEnemy.getPosition().y - getPosition().y;
                int distancia= (int) Math.sqrt(dx*dx + dy*dy);
                if(distancia > range) return;

                Fireball f = new Fireball(getGameView(), getPosition(), closestEnemy);
                getGameView().getTowerObjects().add(f);


                SoundsMediaPlayerEntities.playSound(getGameView().getContext(), sounds[(int) (Math.random() * 3)]);
            }


        }
    }

    public static int getCost() {
        return cost;
    }
}
