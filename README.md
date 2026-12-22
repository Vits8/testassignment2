# Assignment 2: Playlist

## 1. Overview & Diagram
The program implements the core domain model of a music application with strict encapsulation using `Artist`, `Song`, and `Playlist`. Artists are immutable, songs track plays and likes with validation, and playlists manage songs in fixed-capacity arrays without `ArrayList` or exceptions. Invalid or missing values fall back to safe defaults such as `"Unknown artist"`, `"Untitled"`, or `0`. Shared song references allow multiple playlists to observe the same play and like counts.

Class diagram: `docs/classes.png`

## 2. Compile & Run
```bash
javac -d out src/*.java
java -cp out Main
java -cp out LabTests
