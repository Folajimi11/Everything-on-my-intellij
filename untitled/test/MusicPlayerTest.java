import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MusicPlayerTest {
    MusicPlayer musicPlayer;

    @BeforeEach
    public void setUp(){
        musicPlayer = new MusicPlayer();
    }

    @Test
    public void testThatICanTurnOnMusicPLayer_MusicPlayerShouldBeOn(){
        musicPlayer.turnOn();
        assertEquals(true, musicPlayer.getState());
    }

    @Test
    public void testThatICanTurnOffMusicPLayer_MusicPlayerShouldBeOff(){
        musicPlayer.turnOn();
        assertEquals(true, musicPlayer.getState());

        musicPlayer.turnOff();
        assertEquals(false, musicPlayer.getState());
    }

    @Test
    public void testThatICanICanPlayASong_SongShouldStartPlaying(){
        musicPlayer.playSong();
        assertEquals(true, musicPlayer.getPlayState());
    }

    @Test
    public void testThatWhenIPauseASong_SongShouldStopTemporarily(){
        musicPlayer.playSong();
        assertEquals(true, musicPlayer.getPlayState());

        musicPlayer.pauseSong();
        assertEquals(true, musicPlayer.getPauseState());
    }

    @Test
    public void testThatWhenIStopASong_SongShouldStopCompletely(){
        musicPlayer.playSong();
        assertEquals(true, musicPlayer.getPlayState());

        musicPlayer.stopSong();
        assertEquals(false, musicPlayer.getStopState() );
    }

    @Test
    public void testThatIfIIncreaseTheVolumeOfTheMusicPlayer_ItIncreases(){
        musicPlayer.increaseVolume();
        assertEquals(1, musicPlayer.getVolume());
    }

    @Test
    public void testThatIfIDecreaseTheVolumeOfTheMusicPlayer_ItDecreases(){
        musicPlayer.increaseVolume();
        musicPlayer.increaseVolume();
        assertEquals(2, musicPlayer.getVolume());

        musicPlayer.decreaseVolume();
        assertEquals(1, musicPlayer.getVolume());
    }

    @Test
    public void testThatIfIMuteTheMusicPlayer_TheSoundIsOff(){
        musicPlayer.mute();
        assertEquals(false, musicPlayer.getSoundState());
    }

    @Test
    public void testThatIfUnmuteTheMusicPlayer_TheSoundComesBackOn(){
        musicPlayer.mute();
        assertEquals(false, musicPlayer.getSoundState());

        musicPlayer.unMute();
        assertEquals(true, musicPlayer.getSoundState());
    }

    @Test
    public void testThatICantIncreaseVolumeAbove_100(){
        musicPlayer.setVolume(100);
        assertEquals(100, musicPlayer.getVolume() );

        try{
            musicPlayer.increaseVolume();

        }
        catch (IllegalArgumentException e){
            System.out.println(e.getMessage());
        }
    }

    @Test
    public void testThatICantDecreaseVolumeBelow_1(){
        musicPlayer.setVolume(1);
        assertEquals(1, musicPlayer.getVolume() );

        try{
            musicPlayer.decreaseVolume();
        }
        catch (IllegalArgumentException e){
            System.out.println(e.getMessage());
        }
    }
}