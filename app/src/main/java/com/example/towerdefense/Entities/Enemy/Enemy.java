package com.example.towerdefense.Entities.Enemy;

public interface Enemy {
    void takeDamage(int damage);

    //Util para ver si esta vivo y asi la torre no targetee a ese bicho
    int getHealth();
}
