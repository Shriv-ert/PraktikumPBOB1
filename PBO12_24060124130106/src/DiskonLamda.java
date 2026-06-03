// Nama : Shofwan Fikrul Huda
// NIM : 24060124130106
// Tanggal : 03 Juni 2026
// Deskripsi:
interface IDiskon {
    public double getDiskon(double harga);    
}

public class DiskonLamda {
    public static void main(String[] args) throws Exception {
        // tanpa lambda
        IDiskon diskonMerdeka = new IDiskon() {
            @Override
            public double getDiskon(double harga) {
                return harga * 0.5;
            }
        };

        // dengan lambda
        IDiskon diskonLebaran = (harga) -> harga * 0.9;

        // dengan lamda dengan blok statment
        IDiskon diskonBiasa = (harga) -> {
            return harga * 0.95;
        };
        System.out.println("Diskon Merdeka: " + diskonMerdeka.getDiskon(100000));
        System.out.println("Diskon Lebaran: " + diskonLebaran.getDiskon(100000));
        System.out.println("Diskon Biasa: " + diskonBiasa.getDiskon(100000));
    }
}
