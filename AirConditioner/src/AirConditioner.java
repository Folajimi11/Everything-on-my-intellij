public class AirConditioner {

    private boolean acState;
    private int highTemp = 30;
    private int lowTemp = 16;

    public void turnOff(){
        if(acState == true){
            acState = false;
        }
    }
    public boolean isOff(){
        return acState;
    }

    public void turnOn(){
        if(acState == false){
            acState = true;
        }
    }

    public boolean isOn(){
        return acState;
    }

    public int decreaseTemp(){
        if(highTemp > lowTemp){
            return highTemp -= 1;
        }
        return 0;
    }

    public int increaseTemp(){
        if(lowTemp <= highTemp){
            return lowTemp += 1;
        }
        return 0;
    }

    public int beyond30(){
        if(increaseTemp() < highTemp){
            return highTemp;
        }
        return 0;
    }

    public int below16(){
        if(decreaseTemp() > lowTemp){
            return lowTemp;
        }
        return 0;
    }
}