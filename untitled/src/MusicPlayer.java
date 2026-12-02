public class MusicPlayer {

    private boolean powerState;
    private boolean songPlaying;
    private boolean songPaused;
    private boolean soundState;
    private int volume;

    public void turnOn(){
        powerState = true;
    }

    public void turnOff(){
        powerState = false;
    }

    public boolean getState(){
        return powerState;
    }

    public void playSong(){
        songPlaying = true;
        songPaused = false;
    }

    public void stopSong(){
        songPlaying = false;
        songPaused = false;
    }

    public void pauseSong(){
        if(songPlaying){
            songPlaying = false;
            songPaused = true;
        }
        else{
            throw new IllegalArgumentException("Not playing any song at the moment");
        }
    }

    public void resumeSong(){
        if(songPaused){
            songPlaying = true;
            songPaused = false;
        }
        else{
            throw new IllegalArgumentException("No paused song");
        }
    }

    public boolean getPlayState(){
        return songPlaying;
    }

    public boolean getPauseState(){
        return songPaused;
    }

    public boolean getStopState(){
        return songPlaying;
    }

    public void setVolume(int volume){
        this.volume = volume;
    }

    public void increaseVolume(){
        if(volume < 100) {
            volume++;
        }
        else {
            throw new IllegalArgumentException("Volume can't be above 100");
        }
    }

    public void decreaseVolume(){
        if(volume > 1) {
            volume--;
        }
        else {
            throw new IllegalArgumentException("Volume can't go below 1");
        }
    }

    public int getVolume(){
        return volume;
    }

    public void mute(){
        soundState = false;
    }

    public void unMute(){
        soundState = true;
    }

    public boolean getSoundState(){
        return soundState;
    }
}
