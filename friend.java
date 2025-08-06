// object class --> tidak butuh main method
public class friend {
    //property class
    String nama;
    String kelas;
    String hobi;
    int umur;
    
    // constructor
    public friend(String n, String k, String h, int u){
        nama = n;
        kelas = k;
        hobi = h;
        umur = u;
    }

    //method untuk menampilkan data
    public void print(){
        System.out.println(nama);
        System.out.println(kelas);
        System.out.println(hobi);
        System.out.println(umur+" tahun ");
    }
}
