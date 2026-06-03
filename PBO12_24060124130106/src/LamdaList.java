import java.util.ArrayList;
import java.util.Map;

public class LamdaList {
    public static void main(String[] args) {
        ArrayList<Mahasiswa> listMhs = new ArrayList<>();
        listMhs.add(new Mahasiswa("Adi", "2430"));
        listMhs.add(new Mahasiswa("Budi", "2431"));
        listMhs.add(new Mahasiswa("Cici", "2432"));

        // lamda ambil nama
        listMhs.forEach(mhs -> System.out.println(mhs.getNama()));

        Map<String, String> mapMhs = new java.util.HashMap<>();
        mapMhs.put("2430", "Adi");
        mapMhs.put("2431", "Budi");
        mapMhs.put("2432", "Cici");
        // lamda ambil nama berdasarkan nim sebagai key
        mapMhs.forEach((nim, nama) -> System.out.println("NIM: " + nim + ", Nama: " + nama));
    }
}