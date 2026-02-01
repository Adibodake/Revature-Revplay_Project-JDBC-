//package service;
//
//import model.Song;
//import java.util.List;
//import java.util.Scanner;
//
//public class MusicPlayerService {
//
//    private Scanner sc = new Scanner(System.in);
//
//    /**
//     * Play a list of songs (can be single song or playlist)
//     */
//    public void playSongs(List<Song> songs, int userId) {
//        if (songs == null || songs.isEmpty()) {
//            System.out.println("No songs to play.");
//            return;
//        }
//
//        int currentIndex = 0;
//        boolean repeatOne = false;
//        boolean repeatAll = false;
//
//        while (currentIndex < songs.size()) {
//            Song song = songs.get(currentIndex);
//            System.out.println("\n🎵 Now Playing: " + song.getTitle() + " [" + song.getGenre() + "]");
//            System.out.println("Duration: " + song.getDuration() + " seconds");
//
//            boolean songPlaying = true;
//
//            while (songPlaying) {
//                System.out.println("\nCommands: play | pause | next | prev | repeatOne | repeatAll | stop");
//                System.out.print("Enter command: ");
//                String command = sc.nextLine().trim().toLowerCase();
//
//                switch (command) {
//                    case "play" -> System.out.println("▶ Playing...");
//                    case "pause" -> System.out.println("⏸ Paused.");
//                    case "next" -> {
//                        songPlaying = false;
//                        currentIndex++;
//                    }
//                    case "prev" -> {
//                        songPlaying = false;
//                        currentIndex = Math.max(0, currentIndex - 1);
//                    }
//                    case "repeatone" -> {
//                        repeatOne = !repeatOne;
//                        System.out.println("Repeat One is now " + (repeatOne ? "ON" : "OFF"));
//                    }
//                    case "repeatall" -> {
//                        repeatAll = !repeatAll;
//                        System.out.println("Repeat All is now " + (repeatAll ? "ON" : "OFF"));
//                    }
//                    case "stop" -> {
//                        System.out.println("⏹ Stopped playback.");
//                        return;
//                    }
//                    default -> System.out.println("❌ Invalid command.");
//                }
//            }
//
//            // Handle repeat one
//            if (repeatOne) {
//                // currentIndex remains the same
//            } else {
//                currentIndex++;
//                if (repeatAll && currentIndex >= songs.size()) {
//                    currentIndex = 0; // loop back to first song
//                }
//            }
//        }
//
//        System.out.println("✅ Playback finished.");
//    }
//}

//
//package service;
//
//import model.Song;
//import java.util.List;
//import java.util.Scanner;
//
//public class MusicPlayerService {
//
//    private final Scanner sc = new Scanner(System.in);
//
//    // ✅ Only simulate player. Do NOT insert history here.
//    public void playSongs(List<Song> songs, int userId) {
//        if (songs == null || songs.isEmpty()) {
//            System.out.println("No songs to play.");
//            return;
//        }
//
//        int currentIndex = 0;
//        boolean repeatOne = false;
//        boolean repeatAll = false;
//
//        while (currentIndex < songs.size()) {
//            Song song = songs.get(currentIndex);
//
//            System.out.println("\n🎵 Now Playing: " + song.getTitle() + " [" + song.getGenre() + "]");
//            System.out.println("Duration: " + song.getDuration() + " seconds");
//
//            boolean songPlaying = true;
//
//            while (songPlaying) {
//                System.out.println("\nCommands: play | pause | next | prev | repeatOne | repeatAll | stop");
//                System.out.print("Enter command: ");
//                String command = sc.nextLine().trim().toLowerCase();
//
//                switch (command) {
//                    case "play" -> System.out.println("▶ Playing...");
//                    case "pause" -> System.out.println("⏸ Paused.");
//                    case "next" -> { songPlaying = false; currentIndex++; }
//                    case "prev" -> { songPlaying = false; currentIndex = Math.max(0, currentIndex - 1); }
//                    case "repeatone" -> {
//                        repeatOne = !repeatOne;
//                        System.out.println("Repeat One is now " + (repeatOne ? "ON" : "OFF"));
//                    }
//                    case "repeatall" -> {
//                        repeatAll = !repeatAll;
//                        System.out.println("Repeat All is now " + (repeatAll ? "ON" : "OFF"));
//                    }
//                    case "stop" -> {
//                        System.out.println("⏹ Stopped playback.");
//                        return;
//                    }
//                    default -> System.out.println("❌ Invalid command.");
//                }
//            }
//
//            if (!repeatOne) {
//                currentIndex++;
//                if (repeatAll && currentIndex >= songs.size()) currentIndex = 0;
//            }
//        }
//
//        System.out.println("✅ Playback finished.");
//    }
//}


package service;

import model.Song;

import java.util.List;
import java.util.Scanner;

public class MusicPlayerService {

    private final Scanner sc = new Scanner(System.in);

    // Existing method stays (no DB update here)
    public void playSongs(List<Song> songs, int userId) {
        playSongs(songs, userId, null);
    }

    // ✅ NEW overload: if songService is provided, it will update DB when song starts
    public void playSongs(List<Song> songs, int userId, SongService songService) {
        if (songs == null || songs.isEmpty()) {
            System.out.println("No songs to play.");
            return;
        }

        int currentIndex = 0;
        boolean repeatOne = false;
        boolean repeatAll = false;

        while (currentIndex < songs.size()) {
            Song song = songs.get(currentIndex);

            // ✅ Update DB only when song actually starts
            if (songService != null) {
                songService.playSong(userId, song.getSongId());
            }

            System.out.println("\n🎵 Now Playing: " + song.getTitle() + " [" + song.getGenre() + "]");
            System.out.println("Duration: " + song.getDuration() + " seconds");

            boolean songPlaying = true;

            while (songPlaying) {
                System.out.println("\nCommands: play | pause | next | prev | repeatOne | repeatAll | stop");
                System.out.print("Enter command: ");
                String command = sc.nextLine().trim().toLowerCase();

                switch (command) {
                    case "play" -> System.out.println("▶ Playing...");
                    case "pause" -> System.out.println("⏸ Paused.");
                    case "next" -> {
                        songPlaying = false;
                        currentIndex++;
                    }
                    case "prev" -> {
                        songPlaying = false;
                        currentIndex = Math.max(0, currentIndex - 1);
                    }
                    case "repeatone" -> {
                        repeatOne = !repeatOne;
                        System.out.println("Repeat One is now " + (repeatOne ? "ON" : "OFF"));
                    }
                    case "repeatall" -> {
                        repeatAll = !repeatAll;
                        System.out.println("Repeat All is now " + (repeatAll ? "ON" : "OFF"));
                    }
                    case "stop" -> {
                        System.out.println("⏹ Stopped playback.");
                        return;
                    }
                    default -> System.out.println("❌ Invalid command.");
                }
            }

            if (!repeatOne) {
                currentIndex++;
                if (repeatAll && currentIndex >= songs.size()) {
                    currentIndex = 0;
                }
            }
        }

        System.out.println("✅ Playback finished.");
    }
}
