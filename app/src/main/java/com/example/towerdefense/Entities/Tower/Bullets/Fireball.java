package com.example.towerdefense.Entities.Tower.Bullets;

import android.graphics.Point;

import com.example.towerdefense.Entities.Enemy.Enemy;
import com.example.towerdefense.Entities.GameObject;
import com.example.towerdefense.GameView;
import com.example.towerdefense.R;
import com.example.towerdefense.Entities.Sprite;

public class Fireball extends Sprite {
    private GameObject closestEnemy;

    private int speed = 25;
    private int damage = 1;

    public Fireball(GameView gv, Point position, GameObject closestEnemy) {
        super(gv, position);
        if(!(closestEnemy instanceof Enemy)) throw new RuntimeException("Closest enemy must be an enemy");
        this.closestEnemy = closestEnemy;
    }

    @Override
    public int getSpriteResource() {
        return R.drawable.fireball;
    }

    @Override
    public int getNumFrames() {
        return 6;
    }

    @Override
    public boolean centerOnFoot() {
        return false;
    }

    @Override
    public float getScale() {
        return 0.4f;
    }

    @Override
    public void update() {
        super.update();
        if(closestEnemy != null){
            int dx = closestEnemy.getPosition().x - getPosition().x;
            int dy = closestEnemy.getPosition().y - getPosition().y;

            int distancia= (int) Math.sqrt(dx*dx + dy*dy);
            float desplacamientoX = 0;
            float desplacamientoY = 0;

            if(distancia >0){
                desplacamientoX = speed * dx/distancia;
                desplacamientoY = speed * dy/distancia;
            }

            this.setPosition(new Point((int) (getPosition().x + desplacamientoX),
                    (int) (getPosition().y + desplacamientoY)));

            if(distancia < 25){
                ((Enemy) closestEnemy).takeDamage(damage);
                getGameView().getTowerObjects().remove(this);
            }

        }

    }

}
