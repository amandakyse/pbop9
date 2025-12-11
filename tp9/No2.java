package tp9;
class Segitiga {
    protected double alas;
    protected double tinggi;

    public void setAtribut(double a, double t) {
        this.alas = a;
        this.tinggi = t;
    }

    public double hitungLuas() {
        return 0.5 * alas * tinggi;
    }
}

public class No2 {
    public static void main(String[] args) {
        Segitiga s = new Segitiga();
        s.setAtribut(10, 5); 
        System.out.println("Luas Segitiga: " + s.hitungLuas());
    }
}