package com.example.towerdefense.Entities.Enemy;

import android.graphics.Point;

import com.example.towerdefense.GameView;
import com.example.towerdefense.R;
import com.example.towerdefense.utils.SoundsMediaPlayerEntities;

public class Azazel extends Flier implements Enemy {
    private int mvSpeed = 15;
    private Integer health = 1;
    private int damage = 10;
    private int moneyEarn = 3;

    private boolean dead;

    private long deadTime = -1;

    public Azazel(GameView gv, Point position) {
        super(gv, position);

        int x = (int) (Math.random()*gv.getBoard().W);
        int y = (int) (Math.random()*(gv.getBoard().H*0.1));
        setPosition(new Point(x, y));
    }

    @Override
    public void takeDamage(int damage) {
        this.health -= damage;
        if(health<=0)dead = true;
        if(dead){
            initSprite(getGameView());
            SoundsMediaPlayerEntities.playSound(getGameView().getContext(), R.raw.death);
            deadTime = System.currentTimeMillis()+1000;
        }
    }

    @Override
    public int getHealth() {
        return health;
    }

    @Override
    public int getSpriteResource() {
        return (this.health == null || this.health>0)? R.drawable.azazelmovment:R.drawable.azazeldeath;
    }

    @Override
    public int getNumFrames() {
        return (this.health == null || this.health>0)?7:12;
    }

    @Override
    public boolean centerOnFoot() {
        return false;
    }

    @Override
    public float getScale() {
        return 0.5f;
    }

    @Override
    public void update() {
        super.update();
        
        if(health<= 0){
            if(deadTime<System.currentTimeMillis()){
                getGameView().money += moneyEarn;
                getGameView().getEnemyObjects().remove(this);
            }
        }else{

            move();

        }
    }

    private void move() {
        gv.getBoard().getmDesti();

        int x = getPosition().x;
        int y = getPosition().y;

        int dx = gv.getBoard().getmDesti().x - x;
        int dy = gv.getBoard().getmDesti().y - y;

        double distance = Math.sqrt(dx * dx + dy * dy);

        if (distance > 0) {
            double moveX = (dx / distance) * mvSpeed;
            double moveY = (dy / distance) * mvSpeed;

            int newX = (int) (x + moveX);
            int newY = (int) (y + moveY);

            setPosition(new Point(newX, newY));

            if(distance < 13){
                getGameView().takeDamage(damage);
            }
        }

    }
}
