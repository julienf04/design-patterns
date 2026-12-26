package state;

import java.util.Objects;

public class MusicPlayer {

    private PlayerState state;

    public MusicPlayer() {
        this.state = new StoppedState();
    }

    public void Play() {
        state.Play(this);
    }

    public void Pause() {
        state.Pause(this);
    }

    public void Stop() {
        state.Stop(this);
    }

    void SetState(PlayerState state) {
        this.state = Objects.requireNonNull(state);
    }
}