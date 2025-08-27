class InvalidSongException extends Exception {
    public InvalidSongException(String message) {
        super(message);
    }
}

abstract class Song {
    private String title;
    private String artist;

    public Song(String title, String artist) throws InvalidSongException {
        if (title == null || title.isEmpty() || artist == null || artist.isEmpty()) {
            throw new InvalidSongException("Song title and artist must be provided!");
        }
        this.title = title;
        this.artist = artist;
    }

    public String getTitle() {
        return title;
    }

    public String getArtist() {
        return artist;
    }

    public abstract void play();
}

class MP3Song extends Song {
    public MP3Song(String title, String artist) throws InvalidSongException {
        super(title, artist);
    }

    public void play() {
        System.out.println("Playing MP3: " + getTitle() + " by " + getArtist());
    }
}

class FLACSong extends Song {
    public FLACSong(String title, String artist) throws InvalidSongException {
        super(title, artist);
    }

    public void play() {
        System.out.println("Playing FLAC: " + getTitle() + " by " + getArtist());
    }
}

public class MusicLibrarySystem {
    public static void main(String[] args) {
        try {
            Song s1 = new MP3Song("Shape of You", "Ed Sheeran");
            Song s2 = new FLACSong("Bohemian Rhapsody", "Queen");

            s1.play();
            s2.play();
        } catch (InvalidSongException e) {
            System.out.println(e.getMessage());
        }
    }
}

