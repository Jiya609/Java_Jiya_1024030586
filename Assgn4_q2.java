import java.util.*;

class Song {
    String title;
    String artist;

    Song(String title, String artist) {
        this.title = title;
        this.artist = artist;
    }

    public String toString() {
        return title + " - " + artist;
    }
}

class MediaPlayer {
    LinkedList<Song> playlist = new LinkedList<>();
    LinkedList<Song> history = new LinkedList<>();

    void addSong(Song song) {
        playlist.add(song);
        System.out.println(song.title + " added to playlist.");
    }

    void addPrioritySong(Song song) {
        playlist.addFirst(song);
        System.out.println(song.title + " added at the front.");
    }

    void removeDuplicates(String title) {
        HashSet<String> seen = new HashSet<>();

        Iterator<Song> iterator = playlist.iterator();

        while (iterator.hasNext()) {
            Song song = iterator.next();

            if (song.title.equalsIgnoreCase(title)) {
                if (seen.contains(song.title.toLowerCase())) {
                    iterator.remove();
                } else {
                    seen.add(song.title.toLowerCase());
                }
            }
        }
    }

    void playSong(Song song) {
        history.add(song);

        System.out.println("Now playing: " + song);
    }

    void showHistory() {
        System.out.println("\nRecently Played Songs:");

        for (Song song : history) {
            System.out.println(song);
        }
    }

    void traverseForward() {
        System.out.println("\nPlaylist (Forward):");

        ListIterator<Song> iterator = playlist.listIterator();

        while (iterator.hasNext()) {
            System.out.println(iterator.next());
        }
    }

    void traverseBackward() {
        System.out.println("\nPlaylist (Backward):");

        ListIterator<Song> iterator = playlist.listIterator(playlist.size());

        while (iterator.hasPrevious()) {
            System.out.println(iterator.previous());
        }
    }
}

public class MediaPlayerQueueEngine {
    public static void main(String[] args) {
        MediaPlayer player = new MediaPlayer();

        Song s1 = new Song("Perfect", "Ed Sheeran");
        Song s2 = new Song("Shape of You", "Ed Sheeran");
        Song s3 = new Song("Blinding Lights", "The Weeknd");
        Song s4 = new Song("Perfect", "Ed Sheeran");

        player.addSong(s1);
        player.addSong(s2);
        player.addSong(s3);
        player.addSong(s4);

        player.addPrioritySong(new Song("Levitating", "Dua Lipa"));

        player.removeDuplicates("Perfect");

        player.playSong(s1);
        player.playSong(s2);

        player.traverseForward();
        player.traverseBackward();

        player.showHistory();
    }
}
