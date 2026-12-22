# Assignment 2: Playlist

## 1. Overview & Diagram
The program implements the core domain model of a music application with strict encapsulation using `Artist`, `Song`, and `Playlist`. Artists are immutable, songs track plays and likes with validation, and playlists manage songs in fixed-capacity arrays without `ArrayList` or exceptions. Invalid or missing values fall back to safe defaults such as `"Unknown artist"`, `"Untitled"`, or `0`. Shared song references allow multiple playlists to observe the same play and like counts.

Class diagram: `docs/classes.png`


## 2. Compile & Run
```bash
javac -d out src/*.java
java -cp out Main
java -cp out LabTests

Screenshots:

docsmain.png

docs/tests.png

docs/diagram.png

3. Design Notes
Why getArtist() may return the object itself while getSongs() must return a copy: Artist is immutable (all fields final, no setters), so exposing the reference cannot corrupt state; Playlist's internal array holds mutable ordering/slots, so returning a defensive copy prevents external code from mutating the playlist's contents directly. Why Playlist to Song is aggregation: a Song exists independently of any Playlist and can belong to multiple playlists at once; removing or discarding a playlist does not destroy the song. Bug encountered and fix: while shifting elements in remove(int index), forgetting to clear the last occupied slot left a stale reference at songs[count]; fixed by setting songs[count - 1] = null and decrementing count.
