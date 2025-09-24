package com.example.towerdefense.Entities.Tower.Bullets;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Point;

import com.example.towerdefense.Entities.Enemy.Enemy;
import com.example.towerdefense.Entities.GameObject;
import com.example.towerdefense.GameView;
import com.example.towerdefense.R;
import com.example.towerdefense.Entities.Sprite;

public class Arrow  extends Sprite {
    float angulo;

    private int speed = 100;
    private int damage = 1;

    int dx;
    int dy;

    public Arrow(GameView gv, Point position, GameObject closestEnemy, float angulo) {
        super(gv, position);
        if(!(closestEnemy instanceof Enemy)) throw new RuntimeException("Closest enemy must be an enemy");

        Point positionBicho = closestEnemy.getPosition();

        this.angulo = angulo;


        int dXBicho = positionBicho.x - position.x;
        int dYBicho = positionBicho.y - position.y;

        double distancia = Math.sqrt(dXBicho * dXBicho + dYBicho * dYBicho);
        double dirX = dXBicho / distancia;
        double dirY = dYBicho / distancia;

        this.dx = (int) (speed * dirX);
        this.dy = (int) (speed * dirY);

    }

    @Override
    public int getSpriteResource() {
        return R.drawable.arrow;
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
        return 0.6f;
    }

    @Override
    public void update() {
        super.update();


        setPosition(new Point(getPosition().x + dx, getPosition().y + dy));


        for (GameObject o:gv.getEnemyObjects() ) {
            if(!(o instanceof Enemy)) continue;

            int dx2 = o.getPosition().x - getPosition().x;
            int dy2 = o.getPosition().y - getPosition().y;
            int distancia2= (int) Math.sqrt(dx2*dx2 + dy2*dy2);
            if(distancia2 < 0) continue;

            if(distancia2 < 50){//flechas no fallan nunca muajajaja
                ((Enemy) o).takeDamage(damage);
            }
        }
        //Eliminarlo si se sale de la pantalla
        if(gv.getBoard().W < getPosition().x || getPosition().x < 0 || gv.getBoard().H < getPosition().y || getPosition().y < 0){
            getGameView().getTowerObjects().remove(this);
        }

    }

    @Override
    public void draw(Canvas c) {
        //super.draw(c);

        Bitmap b = getFlippedBitmap();
        Matrix matrix = new Matrix();

        int centerX = b.getWidth() / 2;
        int centerY = b.getHeight() / 2;


        int baseX = getPosition().x;
        int baseY = getPosition().y;


        matrix.postTranslate(-centerX, -centerY);

        matrix.postRotate(angulo);
        matrix.postScale(getScale(), getScale());

        matrix.postTranslate(baseX, baseY);

        c.drawBitmap(b, matrix, null);

    }
}
