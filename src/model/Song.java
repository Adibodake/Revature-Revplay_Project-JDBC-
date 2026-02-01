package model;

public class Song {
    private int songId;
    private String title;
    private int albumId;
    private int artistId;
    private String genre;
    private int duration; // in seconds
    private int playCount;

    public Song() {}

    public Song(int songId, String title, int albumId, int artistId, String genre, int duration, int playCount) {
        this.songId = songId;
        this.title = title;
        this.albumId = albumId;
        this.artistId = artistId;
        this.genre = genre;
        this.duration = duration;
        this.playCount = playCount;
    }

    // Getters & Setters
    public int getSongId() { return songId; }
    public void setSongId(int songId) { this.songId = songId; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public int getAlbumId() { return albumId; }
    public void setAlbumId(int albumId) { this.albumId = albumId; }
    public int getArtistId() { return artistId; }
    public void setArtistId(int artistId) { this.artistId = artistId; }
    public String getGenre() { return genre; }
    public void setGenre(String genre) { this.genre = genre; }
    public int getDuration() { return duration; }
    public void setDuration(int duration) { this.duration = duration; }
    public int getPlayCount() { return playCount; }
    public void setPlayCount(int playCount) { this.playCount = playCount; }
}
