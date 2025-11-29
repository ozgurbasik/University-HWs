package Final_rewise;
public  class Akademisyen extends Calisan{
    
    String bolum,gorevler;
    protected String ders;
    
    public Akademisyen(String adSoyad,String eposta,String telefon,String bolum, String gorevler, String ders){
        super(adSoyad,eposta,telefon);
        this.bolum=bolum;
        this.gorevler=gorevler;
        this.ders=ders;
    }

    public String giris(){
        return super.giris() + " A kapisindan.";
    }
    
    public  void derseGir(int dersSaati){

    }

    public String getBolum(){
        return bolum;
    }

    public void setBolum(String bolum){
        this.bolum = bolum;
    }

    public String getGorevler(){
        return gorevler;
    }

    public void setGorevler(String gorevler){
        this.gorevler = gorevler;
    }

    public String getDers(){
        return ders;
    }

    public void setDers(String ders){
        this.ders = ders;
    }

}