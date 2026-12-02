public class Bike {
    private int gear;
    private boolean powerState;
    private int speed;

    public boolean checkPowerState(){
        return powerState;
    }

    public void turnOn() {
       powerState = true;
    }

    public void turnOff() {
        powerState = false;
    }

    public int getSpeed(){
        return speed;
    }

    public void bikeSpeed(int newSpeed){
       this.speed = newSpeed;
    }

    public short accelerate() {
        if(speed >= 0 && speed <= 20){
            speed = speed + 1;
        } else if(speed >= 21 && speed <= 30) {
            speed = speed + 2;
        } else if(speed >= 31 && speed <= 40) {
            speed = speed + 3;
        } else if(speed >= 41) {
            speed = speed + 4;
        }
        return 0;
    }
    public void deccelerate(){
        if(speed >= 0 && speed <= 20){
            speed = speed - 1;
        } else if(speed >= 21 && speed <= 30) {
            speed = speed - 2;
        } else if(speed >= 31 && speed <= 40) {
            speed = speed - 3;
        } else if(speed >= 41) {
            speed = speed - 4;
        }
    }

    public int getGear(){
        if(speed >= 0 && speed <= 20){
            gear = 1;
        }
        else if(speed >= 21 && speed <= 30){
            gear = 2;
        }
        else if(speed >= 31 && speed <= 40){
            gear = 3;
        }
        else{
            gear = 4;
        }
        return gear;
    }

}





