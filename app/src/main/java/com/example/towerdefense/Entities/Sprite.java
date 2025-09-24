package com.example.towerdefense.Entities;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.Rect;

import androidx.annotation.DrawableRes;

import com.example.towerdefense.utils.BitmapMirror;
import com.example.towerdefense.GameView;

public abstract class Sprite extends GameObject {

    float scale = 0.5f;

    public Bitmap bitmap, flippedBitmap;
    public int frames;
    public int frameWidth,frameHeight;
    public int currentFrame = 0;


    public Sprite(GameView gv, Point position) {
        super(gv, position);
        initSprite(gv);
    }


    protected void initSprite(GameView gv) {
        currentFrame = 0;
        this.frames = getNumFrames();
        bitmap = BitmapFactory.decodeResource(gv.getResources(),getSpriteResource());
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

    }

    public int getFrameWidth() {
        return frameWidth;
    }

    public void setFrameWidth(int frameWidth) {
        this.frameWidth = frameWidth;
    }

    public int getFrameHeight() {
        return frameHeight;
    }

    public void setFrameHeight(int frameHeight) {
        this.frameHeight = frameHeight;
    }

    public Bitmap getBitmap() {
        return bitmap;
    }

    public void setBitmap(Bitmap bitmap) {
        this.bitmap = bitmap;
    }

    public Bitmap getFlippedBitmap() {
        return flippedBitmap;
    }

    public void setFlippedBitmap(Bitmap flippedBitmap) {
        this.flippedBitmap = flippedBitmap;
    }

    @Override
    public void update() {
        if(getDirection()!= null && (getDirection().x != 0 || getDirection().y != 0)){
            currentFrame = (currentFrame+1)%frames;
        }

        //initSprite(gv);

    }
}
