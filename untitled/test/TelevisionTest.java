import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class TelevisionTest {

    @Test
    public void testThatMyTelevisionIsOffByDefaultAndCanBeTurnedOn(){
        Television television = new Television();

        assertEquals(false, television.getState());

        television.turnOn();
        assertEquals(true, television.getState());
    }

    @Test
    public void testThatMyTelevisionIsOnAndCanBeTurnedOff(){
        Television television = new Television();

        television.turnOn();
        assertEquals(true, television.getState());

        television.turnOff();
        assertEquals(false, television.getState());
    }

    @Test
    public void testThatIIncreaseTheVolume_ItIncreases(){
        Television television = new Television();

        television.setVolume(30);
        television.increaseVolume();
        assertEquals(31, television.getVolume());
    }

    @Test
    public void testThatIDecreaseTheVolume_ItDecreases(){
        Television television = new Television();

        television.setVolume(30);
        television.decreaseVolume();
        assertEquals(29, television.getVolume());
    }

    @Test
    public void testThatIMuteTheTelevision_TheSoundIsOff(){
        Television television = new Television();

        television.mute();
        assertFalse(television.getSoundState());
    }

    @Test
    public void testThatIUnmuteTheTelevision_TheSoundShouldReturn(){
        Television television = new Television();

        television.mute();
        assertFalse(television.getSoundState());

        television.unMute();
        assertTrue(television.getSoundState());
    }

    @Test
    public void testThatIChangeChannel_TheTelevisionChannelChanges(){
        Television television = new Television();

        television.changeChannel(10);
        assertEquals(10, television.getChannel());

    }

    @Test
    public void testThatIIncreaseTheBrightness_BrightnessIncreases(){
        Television television = new Television();

        television.increaseBrightness();
        assertEquals(1, television.getBrightness());
    }

    @Test
    public void testThatIDecreaseTheBrightness_BrightnessDecreases(){
        Television television = new Television();

        television.increaseBrightness();
        television.increaseBrightness();
        assertEquals(2, television.getBrightness());

        television.decreaseBrightness();
        assertEquals(1, television.getBrightness());
    }

    @Test
    public void testThatVolumeCantGoAbove_100(){
        Television television = new Television();

        try{
            television.setVolume(108);
        }
        catch (IllegalArgumentException e){
            System.out.println(e.getMessage());
        }
    }

    @Test
    public void testThatVolumeCantGoBelow_0(){
        Television television = new Television();

        try{
            television.setVolume(-2);
        }
        catch (IllegalArgumentException e){
            System.out.println(e.getMessage());
        }

    }

    @Test
    public void testThatIfISelectAnInvalidChannel_TelevisionShouldRejectTheChannel(){
        Television television = new Television();

        try{
            television.changeChannel(101);
        }
        catch (IllegalArgumentException e){
            System.out.println(e.getMessage());
        }
       finally {
            System.out.println("Television test completed");
        }
    }

}
