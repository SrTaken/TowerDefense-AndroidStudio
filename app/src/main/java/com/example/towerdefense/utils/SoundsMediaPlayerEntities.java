package com.example.towerdefense.utils;

import android.content.Context;
import android.media.MediaPlayer;

public class SoundsMediaPlayerEntities {
    public static void playSound(Context context, int soundResourceId) {
        MediaPlayer mediaPlayer = MediaPlayer.create(context, soundResourceId);
        mediaPlayer.setVolume(50,50);
        mediaPlayer.start();
        // Optional: Release the MediaPlayer when playback is complete
        mediaPlayer.setOnCompletionListener(new MediaPlayer.OnCompletionListener() {
            @Override
            public void onCompletion(MediaPlayer mp) {
                mp.release();
            }
        });
    }
}
