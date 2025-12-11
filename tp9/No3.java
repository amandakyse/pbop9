package tp9;
class Kubus {
    private double sisi;

    public void setSisi(double s) {
        this.sisi = s;
    }

    public double hitungVolume() {
        return sisi * sisi * sisi;
    }
}

public class No3 {
    public static void main(String[] args) {
        Kubus k = new Kubus();
        k.setSisi(4); 
        System.out.println("Volume Kubus: " + k.hitungVolume());
    }
}