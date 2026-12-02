public class Television {
    private boolean powerState;
    private int volume;
    private int minVolume = 0;
    private int maxVolume = 100;
    private boolean soundState;
    private int channel = 1;
    private int brightness;



    public void turnOn(){
        powerState = true;
    }

    public void turnOff(){
        powerState = false;
    }

    public boolean getState(){
        return powerState;
    }

    public void setVolume(int volume){
        this.volume = volume;
    }

    public void increaseVolume(){
        if(volume < maxVolume) {
            volume++;
        }
        else {
            throw new IllegalArgumentException("Cant go beyond 100");
        }
    }

    public void decreaseVolume(){
        if(volume > minVolume) {
            volume--;
        }
        else {
            throw new IllegalArgumentException("Cant go below 1");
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

    public void changeChannel(int newChannel){
        if(newChannel > 0 && newChannel <= 100) {
            this.channel = newChannel;
        }
        else{
            throw new IllegalArgumentException("Invalid-Channel");
        }
    }

    public int getChannel(){
        return channel;
    }

    public void increaseBrightness(){
        if(brightness < 5) {
            brightness++;
        }
        else {
            throw new IllegalArgumentException("Can't go above 5");
        }
    }

    public void decreaseBrightness(){
        if(brightness > 0) {
            brightness--;
        }
        else {
            throw new IllegalArgumentException("Can't go below 0");
        }
    }

    public int getBrightness(){
        return brightness;
    }
}
