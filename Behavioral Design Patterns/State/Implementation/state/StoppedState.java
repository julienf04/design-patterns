package state;

public class StoppedState implements PlayerState {

    @Override
    public void Play(MusicPlayer player) {
        System.out.println("Starting playback.");

        player.SetState(new PlayingState());
    }

    @Override
    public void Pause(MusicPlayer player) {
        System.out.println("Cannot pause: player is stopped.");
    }

    @Override
    public void Stop(MusicPlayer player) {
        System.out.println("Player is already stopped.");
    }
}