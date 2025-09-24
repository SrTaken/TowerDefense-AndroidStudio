package com.example.towerdefense;

import android.content.Context;
import android.content.Intent;
import android.graphics.Canvas;
import android.graphics.Point;

import com.example.towerdefense.Activities.RestartActivity;
import com.example.towerdefense.Entities.Enemy.Azazel;
import com.example.towerdefense.Entities.Enemy.BlueBaby;
import com.example.towerdefense.Entities.Enemy.Enemy;
import com.example.towerdefense.Entities.Enemy.PirateSprite;
import com.example.towerdefense.Entities.GameObject;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Wave extends GameObject {
    private static final int MAX_WAVE = 5;

    public int wave;
    private int enemiesRemaining;
    private List<WaveSequence> waveSequences;
    private int currentSequenceIndex;

    public Wave(GameView gv, Point position, Context context) throws JSONException {
        super(gv, position);
        wave = 1;
        currentSequenceIndex = 0;
        waveSequences = parseWaveSequences(loadJSONFromRaw(context));
        enemiesRemaining = waveSequences.get(wave - 1).waveSeq.size();
    }

    private String loadJSONFromRaw(Context context) {
        String json = null;
        try {
            InputStream is = context.getResources().openRawResource(R.raw.waves);
            Scanner scanner = new Scanner(is, StandardCharsets.UTF_8.name());
            json = scanner.useDelimiter("\\A").next();
            scanner.close();
            is.close();
        } catch (Exception ex) {
            ex.printStackTrace();
            return null;
        }
        return json;
    }

    private List<WaveSequence> parseWaveSequences(String jsonData) throws JSONException {
        List<WaveSequence> sequences = new ArrayList<>();
        JSONArray jsonArray = new JSONArray(jsonData);

        for (int i = 0; i < jsonArray.length(); i++) {
            JSONObject jsonObject = jsonArray.getJSONObject(i);
            int waveId = jsonObject.getInt("wave_id");
            List<EnemySpawn> waveSeq = new ArrayList<>();

            JSONArray seqArray = jsonObject.getJSONArray("wave_seq");
            for (int j = 0; j < seqArray.length(); j++) {
                JSONObject seqObject = seqArray.getJSONObject(j);
                int enemyId = seqObject.getInt("enemy_id");
                int time = seqObject.getInt("time");
                int spawnPointId = seqObject.optInt("spawn_point_id", 0);
                waveSeq.add(new EnemySpawn(enemyId, time, spawnPointId));
            }

            sequences.add(new WaveSequence(waveId, waveSeq));
        }

        return sequences;
    }

    private boolean areAllEnemiesDead() {
        for (GameObject go : gv.getEnemyObjects()) {
            if (go instanceof Enemy && ((Enemy) go).getHealth() > 0) {
                return false;
            }
        }
        return true;
    }

    @Override
    public void draw(Canvas c) {
    }

    long lastSpawn = 0;

    @Override
    public void update() {
       // if (wave > MAX_WAVE){ wave ++; return;}

        long now = System.currentTimeMillis();
        WaveSequence currentWaveSequence = waveSequences.get(wave - 1);

        if (currentSequenceIndex < currentWaveSequence.waveSeq.size()) {
            EnemySpawn currentSpawn = currentWaveSequence.waveSeq.get(currentSequenceIndex);
            if (now - lastSpawn >= currentSpawn.time) {
                lastSpawn = now;
                spawnEnemy(currentSpawn);
                currentSequenceIndex++;
            }
        } else {
            if (areAllEnemiesDead()) {
                wave++;
                gv.updateWave();
                currentSequenceIndex = 0;
                lastSpawn = 0;
                if (wave <= MAX_WAVE) {
                    enemiesRemaining = waveSequences.get(wave - 1).waveSeq.size();
                }
            }

        }

    }

    private void spawnEnemy(EnemySpawn spawn) {
        GameObject enemy = null;
        List<Point> spawnPoints = gv.getBoard().getSpawnPoints();

        switch (spawn.enemyId) {
            case 0:
                enemy = new PirateSprite(gv, spawnPoints.get(spawn.spawnPointId));
                break;
            case 1:
                enemy = new BlueBaby(gv, spawnPoints.get(spawn.spawnPointId));
                break;
            case 2:
                enemy = new Azazel(gv,  spawnPoints.get(spawn.spawnPointId));
                break;
        }
        if (enemy != null) gv.getEnemyObjects().add(enemy);
    }


    private static class WaveSequence {
        int waveId;
        List<EnemySpawn> waveSeq;

        WaveSequence(int waveId, List<EnemySpawn> waveSeq) {
            this.waveId = waveId;
            this.waveSeq = waveSeq;
        }
    }

    private static class EnemySpawn {
        int enemyId;
        int time;
        int spawnPointId;

        EnemySpawn(int enemyId, int time, int spawnPointId) {
            this.enemyId = enemyId;
            this.time = time;
            this.spawnPointId = spawnPointId;
        }
    }
}
