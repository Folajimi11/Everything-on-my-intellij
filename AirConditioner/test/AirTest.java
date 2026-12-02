import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class AirTest {

    @Test
    public void testThatWhenTheAcIsOffItCanBeTurnedOn(){
        AirConditioner airConditioner = new AirConditioner();
        assertFalse(airConditioner.isOff());

        airConditioner.turnOn();
        assertTrue(airConditioner.isOn());
    }

    @Test
    public void testThatMyAcIsOnWhenITurnItOffItGoesOff(){
        AirConditioner airConditioner = new AirConditioner();

        airConditioner.turnOn();
        assertTrue(airConditioner.isOn());

        airConditioner.turnOff();
        assertFalse(airConditioner.isOff());
    }

    @Test
    public void testThatWhenIIncreaseTemperatureItCanBeIncreased(){
        AirConditioner airConditioner = new AirConditioner();

        assertEquals(17, airConditioner.increaseTemp());
    }

    @Test
    public void testThatWhenIDecreaseTemperatureItCanBeDecreased(){
        AirConditioner airConditioner = new AirConditioner();

        assertEquals(29, airConditioner.decreaseTemp());
    }

    @Test
    public void testThatWhenIIncreaseTemperatureBeyond30TemperatureIsStill30(){
        AirConditioner airConditioner = new AirConditioner();

        assertEquals(30, airConditioner.beyond30());
    }

    @Test
    public void testThatWhenIDecreaseTemperatureBeyond16TemperatureIsStill16(){
        AirConditioner airConditioner = new AirConditioner();

        assertEquals(16, airConditioner.below16());
    }

}
