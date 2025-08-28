public class Proyektor {
    public static void main(String[] args) {
        
        String merk, merk2, merk3, merk4, merk5, merk6, merk7, merk8, merk9, merk10;
        String warna, warna2, warna3, warna4, warna5, warna6, warna7, warna8, warna9, warna10;
        int kecerahan, kecerahan2, kecerahan3, kecerahan4, kecerahan5, kecerahan6, kecerahan7, kecerahan8, kecerahan9, kecerahan10;

        merk = "Epson";
        warna = "Putih";
        kecerahan = 4000;

        merk2 = "BenQ";
        warna2 = "Hitam";
        kecerahan2 = 3500;

        merk3 = "Sony";
        warna3 = "Abu-abu";
        kecerahan3 = 3000;

        merk4 = "Acer";
        warna4 = "Silver";
        kecerahan4 = 2500;

        merk5 = "ViewSonic";
        warna5 = "Merah";
        kecerahan5 = 2000;

        merk6 = "Optoma";
        warna6 = "Biru";
        kecerahan6 = 1500;

        merk7 = "LG";
        warna7 = "Kuning";
        kecerahan7 = 1000;

        merk8 = "Samsung";
        warna8 = "Hijau";
        kecerahan8 = 500;

        merk9 = "Panasonic";
        warna9 = "Coklat";
        kecerahan9 = 250;

        merk10 = "Sharp";
        warna10 = "Ungu";
        kecerahan10 = 100;

        kecerahan = tambahKecerahan(kecerahan, 500);
        kecerahan = kurangKecerahan(kecerahan, 1000);
        kecerahan2 = tambahKecerahan(kecerahan2, 500);
        kecerahan2 = kurangKecerahan(kecerahan2, 1000);
        kecerahan3 = tambahKecerahan(kecerahan3, 500);
        kecerahan3 = kurangKecerahan(kecerahan3, 1000);
        kecerahan4 = tambahKecerahan(kecerahan4, 500);
        kecerahan4 = kurangKecerahan(kecerahan4, 1000);
        kecerahan5 = tambahKecerahan(kecerahan5, 500);
        kecerahan5 = kurangKecerahan(kecerahan5, 1000);
        kecerahan6 = tambahKecerahan(kecerahan6, 500);
        kecerahan6 = kurangKecerahan(kecerahan6, 1000);
        kecerahan7 = tambahKecerahan(kecerahan7, 500);
        kecerahan7 = kurangKecerahan(kecerahan7, 1000);
        kecerahan8 = tambahKecerahan(kecerahan8, 500);
        kecerahan8 = kurangKecerahan(kecerahan8, 1000);
        kecerahan9 = tambahKecerahan(kecerahan9, 500);
        kecerahan9 = kurangKecerahan(kecerahan9, 1000);
        kecerahan10 = tambahKecerahan(kecerahan10, 500);
        kecerahan10 = kurangKecerahan(kecerahan10, 1000);

        System.out.println("Merk Proyektor : " + merk);
        System.out.println("Warna Proyektor : " + warna);
        System.out.println("Kecerahan Proyektor : " + kecerahan);

        System.out.println("Merk Proyektor : " + merk2);
        System.out.println("Warna Proyektor : " + warna2);
        System.out.println("Kecerahan Proyektor : " + kecerahan2);

        System.out.println("Merk Proyektor : " + merk3);
        System.out.println("Warna Proyektor : " + warna3);
        System.out.println("Kecerahan Proyektor : " + kecerahan3);

        System.out.println("Merk Proyektor : " + merk4);
        System.out.println("Warna Proyektor : " + warna4);
        System.out.println("Kecerahan Proyektor : " + kecerahan4);

        System.out.println("Merk Proyektor : " + merk5);
        System.out.println("Warna Proyektor : " + warna5);
        System.out.println("Kecerahan Proyektor : " + kecerahan5);

        System.out.println("Merk Proyektor : " + merk6);
        System.out.println("Warna Proyektor : " + warna6);
        System.out.println("Kecerahan Proyektor : " + kecerahan6);

        System.out.println("Merk Proyektor : " + merk7);
        System.out.println("Warna Proyektor : " + warna7);
        System.out.println("Kecerahan Proyektor : " + kecerahan7);

        System.out.println("Merk Proyektor : " + merk8);
        System.out.println("Warna Proyektor : " + warna8);
        System.out.println("Kecerahan Proyektor : " + kecerahan8);

        System.out.println("Merk Proyektor : " + merk9);
        System.out.println("Warna Proyektor : " + warna9);
        System.out.println("Kecerahan Proyektor : " + kecerahan9);

        System.out.println("Merk Proyektor : " + merk10);
        System.out.println("Warna Proyektor : " + warna10);
        System.out.println("Kecerahan Proyektor : " + kecerahan10);
    }

    public static int tambahKecerahan(int kecerahan, int increment) {
        kecerahan += increment;
        return kecerahan;

    }
    public static int kurangKecerahan(int kecerahan, int decrement) {
        kecerahan -= decrement;
        return kecerahan;
    }
}