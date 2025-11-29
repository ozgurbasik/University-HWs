package Final_rewise;
public class Main {
    public static void main(String[] args) throws Exception {
        
    
    //Akademisyen a = new Akademisyen("Ahmet", "a@gmail.com", "0555000000", "CENG", "Hoca", "CENG101");
    
    OgretimUyesi o = new OgretimUyesi("Mehmet", "m@gmail.com", "000", "CENG", "Hoca", "CENG102", "Yar.Doç.");
   
    Memurlar m = new Memurlar("Veli", "v@gmail.com", "000", "BilgiIslem", "Tam Zamanli");
    
    o.derseGir(10);
    
    Calisan c = new Akademisyen("Ahmet", "a@gmail.com", "0555000000", "CENG", "Hoca", "CENG101");
    //Calisan [] girisListesi = {a,o,m};
    //Calisan.listele(girisListesi);
 }
}
