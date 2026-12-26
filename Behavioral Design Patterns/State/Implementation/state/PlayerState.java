package state;

public interface PlayerState {

    void Play(MusicPlayer player);

    void Pause(MusicPlayer player);

    void Stop(MusicPlayer player);
}