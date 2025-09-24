package com.example.towerdefense.Activities;

import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import com.example.towerdefense.GameView;
import com.example.towerdefense.R;

public class MainActivity extends AppCompatActivity implements GameView.GameViewListener {

    GameView gv;
    Toolbar myToolbar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        gv = (GameView) findViewById(R.id.gameView2);
        gv.setGameViewListener(this);

        //hide status bar
        View decorView = getWindow().getDecorView();
        int uiOptions =  View.SYSTEM_UI_FLAG_FULLSCREEN
                /*| View.SYSTEM_UI_FLAG_HIDE_NAVIGATION*/;
        decorView.setSystemUiVisibility(uiOptions);

        myToolbar = (Toolbar) findViewById(R.id.my_toolbar);
        myToolbar.setTitle("Money: " + gv.money);
        setSupportActionBar(myToolbar);

    }



    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.towermenu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if(item.getItemId() == R.id.fireTurret){
            gv.setSelectedTower(1);
        }else if(item.getItemId() == R.id.XBowTurret){
            gv.setSelectedTower(2);
        }else if(item.getItemId() == R.id.Delete){
            gv.setSelectedTower(0);
        }

        return true;
    }


    @Override
    public void onMoneyChanged(int newMoney) {
        myToolbar.setTitle("Money: " + gv.money);
    }

    @Override
    public void onWaveChanged(int wave) {
        if(gv.wave.wave > 5) return;
        myToolbar.setTitle("Wave: " + gv.wave);

        TextView waveText = findViewById(R.id.waveText);
        waveText.setText("Wave " + wave);
        waveText.setVisibility(View.VISIBLE);

        waveText.postDelayed(() -> waveText.setVisibility(View.GONE), 2000);
    }

}