package com.example.towerdefense;

import android.content.Intent;
import android.graphics.Canvas;

import com.example.towerdefense.Activities.RestartActivity;
import com.example.towerdefense.utils.SoundsMediaPlayer;

import java.util.Date;

public class GameThread extends Thread{

    private GameView gv;

    public GameThread(GameView gv){
        this.gv = gv;
    };

    boolean isRunning = true;

    private long milisPerFrame = 1000/30; //fps

    @Override
    public void run() {
        super.run();

        while(isRunning){
            if(this.gv.wave.wave > 5){
                //WIN
                Intent intent = new Intent(this.gv.getContext(), RestartActivity.class);
                intent.putExtra("wave", this.gv.wave.wave);
                intent.putExtra("Result", "WIN");
                stopRunning();
                this.gv.getContext().startActivity(intent);
            }else{
                //continue

                long time_before = new Date().getTime();

                Canvas c = gv.getHolder().lockCanvas();
                gv.runTurn();
                gv.paintScene(c);
                gv.updateMoney();

                long time_after = new Date().getTime();

                long waitTime = milisPerFrame - (time_before - time_after);

                if(waitTime > 0){
                    try {
                        Thread.sleep(waitTime);
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                }
                gv.getHolder().unlockCanvasAndPost(c);
            }
        }
    }

    public void stopRunning(){
        this.isRunning = false;
    }
}
