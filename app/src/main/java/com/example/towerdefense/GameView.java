package com.example.towerdefense;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Canvas;
import android.graphics.Point;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.SurfaceHolder;
import android.view.SurfaceView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.example.towerdefense.Activities.RestartActivity;
import com.example.towerdefense.Entities.Enemy.Enemy;
import com.example.towerdefense.Entities.GameObject;
import com.example.towerdefense.Entities.Sprite;
import com.example.towerdefense.Entities.Tower.FireballTurret;
import com.example.towerdefense.Entities.Tower.Tower;
import com.example.towerdefense.Entities.Tower.XBowTurret;
import com.example.towerdefense.utils.SoundsMediaPlayer;

import org.json.JSONException;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class GameView extends SurfaceView implements SurfaceHolder.Callback {
    public Wave wave;
    //public Wave_old wave;
    //______LISTENER
    private Activity c;
    private GameViewListener mylistener;
    public void setGameViewListener(GameViewListener listener) {
        this.mylistener = listener;
    }

    public interface GameViewListener {
        void onMoneyChanged(int newMoney);
        void onWaveChanged(int wave);
    }

    public void updateWave() {
        if (c == null) return;
        c.runOnUiThread(() -> {
            mylistener.onWaveChanged(GameView.this.wave.wave);
        });
    }

    public void updateMoney() {
        if(c == null) return;
        c.runOnUiThread(() -> {
            mylistener.onMoneyChanged(GameView.this.money);
        });
    }
    //___________

    private Board board;

    public GameThread th;

    private List<GameObject> enemyList = new ArrayList<>();
    private List<GameObject> towerList = new ArrayList<>();
    private List<GameObject> otherList = new ArrayList<>();

    public int health = 100;
    public int money = 15;

    private final int TOWERENTITYLIMIT = 10;
    private int towerLimit = 0;

    private int selectedTower = -1;

    public GameView(Context context) {
        this(context, null);
    }
    public GameView(Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        c = (Activity) context;

        getHolder().addCallback(this);

        board = new Board(context);

        try {
            wave = new Wave(this, new Point(0,0), this.getContext());
        } catch (JSONException e) {
            throw new RuntimeException(e);
        }
        //wave = new Wave_old(this, new Point(0,0));
        otherList.add(wave);

        SoundsMediaPlayer.playSound(this.getContext(), R.raw.age_of_war);

    }

    @Override
    public void surfaceCreated(@NonNull SurfaceHolder holder) {
        th = new GameThread(this);
        th.start();
    }

    @Override
    public void surfaceChanged(@NonNull SurfaceHolder holder, int format, int width, int height) {

    }

    @Override
    public void surfaceDestroyed(@NonNull SurfaceHolder holder) {
        th.stopRunning();
    }

    public void runTurn() {
        for (int i = 0; i < enemyList.size(); i++) {
            GameObject go = enemyList.get(i);
            go.update();
        }
        for (int i = 0; i < towerList.size(); i++) {
            GameObject go = towerList.get(i);
            go.update();
        }
        for (int i = 0; i < otherList.size(); i++) {
            GameObject go = otherList.get(i);
            go.update();
        }
    }

    public void paintScene(Canvas c) {
        c.drawBitmap(board.getBackground(), 0, 0, null);
        //c.drawBitmap(board.getDistancies(), 0, 0, null);

        for (int i = 0; i < enemyList.size(); i++) {
            GameObject go = enemyList.get(i);
            if(go!=null)go.draw(c);
        }
        for (int i = 0; i < towerList.size(); i++) {
            GameObject go = towerList.get(i);
            if(go!=null)go.draw(c);
        }
        for (int i = 0; i < otherList.size(); i++) {
            GameObject go = otherList.get(i);
            if(go!=null)go.draw(c);
        }

    }

    public Board getBoard() {
        return board;
    }

    public List<GameObject> getEnemyObjects() {
        return enemyList;
    }
    public List<GameObject> getTowerObjects() {
        return towerList;
    }

    public void takeDamage(int damage){
        this.health -= damage;

        //LOSE
        if(this.health <= 0){
            //OPCION A
            //throw new RuntimeException("Game Over");

            //OPcion B
            //SoundsMediaPlayer.stopSound(this.getContext());
            Intent intent = new Intent(this.getContext(), RestartActivity.class);
            intent.putExtra("wave", wave.wave);
            intent.putExtra("Result", "LOSE");
            th.stopRunning();
            this.getContext().startActivity(intent);
        }


    }

    public void setSelectedTower(int selectedTower) {
        this.selectedTower = selectedTower;
    }

    @Override
    public boolean onTouchEvent(MotionEvent event) {
        super.onTouchEvent(event);

        int Ex = (int) event.getX();
        int Ey = (int) event.getY();
        if(board.towerArea[Ex][Ey] != -1) return true;

        if(event.getAction() == MotionEvent.ACTION_DOWN){

            if(selectedTower == 1){
                if(towerLimit != TOWERENTITYLIMIT && TowerInPixel(Ex, Ey) == null && (money - FireballTurret.getCost()) > 0) {
                    FireballTurret ft = new FireballTurret(this, new Point(Ex,Ey));
                    towerList.add(ft);
                    towerLimit++;
                    money -= FireballTurret.getCost();
                }
            } else if (selectedTower == 2) {
                //XBOWTOWER
                if(towerLimit != TOWERENTITYLIMIT && TowerInPixel(Ex, Ey) == null && (money - XBowTurret.getCost()) > 0) {
                    XBowTurret ft = new XBowTurret(this, new Point(Ex,Ey));
                    towerList.add(ft);
                    towerLimit++;
                    money -= XBowTurret.getCost();
                }
            } else if(selectedTower == 0){
                deleteTower(Ex, Ey);
            }
        }
        return true;
    }

    private GameObject TowerInPixel(int Ex, int Ey){
        Iterator<GameObject> iterator = towerList.iterator();

        while (iterator.hasNext()) {
            GameObject o = iterator.next();

            if (o instanceof Tower) {
                int towerX = o.getPosition().x;
                int towerY = o.getPosition().y;
                int width = ((Sprite) o).frameWidth;
                int height = ((Sprite) o).frameHeight;

                // Bordes de la torre
                int left = towerX - width / 4;
                int right = towerX + width / 4;
                int top = towerY - height / 4;
                int bottom = towerY + height / 4;

                // clic para eliminar torre
                if (Ex >= left && Ex <= right && Ey >= top && Ey <= bottom) {
                    return o;
                }
            }
        }
        return null;
    }

    private boolean deleteTower(int Ex, int Ey) {
        GameObject tower = TowerInPixel(Ex, Ey);
        if(tower == null){
            return false;
        }else{
            towerList.remove(tower);
            towerLimit--;
            money += 2;
            return true;
        }
    }
}
