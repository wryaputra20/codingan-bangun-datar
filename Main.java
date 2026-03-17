class BangunDatar {
    double luas() { return 0; }
    double keliling() { return 0; }
}

class BujurSangkar extends BangunDatar {
    double sisi;
    BujurSangkar(double sisi) { this.sisi = sisi; }

    double luas() { return sisi * sisi; }
    double keliling() { return 4 * sisi; }
}

class PersegiPanjang extends BangunDatar {
    double p, l;
    PersegiPanjang(double p, double l) {
        this.p = p; this.l = l;
    }

    double luas() { return p * l; }
    double keliling() { return 2 * (p + l); }
}

class Segitiga extends BangunDatar {
    double a, t, s1, s2, s3;
    Segitiga(double a, double t, double s1, double s2, double s3) {
        this.a = a; this.t = t;
        this.s1 = s1; this.s2 = s2; this.s3 = s3;
    }

    double luas() { return 0.5 * a * t; }
    double keliling() { return s1 + s2 + s3; }
}

public class Main {
    public static void main(String[] args) {

        BujurSangkar bs = new BujurSangkar(4);
        PersegiPanjang pp = new PersegiPanjang(5, 3);
        Segitiga sg = new Segitiga(6, 4, 3, 4, 5);

        System.out.println("=== Bujur Sangkar ===");
        System.out.println("Luas: " + bs.luas());
        System.out.println("Keliling: " + bs.keliling());

        System.out.println("\n=== Persegi Panjang ===");
        System.out.println("Luas: " + pp.luas());
        System.out.println("Keliling: " + pp.keliling());

        System.out.println("\n=== Segitiga ===");
        System.out.println("Luas: " + sg.luas());
        System.out.println("Keliling: " + sg.keliling());
    }
}