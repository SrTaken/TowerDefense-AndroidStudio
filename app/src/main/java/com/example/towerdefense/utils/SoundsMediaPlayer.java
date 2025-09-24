package com.example.towerdefense.utils;

import android.content.Context;
import android.media.MediaPlayer;

public class SoundsMediaPlayer {
    private static MediaPlayer mediaPlayer;
    public static void playSound(Context context, int resourceId) {
        stopSound(context);
        mediaPlayer = MediaPlayer.create(context, resourceId);
        mediaPlayer.setOnCompletionListener(mp -> {
            mp.release();
            mediaPlayer = null;
        });
        mediaPlayer.start();
    }

    public static void stopSound(Context context) {
        if (mediaPlayer != null) {
            mediaPlayer.stop();
            mediaPlayer.release();
            mediaPlayer = null;
        }
    }
}
