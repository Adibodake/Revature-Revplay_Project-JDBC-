package app;

import model.*;
import service.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

    private static final Scanner sc = new Scanner(System.in);

    private static final UserService userService = new UserService();
    private static final ArtistService artistService = new ArtistService();
    private static final SongService songService = new SongService();
    private static final FavoriteService favoriteService = new FavoriteService();
    private static final PlaylistService playlistService = new PlaylistService();
    private static final ListeningHistoryService historyService = new ListeningHistoryService();
    private static final MusicPlayerService musicPlayerService = new MusicPlayerService();

    private static User loggedInUser = null;

    public static void main(String[] args) {

        while (true) {

            System.out.println("\n========== RevPlay ==========");
            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("3. Exit");

            if (loggedInUser != null) {

                System.out.println("\n----- USER / ARTIST ACTIONS -----");
                System.out.println("4. Become Artist");
                System.out.println("5. Register Artist Profile");
                System.out.println("6. Add Song");
                System.out.println("7. List Songs");
                System.out.println("8. Play Song");
                System.out.println("9. Add to Favorites");
                System.out.println("10. View Favorite Songs");

                System.out.println("\n----- PLAYLIST OPTIONS -----");
                System.out.println("11. Create Playlist");
                System.out.println("12. View My Playlists");
                System.out.println("13. Add Song To Playlist");
                System.out.println("14. Remove Song From Playlist");
                System.out.println("15. View Playlist Songs");
                System.out.println("16. Play Playlist");
                System.out.println("17. Update Playlist");
                System.out.println("18. Delete Playlist");
                System.out.println("19. View Public Playlists");

                System.out.println("\n----- HISTORY & DISCOVERY -----");
                System.out.println("20. Recently Played");
                System.out.println("21. Listening History");
                System.out.println("22. Search Library");
                System.out.println("23. Browse by Genre");
                System.out.println("24. Browse by Artist");

                System.out.println("\n----- STATS -----");
                System.out.println("26. Trending Songs");

                if ("ARTIST".equalsIgnoreCase(loggedInUser.getRole())) {
                    System.out.println("27. Artist Dashboard (My Song Stats)");
                    System.out.println("28. Who Favorited My Songs");
                }

                System.out.println("\n25. Logout");
            }

            System.out.print("\nEnter choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1 -> register();
                case 2 -> login();
                case 3 -> System.exit(0);

                // USER / ARTIST
                case 4 -> becomeArtist();
                case 5 -> registerArtistProfile();
                case 6 -> addSong();
                case 7 -> listSongs();
                case 8 -> playSong();
                case 9 -> addFavorite();
                case 10 -> viewFavorites();

                // PLAYLIST
                case 11 -> createPlaylist();
                case 12 -> viewPlaylists();
                case 13 -> addSongToPlaylist();
                case 14 -> removeSongFromPlaylist();
                case 15 -> viewPlaylistSongs();
                case 16 -> playPlaylist();
                case 17 -> updatePlaylist();
                case 18 -> deletePlaylist();
                case 19 -> viewPublicPlaylists();

                // HISTORY & DISCOVERY
                case 20 -> viewRecentlyPlayed();
                case 21 -> viewListeningHistory();
                case 22 -> searchLibrary();
                case 23 -> browseByGenre();
                case 24 -> browseByArtist();

                // STATS
                case 26 -> viewTrendingSongs();
                case 27 -> viewArtistSongStats();
                case 28 -> viewWhoFavoritedMySongs();

                case 25 -> logout();

                default -> System.out.println("❌ Invalid choice");
            }
        }
    }

    // ================= REGISTER =================
    private static void register() {
        System.out.print("Name: ");
        String name = sc.nextLine();
        System.out.print("Email: ");
        String email = sc.nextLine();
        System.out.print("Password: ");
        String password = sc.nextLine();

        User user = new User();
        user.setName(name);
        user.setEmail(email);
        user.setPassword(password);
        user.setRole("USER");

        int id = userService.register(user);
        if (id > 0) {
            user.setUserId(id);
            loggedInUser = user;
            System.out.println("✅ Registration successful!");
        } else {
            System.out.println("❌ Registration failed.");
        }
    }

    // ================= LOGIN =================
    private static void login() {
        System.out.print("Email: ");
        String email = sc.nextLine();
        System.out.print("Password: ");
        String password = sc.nextLine();

        loggedInUser = userService.login(email, password);
        System.out.println(loggedInUser != null
                ? "✅ Login successful!"
                : "❌ Invalid credentials");
    }

    // ================= LOGOUT =================
    private static void logout() {
        loggedInUser = null;
        System.out.println("👋 Logged out successfully");
    }

    // ================= ARTIST =================
    private static void becomeArtist() {
        if (!checkLogin()) return;
        System.out.println(userService.becomeArtist(loggedInUser)
                ? "🎉 You are now an ARTIST"
                : "❌ Cannot upgrade role");
    }

    private static void registerArtistProfile() {
        if (!checkLogin()) return;

        System.out.print("Bio: ");
        String bio = sc.nextLine();
        System.out.print("Genre: ");
        String genre = sc.nextLine();
        System.out.print("Social Links: ");
        String links = sc.nextLine();

        Artist artist = new Artist();
        artist.setUserId(loggedInUser.getUserId());
        artist.setBio(bio);
        artist.setGenre(genre);
        artist.setSocialLinks(links);

        System.out.println(artistService.addArtist(artist)
                ? "✅ Artist profile created"
                : "❌ Failed");
    }

    // ================= SONGS =================
    private static void addSong() {
        if (!checkLogin()) return;

        int artistId = songService.getArtistIdByUserId(loggedInUser.getUserId());
        if (artistId == -1) {
            System.out.println("❌ Create artist profile first");
            return;
        }

        System.out.print("Title: ");
        String title = sc.nextLine();
        System.out.print("Album ID: ");
        int albumId = sc.nextInt();
        sc.nextLine();
        System.out.print("Genre: ");
        String genre = sc.nextLine();
        System.out.print("Duration (sec): ");
        int duration = sc.nextInt();
        sc.nextLine();

        Song s = new Song();
        s.setTitle(title);
        s.setAlbumId(albumId);
        s.setArtistId(artistId);
        s.setGenre(genre);
        s.setDuration(duration);

        System.out.println(songService.addSong(s)
                ? "✅ Song uploaded"
                : "❌ Upload failed");
    }

    private static void listSongs() {
        songService.getAllSongs()
                .forEach(s -> System.out.println(
                        s.getSongId() + ". " + s.getTitle() + " [" + s.getGenre() + "] Plays: " + s.getPlayCount()));
    }

    private static void playSong() {
        if (!checkLogin()) return;
        listSongs();
        System.out.print("Song ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        Song s = songService.getSongById(id);
        if (s == null) {
            System.out.println("❌ Invalid Song ID");
            return;
        }

        // ✅ updates history + recent + play_count using player overload
        musicPlayerService.playSongs(List.of(s), loggedInUser.getUserId(), songService);
    }

    // ================= FAVORITES =================
    private static void addFavorite() {
        if (!checkLogin()) return;
        listSongs();
        System.out.print("Song ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.println(favoriteService.addFavorite(loggedInUser.getUserId(), id)
                ? "✅ Added to favorites"
                : "❌ Failed");
    }

    private static void viewFavorites() {
        if (!checkLogin()) return;

        List<Integer> favIds = favoriteService.getFavoriteSongIds(loggedInUser.getUserId());
        if (favIds.isEmpty()) {
            System.out.println("No favorites.");
            return;
        }

        for (int id : favIds) {
            Song s = songService.getSongById(id);
            if (s != null) System.out.println(s.getSongId() + ". " + s.getTitle() + " [" + s.getGenre() + "]");
        }
    }

    // ================= PLAYLIST =================
    private static void createPlaylist() {
        if (!checkLogin()) return;

        System.out.print("Name: ");
        String name = sc.nextLine();
        System.out.print("Description: ");
        String desc = sc.nextLine();

        Playlist p = new Playlist();
        p.setUserId(loggedInUser.getUserId());
        p.setName(name);
        p.setDescription(desc);
        p.setPublic(true);

        System.out.println(playlistService.createPlaylist(p)
                ? "✅ Playlist created"
                : "❌ Failed");
    }

    private static void viewPlaylists() {
        if (!checkLogin()) return;

        List<Playlist> list = playlistService.getUserPlaylists(loggedInUser.getUserId());
        if (list.isEmpty()) {
            System.out.println("No playlists.");
            return;
        }
        list.forEach(p -> System.out.println(p.getPlaylistId() + ". " + p.getName() + " (Public: " + p.isPublic() + ")"));
    }

    private static void addSongToPlaylist() {
        if (!checkLogin()) return;

        viewPlaylists();
        System.out.print("Playlist ID: ");
        int pid = sc.nextInt();
        sc.nextLine();

        listSongs();
        System.out.print("Song ID: ");
        int sid = sc.nextInt();
        sc.nextLine();

        System.out.println(
                playlistService.addSongToPlaylist(loggedInUser.getUserId(), pid, sid)
                        ? "✅ Song added"
                        : "❌ Failed");
    }

    private static void removeSongFromPlaylist() {
        if (!checkLogin()) return;

        viewPlaylists();
        System.out.print("Playlist ID: ");
        int pid = sc.nextInt();
        sc.nextLine();

        System.out.print("Song ID: ");
        int sid = sc.nextInt();
        sc.nextLine();

        System.out.println(
                playlistService.removeSongFromPlaylist(loggedInUser.getUserId(), pid, sid)
                        ? "✅ Song removed"
                        : "❌ Failed");
    }

    private static void viewPlaylistSongs() {
        if (!checkLogin()) return;

        viewPlaylists();
        System.out.print("Playlist ID: ");
        int pid = sc.nextInt();
        sc.nextLine();

        List<Integer> ids = playlistService.getPlaylistSongIds(pid);
        if (ids.isEmpty()) {
            System.out.println("No songs in playlist.");
            return;
        }

        for (int id : ids) {
            Song s = songService.getSongById(id);
            if (s != null) System.out.println(s.getSongId() + ". " + s.getTitle() + " [" + s.getGenre() + "]");
        }
    }

    private static void playPlaylist() {
        if (!checkLogin()) return;

        viewPlaylists();
        System.out.print("Playlist ID: ");
        int pid = sc.nextInt();
        sc.nextLine();

        List<Integer> ids = playlistService.getPlaylistSongIds(pid);
        if (ids.isEmpty()) {
            System.out.println("No songs in playlist.");
            return;
        }

        List<Song> songs = new ArrayList<>();
        for (int id : ids) {
            Song s = songService.getSongById(id);
            if (s != null) songs.add(s);
        }

        musicPlayerService.playSongs(songs, loggedInUser.getUserId(), songService);
    }

    private static void updatePlaylist() {
        if (!checkLogin()) return;

        viewPlaylists();
        System.out.print("Playlist ID: ");
        int pid = sc.nextInt();
        sc.nextLine();

        System.out.print("New Name: ");
        String name = sc.nextLine();
        System.out.print("New Description: ");
        String desc = sc.nextLine();
        System.out.print("Public (true/false): ");
        boolean pub = sc.nextBoolean();
        sc.nextLine();

        System.out.println(
                playlistService.updatePlaylist(loggedInUser.getUserId(), pid, name, desc, pub)
                        ? "✅ Updated"
                        : "❌ Failed");
    }

    private static void deletePlaylist() {
        if (!checkLogin()) return;

        viewPlaylists();
        System.out.print("Playlist ID: ");
        int pid = sc.nextInt();
        sc.nextLine();

        System.out.println(
                playlistService.deletePlaylist(loggedInUser.getUserId(), pid)
                        ? "✅ Deleted"
                        : "❌ Failed");
    }

    private static void viewPublicPlaylists() {
        if (!checkLogin()) return;

        System.out.print("Keyword: ");
        String key = sc.nextLine();

        List<Playlist> list = playlistService.getPublicPlaylists(key, loggedInUser.getUserId());
        if (list.isEmpty()) {
            System.out.println("No public playlists found.");
            return;
        }

        list.forEach(p -> System.out.println(p.getPlaylistId() + ". " + p.getName() + " | By userId: " + p.getUserId()));
    }

    // ================= HISTORY =================
    private static void viewRecentlyPlayed() {
        if (!checkLogin()) return;

        List<Integer> ids = historyService.getRecentlyPlayed(loggedInUser.getUserId());
        if (ids.isEmpty()) {
            System.out.println("No recently played songs.");
            return;
        }

        for (int id : ids) {
            Song s = songService.getSongById(id);
            if (s != null) System.out.println(s.getSongId() + ". " + s.getTitle());
        }
    }

    private static void viewListeningHistory() {
        if (!checkLogin()) return;

        List<Integer> ids = historyService.getHistory(loggedInUser.getUserId());
        if (ids.isEmpty()) {
            System.out.println("No listening history.");
            return;
        }

        for (int id : ids) {
            Song s = songService.getSongById(id);
            if (s != null) System.out.println(s.getSongId() + ". " + s.getTitle());
        }
    }

    // ================= SEARCH =================
    private static void searchLibrary() {
        if (!checkLogin()) return;

        System.out.print("Keyword: ");
        String key = sc.nextLine();

        songService.searchSongs(key).forEach(s -> System.out.println(s.getTitle()));
    }

    private static void browseByGenre() {
        if (!checkLogin()) return;

        System.out.print("Genre: ");
        String genre = sc.nextLine();

        songService.getSongsByGenre(genre).forEach(s -> System.out.println(s.getTitle()));
    }

    private static void browseByArtist() {
        if (!checkLogin()) return;

        System.out.print("Artist Name: ");
        String name = sc.nextLine();

        Artist a = artistService.getArtistByName(name);
        if (a == null) {
            System.out.println("❌ Artist not found.");
            return;
        }

        songService.getSongsByArtist(a.getArtistId()).forEach(s -> System.out.println(s.getTitle()));
    }

    // ================= STATS =================
    private static void viewTrendingSongs() {
        if (!checkLogin()) return;

        System.out.println("\n🔥 Top Trending Songs 🔥");
        List<Song> list = songService.getTrendingSongs();

        if (list.isEmpty()) {
            System.out.println("No songs available.");
            return;
        }

        list.forEach(s -> System.out.println(
                s.getSongId() + ". " + s.getTitle() + " [" + s.getGenre() + "] Plays: " + s.getPlayCount()
        ));
    }

    private static void viewArtistSongStats() {
        if (!checkLogin()) return;

        if (!"ARTIST".equalsIgnoreCase(loggedInUser.getRole())) {
            System.out.println("❌ Only ARTIST can view this.");
            return;
        }

        int artistId = songService.getArtistIdByUserId(loggedInUser.getUserId());
        if (artistId == -1) {
            System.out.println("❌ Artist profile not found.");
            return;
        }

        System.out.println("\n🎤 My Songs & Play Count");
        List<Song> list = songService.getMySongsWithStats(artistId);

        if (list.isEmpty()) {
            System.out.println("No uploaded songs yet.");
            return;
        }

        list.forEach(s -> System.out.println(
                s.getSongId() + ". " + s.getTitle() + " | Plays: " + s.getPlayCount()
        ));
    }

    private static void viewWhoFavoritedMySongs() {
        if (!checkLogin()) return;

        if (!"ARTIST".equalsIgnoreCase(loggedInUser.getRole())) {
            System.out.println("❌ Only ARTIST can view this.");
            return;
        }

        int artistId = songService.getArtistIdByUserId(loggedInUser.getUserId());
        if (artistId == -1) {
            System.out.println("❌ Artist profile not found.");
            return;
        }

        System.out.println("\n❤️ Users Who Favorited My Songs");
        List<String> users = songService.getUsersWhoFavoritedMySongs(artistId);

        if (users.isEmpty()) {
            System.out.println("No users yet.");
            return;
        }

        users.forEach(u -> System.out.println("• " + u));
    }

    // ================= HELPER =================
    private static boolean checkLogin() {
        if (loggedInUser == null) {
            System.out.println("❌ Please login first");
            return false;
        }
        return true;
    }
}
