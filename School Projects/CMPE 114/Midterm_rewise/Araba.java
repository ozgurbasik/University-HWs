package Midterm_rewise;

public class Araba {
    private int kapilar,tekerlekler;

    public String getRenk() {
        return renk;
    }

    public int getKapilar() {
        return kapilar;
    }

    public String getMotor() {
        return motor;
    }

    public void setKapilar(int kapilar) {
        this.kapilar = kapilar;
    }

    public int getTekerlekler() {
        return tekerlekler;
    }

    public void setTekerlekler(int tekerlekler) {
        this.tekerlekler = tekerlekler;
    }

    public void setRenk(String renk) {
        this.renk = renk;
    }

    private String renk , motor, model;

    public void setModel(String model) {
        this.model = model;
    }

    public String getModel() {
        return model;
    }
}
