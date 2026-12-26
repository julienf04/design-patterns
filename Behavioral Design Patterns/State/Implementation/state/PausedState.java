package state;

public class PausedState implements PlayerState {

    @Override
    public void Play(MusicPlayer player) {
        System.out.println("Resuming playback.");

        player.SetState(new PlayingState());
    }

    @Override
    public void Pause(MusicPlayer player) {
        System.out.println("Player is already paused.");
    }

    @Override
    public void Stop(MusicPlayer player) {
        System.out.println("Stopping playback.");

        player.SetState(new StoppedState());
    }
}