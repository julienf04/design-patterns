package state;

public class App {

    public static void main(String[] args) {

        // Create the music player.
        MusicPlayer player = new MusicPlayer();

        // Start playing music.
        player.Play();

        // Try to play music again.
        player.Play();

        // Pause the music.
        player.Pause();

        // Try to pause the music again.
        player.Pause();

        // Resume playing music.
        player.Play();

        // Stop the music.
        player.Stop();

        // Try to stop the music again.
        player.Stop();

        // Try to pause while stopped.
        player.Pause();
    }
}