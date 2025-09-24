package com.example.towerdefense.Entities.Enemy;

import android.graphics.Point;

import com.example.towerdefense.GameView;
import com.example.towerdefense.R;
import com.example.towerdefense.Entities.Sprite;
import com.example.towerdefense.utils.SoundsMediaPlayerEntities;

public class PirateSprite extends Sprite implements Enemy{
    private int[][] delta = {{-1,0}, {1,0}, {0,-1}, {0,1}, {-1,-1}, {-1,1}, {1,-1}, {1,1}};
    private float[][] distanciesArray;

    private int mvSpeed = 3;
    private Integer health = 2;
    private int damage = 50;
    private int moneyEarn = 1;

    private boolean dead;

    public PirateSprite(GameView gv, Point position) {
        super(gv, position);
        distanciesArray = gv.getBoard().getDistanciesArray();
    }

    @Override
    public int getSpriteResource() {
        return (this.health == null || this.health>0)? R.drawable.sprite_skeleton_pirate:R.drawable.rotating_skull;
       // return R.drawable.sprite_skeleton_pirate;
    }

    @Override
    public int getNumFrames() {
        return (this.health == null || this.health>0)?10:4;
        //return 10;
    }

    @Override
    public boolean centerOnFoot() {
        return true;
    }

    @Override
    public float getScale() {
        return 0.5f;
    }

    @Override
    public int getHealth() {
        return health;
    }

    @Override
    public void update() {
        super.update();

        if(health<=0)dead = true;
        if(dead){
            if(deadTime<System.currentTimeMillis()){
                SoundsMediaPlayerEntities.playSound(getGameView().getContext(), R.raw.death);
                getGameView().money += moneyEarn;
                getGameView().getEnemyObjects().remove(this);
            }
        }else{
            int moves = 0;

            while(moves < mvSpeed){
                move();
                moves++;
            }
        }
    }
    private void move() {
        float min = distanciesArray[getPosition().x][getPosition().y];
        Point minPoint = getPosition();
        for (int i = 0; i < delta.length; i++) {
            //posicion de el vecino
            Point p = new Point(getPosition().x + delta[i][0], getPosition().y + delta[i][1]);
            if(distanciesArray[p.x][p.y] < distanciesArray[getPosition().x][getPosition().y]){
                min = distanciesArray[p.x][p.y];
                minPoint = p;
            }
        }
        this.setPosition(minPoint);

        if(distanciesArray[getPosition().x][getPosition().y] == 0){
            getGameView().takeDamage(damage);
        }
    }

    private long deadTime = -1;
    public void takeDamage(int damage){
        this.health -= damage;
        if(this.health <= 0){
            initSprite(getGameView());
            deadTime = System.currentTimeMillis()+3000;
        }
    }

}
