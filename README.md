🏰 Tower Defense Game (Android, from scratch with Threads)

This project is a Tower Defense game built entirely from scratch in Android Studio, without using game engines like Unity.
It is both simple and complex: simple in gameplay mechanics, but complex in implementation because it relies on multithreading, custom rendering, and a fixed 30 FPS game loop.

🚀 Features

📱 Developed in Android Studio using Java.

🧵 Multithreaded architecture: separate threads handle rendering, game logic, and timing.

⏱️ Custom game loop locked at 30 FPS.

🖼️ Animated sprites using frame-by-frame loops.

🏹 Tower Defense gameplay with pathfinding enemies:

✈️ Flying enemy that goes directly towards the castle.

🐾 Ground enemies that always follow the shortest path along the route.

🎮 From-scratch engine: mimics basic Unity-like structure (update loop, rendering cycle, entity management).

📂 How it works

Game Loop
Runs at a fixed 30 FPS, controlling logic updates and screen redraws.

Threads

Rendering thread → draws sprites and UI

Logic thread → updates enemies, towers, collisions

Timer thread → syncs everything to the FPS clock

Pathfinding

Flying enemies → ignore terrain and move straight to the castle.

Ground enemies → follow the shortest available route using pathfinding.

Sprites
Animated using frame loops, cycling through images every tick.

🛠️ Requirements

Android Studio (latest)

Java 8+

Minimum SDK: API 21 (Android 5.0)

⚙️ Build & Run

Clone the repository:

git clone https://github.com/SrTaken/TowerDefense-AndroidStudio.git


Open in Android Studio.

Run on an emulator or real device.

🎮 Gameplay

Towers attack automatically when enemies enter their range.

Enemies spawn in waves and use different pathfinding strategies.

Player goal: prevent enemies from reaching the castle.

📸 Preview

30 FPS rendering

Animated towers and enemies

Multithreaded custom engine with pathfinding

(Add screenshots or GIFs here for GitHub presentation)

🌟 Future Improvements

Add different tower types and upgrades.

Improve flying enemy AI (randomized evasive paths).

Implement menus, level progression, and scores.

Add background music and sound effects.

Optimize multithreading (thread pooling).
