package com.example.towerdefense;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.graphics.Point;

import com.example.towerdefense.utils.BitmapResampler;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;

public class Board {
    private Bitmap background;
    private Bitmap mask;

    private Bitmap distancies;

    private float[][] distanciesArray;

    int[][] towerArea;

    private Point mDesti;

    private List<Point> spawnPoints = new ArrayList<>();

    public int W, H;

    public Board(Context c){
        W =c.getResources().getDisplayMetrics().widthPixels;
        H =c.getResources().getDisplayMetrics().heightPixels;
        background = BitmapResampler.scaleBitmapWithCanvas(BitmapFactory.decodeResource(c.getResources(), R.drawable.tower), W, H);
        mask = BitmapResampler.scaleBitmapWithCanvas(BitmapFactory.decodeResource(c.getResources(), R.drawable.tower_map),  W, H);

        distancies = BitmapResampler.scaleBitmapWithCanvas(Bitmap.createBitmap(mask.getWidth(), mask.getHeight(), Bitmap.Config.ARGB_8888),  W, H);
        distanciesArray = new float[mask.getWidth()][mask.getHeight()];
        //Omplir matriu amb +Infinit
        Arrays.stream(distanciesArray).forEach(row -> Arrays.fill(row, Float.MAX_VALUE));

        towerArea = new int[mask.getWidth()][mask.getHeight()];

        buscaPuntDesti(mask);

        //Punto inicial
        distanciesArray[mDesti.x][mDesti.y] = 0;
        expandeixPuntDesti();
    }

    private void expandeixPuntDesti() {

        LinkedList<Point> llistaPunts = new LinkedList<>();
        llistaPunts.add(mDesti);

        while(llistaPunts.size() > 0){
            Point puntActual = llistaPunts.removeFirst();

            float d = distanciesArray[puntActual.x][puntActual.y];

            int [][] delta = {
                    {-1,0},
                    {1,0},
                    {0,-1},
                    {0,1},
                    {-1,-1},
                    {-1,1},
                    {1,-1},
                    {1,1}
            };

            for (int i = 0; i < delta.length; i++){
                Point p = new Point(puntActual.x + delta[i][0], puntActual.y + delta[i][1]);
                //si esta fuera del tablero entonces continue
                if(p.x < 0 || p.x >= mask.getWidth() || p.y < 0 || p.y >= mask.getHeight()) continue;
                //si el pixel es una mascara entonces continue
                if(Color.red(mask.getPixel(p.x,p.y)) > 200) continue;

                //pitagoras por si son diagonales
                float novaDistancia = (float) (d+Math.sqrt(
                        delta[i][0]*delta[i][0] +
                                delta[i][1]*delta[i][1]));

                if(distanciesArray[p.x][p.y] > novaDistancia){
                    distanciesArray[p.x][p.y] = novaDistancia;

                    distancies.setPixel(p.x, p.y, Color.rgb((int)(novaDistancia/10),
                                                            (int)(novaDistancia/10),
                                                            (int)(novaDistancia/10)));

                    llistaPunts.add(p);
                }
            }
        }


    }


    private void buscaPuntDesti(Bitmap mask) {
        for (int x = 0; x < mask.getWidth(); x++) {
            for (int y = 0; y < mask.getHeight(); y++) {
                int pixel = mask.getPixel(x, y);
                //rgba
                int r = Color.red(pixel);
                int g = Color.green(pixel);
                int b = Color.blue(pixel);
                int a = Color.alpha(pixel);
                if(b > 250){
                    //Punt de desti
                    mDesti = new Point(x,y);
                }

                if(g > 250){
                    //Punt de spawn
                    spawnPoints.add(new Point(x,y));
                }

                if(r > 250){
                    //Tower area
                    towerArea[x][y] = -1;
                }
            }
        }
        List<Point>spawnPoint2 = new ArrayList<>();
        spawnPoint2.add(spawnPoints.get(0));
        spawnPoint2.add(spawnPoints.get(spawnPoints.size()-1));

        spawnPoints.clear();
        spawnPoints = spawnPoint2;
    }

    public Bitmap getBackground() {
        return background;
    }

    public Bitmap getMask() {
        return mask;
    }

    public Bitmap getDistancies() {
        return distancies;
    }

    public Point getmDesti() {
        return mDesti;
    }

    public List<Point> getSpawnPoints() {
        return spawnPoints;
    }

    public float[][] getDistanciesArray() {
        return distanciesArray;
    }
}
