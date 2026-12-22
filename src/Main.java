public class Main {
    public static void main(String[] args) {
        Artist artist1 = new Artist("ABBA", "pop", 1990);
        Artist artist2 = new Artist("The circuis", "indie", 2021);

        Song s1 = new Song("Dancing queen", artist1, 185);
        Song s2 = new Song("Winner takes it all", artist1, 210);
        Song s3 = new Song("Autumn Wind", artist2, 240);
        Song s4 = new Song("Haru", artist2, 165);

        Artist invalidArtist = new Artist("   ", null, 1850);
        Song invalidSong = new Song("", null, 5000);
        System.out.println("Invalid artist: " + invalidArtist);
        System.out.println("Invalid song: " + invalidSong);

        Playlist morning = new Playlist("Morning Mix", 10);
        Playlist road = new Playlist("Road Trip", 10);

        morning.add(s1);
        morning.add(s2);
        morning.add(s3);

        road.add(s3);
        road.add(s4);

        morning.playAll();
        morning.playAll();
        morning.playAll();

        s1.like();
        s1.like();
        s3.like();
        s4.play();
        s4.like();

        System.out.println("--- Morning report ---");
        morning.printReport();

        System.out.println("--- Road report ---");
        road.printReport();

        System.out.println("Shared song plays in morning: " + morning.get(2).getPlays()
                + ", in road: " + road.get(0).getPlays());

        morning.moveUp(2);
        System.out.println("After moveUp(2) in morning, index 1 is: " + morning.get(1).getTitle());

        Song removed = morning.remove(0);
        System.out.println("Removed from morning: " + (removed != null ? removed.getTitle() : "null"));

        Song top = morning.mostPlayed();
        System.out.println("Most played in morning: " + (top != null ? top.getTitle() : "null"));

        Song[] copy = morning.getSongs();
        Song originalFirst = morning.get(0);
        copy[0] = s4;
        System.out.println("Copy proof -> playlist index 0 still: "
                + (morning.get(0) == originalFirst) + ", copy index 0 changed: " + (copy[0] == s4));
    }
}
