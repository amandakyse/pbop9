package tp9;
class Produk {
    String judul;
    String penulis;

    public Produk(String judul, String penulis) {
        this.judul = judul;
        this.penulis = penulis;
    }

    public void getInfoProduk() {
        System.out.println("Judul: " + judul);
        System.out.println("Penulis: " + penulis);
    }
}

class Komik extends Produk {
    int jumlahHalaman;
    public Komik(int jumlahHalaman, String judul, String penulis) {
        super(judul, penulis); 
        this.jumlahHalaman = jumlahHalaman;
    }

    @Override
    public void getInfoProduk() {
        super.getInfoProduk(); 
        System.out.println("Jumlah Halaman: " + jumlahHalaman);
    }
}

class Games extends Produk {
    String waktuMain; 
    public Games(String waktuMain, String judul, String penulis) {
        super(judul, penulis); 
        this.waktuMain = waktuMain;
    }

    @Override
    public void getInfoProduk() {
        super.getInfoProduk(); 
        System.out.println("Waktu Main: " + waktuMain);
    }
}

public class No6 {
    public static void main(String[] args) {
        Komik k = new Komik(500, "One Piece", "Eiichiro Oda");
        Games g = new Games("30 Menit", "Genshin Impact", "Hoyoverse");
        
        System.out.println("--- Detail Komik ---");
        k.getInfoProduk();
        
        System.out.println("\n--- Detail Game ---");
        g.getInfoProduk();
    }
}