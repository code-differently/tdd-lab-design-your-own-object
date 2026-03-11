package object.fredainsworth;

public class Radio {
    private int serialNum;
    private double frequency;
    private String activationPhrase;
    private boolean poweredOn;
    private boolean isListening;

    public Radio(int serialNum, double frequency, String activationPhrase, boolean poweredOn, boolean isListening) {
        this.serialNum = serialNum;
        this.frequency = frequency;
        this.activationPhrase = activationPhrase;
        this.poweredOn = poweredOn;
        this.isListening = isListening;
    }

    public int getSerialNum() {
        return serialNum;
    }

    public void setSerialNum(int serialNum) {
        if (serialNum==0){
            throw new IllegalArgumentException("serial number cannot be 0");
        }
        this.serialNum = serialNum;
    }

    public double getFrequency() {
        return frequency;
    }

    public void setFrequency(double frequency) {
        this.frequency = frequency;
    }

    public boolean isListening() {
        return isListening;
    }

    public void setListening(boolean listening) {
        isListening = listening;
    }

    public boolean isPoweredOn() {
        return poweredOn;
    }

    public void setPoweredOn(boolean poweredOn) {
        this.poweredOn = poweredOn;
    }

    public String getActivationPhrase() {
        return activationPhrase;
    }

    public void setActivationPhrase(String activationPhrase) {
        this.activationPhrase = activationPhrase;
    }

    public void setCustomPhrase(String customPhrase){
        System.out.println("Custom activation phrase has been updated to: "+ customPhrase);
        setActivationPhrase(customPhrase);
    }
    public void activelyListen(String activationPhrase){
        if (activationPhrase.equals(this.getActivationPhrase())){
            setListening(true);
        }





    }
}
