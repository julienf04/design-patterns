package state;

public class PlayingState implements PlayerState {

    @Override
    public void Play(MusicPlayer player) {
        System.out.println("Player is already playing.");
    }

    @Override
    public void Pause(MusicPlayer player) {
        System.out.println("Pausing playback.");

        player.SetState(new PausedState());
    }

    @Override
    public void Stop(MusicPlayer player) {
        System.out.println("Stopping playback.");

        player.SetState(new StoppedState());
    }
}