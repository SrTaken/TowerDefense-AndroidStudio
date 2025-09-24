package com.example.towerdefense.Activities;

import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.media.MediaPlayer;
import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.towerdefense.R;
import com.example.towerdefense.databinding.ActivityRestartBinding;
import com.example.towerdefense.databinding.ActivityStartBinding;
import com.example.towerdefense.utils.SoundsMediaPlayer;

public class RestartActivity extends AppCompatActivity {

    private ActivityRestartBinding binding;
    private int wave;
    private String result;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityRestartBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        this.wave = (int) getIntent().getSerializableExtra("wave");
        this.result = (String) getIntent().getSerializableExtra("Result");

        if(result.equals(("WIN"))){
            binding.btnrestart.setTextColor(Color.YELLOW);
            binding.btnrestart.setBackgroundColor(Color.RED);
            SoundsMediaPlayer.playSound(this, R.raw.win);
            binding.restart.setBackgroundResource(R.drawable.win);
        }else{
            binding.btnrestart.setTextColor(Color.WHITE);
            binding.btnrestart.setBackgroundColor(Color.BLACK);
            SoundsMediaPlayer.playSound(this, R.raw.lose);
            binding.restart.setBackgroundResource(R.drawable.lose);
        }

        //binding.txtresult.setText(result);
        //binding.txtwaves.setText(String.valueOf(wave));

        binding.btnrestart.setOnClickListener(v ->{
            SoundsMediaPlayer.stopSound(this);
            Intent intent = new Intent(this, MainActivity.class);
            startActivity(intent);
        });
    }
}