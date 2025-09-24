package com.example.towerdefense.Entities.Enemy;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;

import androidx.annotation.DrawableRes;

import com.example.towerdefense.utils.BitmapMirror;
import com.example.towerdefense.Entities.GameObject;
import com.example.towerdefense.GameView;

public abstract class Flier extends GameObject {

    Bitmap bitmap, flippedBitmap;
    int frames;
    int frameWidth,frameHeight;
    int currentFrame = 0;
    Paint shadowPaint;


    public Flier(GameView gv, Point position) {
        super(gv, position);
        initSprite(gv);

        shadowPaint = new Paint();
        shadowPaint.setColorFilter(new PorterDuffColorFilter(Color.BLACK, PorterDuff.Mode.SRC_IN));
        shadowPaint.setAlpha(150);
    }

    protected void initSprite(GameView gv) {
        currentFrame = 0;
        this.frames = getNumFrames();
        bitmap = BitmapFactory.decodeResource(gv.getResources(), getSpriteResource());
        frameWidth = bitmap.getWidth()/frames;
        frameHeight = bitmap.getHeight();

        flippedBitmap = BitmapMirror.mirrorBitmapHorizontally(bitmap);
    }

    @DrawableRes
    public abstract int getSpriteResource();
    public abstract int getNumFrames();
    public abstract boolean centerOnFoot();

    public abstract float getScale();

    @Override
    public void draw(Canvas c) {
        int cf = currentFrame;
        Bitmap b = flippedBitmap;

        int baseX = getPosition().x - (int) (getScale()*frameWidth/2);
        int baseY = getPosition().y - (int) (getScale()*frameHeight/(centerOnFoot()?1.2:2));

        if(getDirection()!=null && getDirection().x<0){
            cf = frames -1 - currentFrame;
            b = bitmap;
        }

        c.drawBitmap(b,
                new Rect(cf*frameWidth,0,
                        (cf+1)*frameWidth, frameHeight),
                new Rect(baseX, baseY,
                        baseX+(int) (getScale()*frameWidth),
                        baseY+(int) (getScale()*frameHeight)),
                null);


        c.drawBitmap(b,
                new Rect(cf*frameWidth,0,
                        (cf+1)*frameWidth, frameHeight),
                new Rect(baseX+50, baseY+50,
                        baseX+(int) (getScale()*frameWidth)+50,
                        baseY+(int) (getScale()*frameHeight)+50),
                shadowPaint);

    }

    @Override
    public void update() {
        if(getDirection()!= null && (getDirection().x != 0 || getDirection().y != 0)){
            currentFrame = (currentFrame+1)%frames;
        }


    }
}
