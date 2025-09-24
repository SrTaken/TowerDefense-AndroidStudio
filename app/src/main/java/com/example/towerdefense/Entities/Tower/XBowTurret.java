package com.example.towerdefense.Entities.Tower;

import android.graphics.Point;

import com.example.towerdefense.Entities.Enemy.Enemy;
import com.example.towerdefense.Entities.GameObject;
import com.example.towerdefense.GameView;
import com.example.towerdefense.R;
import com.example.towerdefense.Entities.Sprite;
import com.example.towerdefense.Entities.Tower.Bullets.Arrow;
import com.example.towerdefense.utils.SoundsMediaPlayerEntities;

import java.util.List;

public class XBowTurret extends Sprite implements Tower{

    private int range;
    private static int cost = 5;

    private Float angulo;

    private Integer newSprite;

    private int[] sprites = {R.drawable.building_xbow_sprite_00,R.drawable.building_xbow_sprite_01,R.drawable.building_xbow_sprite_02,
            R.drawable.building_xbow_sprite_03, R.drawable.building_xbow_sprite_04, R.drawable.building_xbow_sprite_05,
            R.drawable.building_xbow_sprite_06, R.drawable.building_xbow_sprite_04, R.drawable.building_xbow_sprite_07,R.drawable.building_xbow_sprite_08, R.drawable.building_xbow_sprite_04, R.drawable.building_xbow_sprite_09,
            R.drawable.building_xbow_sprite_10, R.drawable.building_xbow_sprite_11, R.drawable.building_xbow_sprite_12,
            R.drawable.building_xbow_sprite_13, R.drawable.building_xbow_sprite_14, R.drawable.building_xbow_sprite_15,
            R.drawable.building_xbow_sprite_16, R.drawable.building_xbow_sprite_17, R.drawable.building_xbow_sprite_18,
            R.drawable.building_xbow_sprite_19, R.drawable.building_xbow_sprite_20, R.drawable.building_xbow_sprite_21,
            R.drawable.building_xbow_sprite_22, R.drawable.building_xbow_sprite_23, R.drawable.building_xbow_sprite_24,
            R.drawable.building_xbow_sprite_25, R.drawable.building_xbow_sprite_26, R.drawable.building_xbow_sprite_27,
            R.drawable.building_xbow_sprite_28, R.drawable.building_xbow_sprite_29, R.drawable.building_xbow_sprite_30,
            R.drawable.building_xbow_sprite_31, R.drawable.building_xbow_sprite_32, R.drawable.building_xbow_sprite_33,
            R.drawable.building_xbow_sprite_34, R.drawable.building_xbow_sprite_35};

    public XBowTurret(GameView gv, Point position) {
        super(gv, position);
        range = (int) (gv.getBoard().H *0.5);
    }

    @Override
    public int getSpriteResource() {
        return (newSprite == null || newSprite == 0f)?R.drawable.building_xbow_sprite_00:newSprite;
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
        return 0.5f;
    }

    public static int getCost() {
        return cost;
    }



    long lastShot = 0;
    @Override
    public void update() {
        super.update();

        long now = System.currentTimeMillis();

        int minDistance = Integer.MAX_VALUE;
        GameObject closestEnemy = null;

        List<GameObject> gameObjects =  this.getGameView().getEnemyObjects();
        for (GameObject o : gameObjects) {
            if(o instanceof Enemy && ((Enemy) o).getHealth()>0){

                int dx = o.getPosition().x - getPosition().x;
                int dy = o.getPosition().y - getPosition().y;

                int distance = (int) Math.sqrt(dx*dx + dy*dy);
                if(distance < minDistance){
                    minDistance = distance;
                    closestEnemy = o;
                }
            }
        }

        if (closestEnemy != null) {
            angulo = (float) Math.toDegrees(Math.atan2(
                    closestEnemy.getPosition().y - getPosition().y,
                    closestEnemy.getPosition().x - getPosition().x));

            if (angulo < 0) {
                angulo += 360;
            }

            angulo = (angulo + 90) % 360;

            int index = Math.round((360 - angulo) / 10) % sprites.length;


            newSprite = sprites[index];

            initSprite(gv);
            this.getGameView().invalidate();
        }



        if(now - lastShot > 3000){
            lastShot = now;

            if(closestEnemy != null){
                //range calculator
                int dx = closestEnemy.getPosition().x - getPosition().x;
                int dy = closestEnemy.getPosition().y - getPosition().y;
                int distancia= (int) Math.sqrt(dx*dx + dy*dy);
                if(distancia > range) return;

                Arrow a = new Arrow(getGameView(), getPosition(), closestEnemy, angulo);
                getGameView().getTowerObjects().add(a);
                SoundsMediaPlayerEntities.playSound(getGameView().getContext(), R.raw.arrowimpact);
            }

        }
    }
}
