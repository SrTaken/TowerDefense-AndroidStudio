package com.example.towerdefense.Entities;

import android.graphics.Canvas;
import android.graphics.Point;

import com.example.towerdefense.GameView;

public abstract class GameObject {

    public GameView gv;

    private Point position, oldPosition;
    private Point direction;


    public GameObject(GameView gv, Point position) {
        this.gv = gv;
        this.position = position;
    }

    public abstract void draw(Canvas c);
    public abstract void update();


    public GameView getGameView() {
        return gv;
    }

    public void setGameView(GameView gv) {
        this.gv = gv;
    }

    public Point getPosition() {
        return position;
    }

    public void setPosition(Point position) {
        this.oldPosition = this.position;
        this.position = position;
        this.direction = new Point(position.x - oldPosition.x, position.y - oldPosition.y);
    }

    public Point getDirection(){
        return direction;
    }
}
