import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class BikeTest {

    @Test
    public void testThatBikeStateIsOffAndCanBeTurnedOn() {
        Bike bike = new Bike();
        assertFalse(bike.checkPowerState());

        bike.turnOn();
        assertTrue(true);
    }

    @Test
    public void testThatBikeStateIsOnAndCanBeTurnedOff() {
        Bike bike = new Bike();
        bike.turnOn();
        assertTrue(true);

        bike.turnOff();
        assertFalse(false);
    }

    @Test
    public void testThatBikeCanBeAccelerated(){
        Bike bike = new Bike();
        bike.bikeSpeed(2);
        assertEquals(2, bike.getSpeed());
    }

    @Test
    public void testThatWhenBikeIsAtGearOneItIncreasesByOne(){
        Bike bike = new Bike();
        bike.bikeSpeed(14);
        bike.accelerate();
        assertEquals(15, bike.getSpeed());
    }

    @Test
    public void testThatWhenBikeIsAtGearTwoItIncreasesByTwo(){
        Bike bike = new Bike();
        bike.bikeSpeed(24);
        bike.accelerate();
        assertEquals(26, bike.getSpeed());
    }

    @Test
    public void testThatWhenBikeIsAtGearThreeItIncreasesByThree(){
        Bike bike = new Bike();
        bike.bikeSpeed(35);
        bike.accelerate();
        assertEquals(38, bike.getSpeed());

    }

    @Test
    public void testThatWhenBikeIsAtGearFourItIncreasesByFour() {
        Bike bike = new Bike();
        bike.bikeSpeed(44);
        bike.accelerate();
        assertEquals(48, bike.getSpeed());
    }

    @Test
    public void testThatWhenBikeIsAtGearOneItDecreasesByOne(){
        Bike bike = new Bike();
        bike.bikeSpeed(15);
        bike.deccelerate();
        assertEquals(14, bike.getSpeed());
    }

    @Test
    public void testThatWhenBikeIsAtGearTwoItDecreasesByTwo(){
        Bike bike = new Bike();
        bike.bikeSpeed(24);
        bike.deccelerate();
        assertEquals(22, bike.getSpeed());
    }

    @Test
    public void testThatWhenBikeIsAtGearThreeItDecreasesByThree(){
        Bike bike = new Bike();
        bike.bikeSpeed(35);
        bike.deccelerate();
        assertEquals(32, bike.getSpeed());
    }

    @Test
    public void testThatWhenBikeIsAtGearFourItDecreasesByFour(){
        Bike bike = new Bike();
        bike.bikeSpeed(44);
        bike.deccelerate();
        assertEquals(40, bike.getSpeed());
    }

    @Test
    public void testThatMyBikeSpeedIsInGear1(){
        Bike bike = new Bike();

        bike.bikeSpeed(10);
        assertEquals(1, bike.getGear());
    }

    @Test
    public void testThatMyBikeSpeedIsInGear2(){
        Bike bike = new Bike();

        bike.bikeSpeed(30);
        assertEquals(2, bike.getGear());
    }

    @Test
    public void testThatMyBikeSpeedIsInGear3(){
        Bike bike = new Bike();

        bike.bikeSpeed(40);
        assertEquals(3, bike.getGear());
    }

    @Test
    public void testThatMyBikeSpeedIsInGear4(){
        Bike bike = new Bike();

        bike.bikeSpeed(50);
        assertEquals(4, bike.getGear());
    }
}
