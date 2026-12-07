
package org.example;

import java.util.HashMap;
import java.util.Map;

public class Kamus {

    private HashMap<String, String> dataKamus;

    public Kamus() {
        dataKamus = new HashMap<>();

        // A
        dataKamus.put("apple", "Apel");
        dataKamus.put("air", "Udara");
        dataKamus.put("animal", "Hewan");
        dataKamus.put("answer", "Jawaban");
        dataKamus.put("angry", "Marah");
        dataKamus.put("ant", "Semut");
        dataKamus.put("afternoon", "Sore");
        dataKamus.put("always", "Selalu");
        dataKamus.put("about", "Tentang");
        dataKamus.put("above", "Di atas");

        // B
        dataKamus.put("book", "Buku");
        dataKamus.put("beautiful", "Cantik");
        dataKamus.put("boy", "Anak laki-laki");
        dataKamus.put("baby", "Bayi");
        dataKamus.put("bird", "Burung");
        dataKamus.put("blue", "Biru");
        dataKamus.put("black", "Hitam");
        dataKamus.put("bread", "Roti");
        dataKamus.put("brother", "Saudara laki-laki");
        dataKamus.put("buy", "Membeli");

        // C
        dataKamus.put("cat", "Kucing");
        dataKamus.put("car", "Mobil");
        dataKamus.put("computer", "Komputer");
        dataKamus.put("city", "Kota");
        dataKamus.put("cold", "Dingin");
        dataKamus.put("clean", "Bersih");
        dataKamus.put("come", "Datang");
        dataKamus.put("cook", "Memasak");
        dataKamus.put("chair", "Kursi");
        dataKamus.put("child", "Anak");

        // D
        dataKamus.put("dog", "Anjing");
        dataKamus.put("door", "Pintu");
        dataKamus.put("day", "Hari");
        dataKamus.put("dance", "Menari");
        dataKamus.put("dark", "Gelap");
        dataKamus.put("dream", "Mimpi");
        dataKamus.put("drink", "Minum");
        dataKamus.put("doctor", "Dokter");
        dataKamus.put("drive", "Mengemudi");
        dataKamus.put("difficult", "Sulit");

        // E
        dataKamus.put("eat", "Makan");
        dataKamus.put("easy", "Mudah");
        dataKamus.put("elephant", "Gajah");
        dataKamus.put("egg", "Telur");
        dataKamus.put("eye", "Mata");
        dataKamus.put("early", "Awal");
        dataKamus.put("earth", "Bumi");
        dataKamus.put("enjoy", "Menikmati");
        dataKamus.put("evening", "Malam");
        dataKamus.put("energy", "Energi");

        // F
        dataKamus.put("family", "Keluarga");
        dataKamus.put("friend", "Teman");
        dataKamus.put("food", "Makanan");
        dataKamus.put("flower", "Bunga");
        dataKamus.put("fish", "Ikan");
        dataKamus.put("father", "Ayah");
        dataKamus.put("fast", "Cepat");
        dataKamus.put("feel", "Merasakan");
        dataKamus.put("fire", "Api");
        dataKamus.put("funny", "Lucu");

        // G
        dataKamus.put("good", "Baik");
        dataKamus.put("girl", "Anak perempuan");
        dataKamus.put("green", "Hijau");
        dataKamus.put("game", "Permainan");
        dataKamus.put("garden", "Taman");
        dataKamus.put("go", "Pergi");
        dataKamus.put("give", "Memberi");
        dataKamus.put("great", "Hebat");
        dataKamus.put("gold", "Emas");
        dataKamus.put("glass", "Gelas");

        // H
        dataKamus.put("house", "Rumah");
        dataKamus.put("happy", "Bahagia");
        dataKamus.put("hello", "Halo");
        dataKamus.put("help", "Membantu");
        dataKamus.put("hand", "Tangan");
        dataKamus.put("heart", "Hati");
        dataKamus.put("hot", "Panas");
        dataKamus.put("horse", "Kuda");
        dataKamus.put("hospital", "Rumah sakit");
        dataKamus.put("hungry", "Lapar");

        // I
        dataKamus.put("ice", "Es");
        dataKamus.put("idea", "Ide");
        dataKamus.put("important", "Penting");
        dataKamus.put("inside", "Di dalam");
        dataKamus.put("island", "Pulau");
        dataKamus.put("interesting", "Menarik");
        dataKamus.put("internet", "Internet");
        dataKamus.put("invite", "Mengundang");
        dataKamus.put("iron", "Besi");
        dataKamus.put("ill", "Sakit");

        // J
        dataKamus.put("job", "Pekerjaan");
        dataKamus.put("jump", "Melompat");
        dataKamus.put("juice", "Jus");
        dataKamus.put("jacket", "Jaket");
        dataKamus.put("journey", "Perjalanan");
        dataKamus.put("jungle", "Hutan");
        dataKamus.put("January", "Januari");
        dataKamus.put("join", "Bergabung");
        dataKamus.put("joke", "Lelucon");
        dataKamus.put("judge", "Hakim");

        // K
        dataKamus.put("key", "Kunci");
        dataKamus.put("kind", "Baik hati");
        dataKamus.put("king", "Raja");
        dataKamus.put("kitchen", "Dapur");
        dataKamus.put("knowledge", "Pengetahuan");
        dataKamus.put("keep", "Menyimpan");
        dataKamus.put("know", "Mengetahui");
        dataKamus.put("knee", "Lutut");
        dataKamus.put("knife", "Pisau");
        dataKamus.put("kite", "Layang-layang");

        // L
        dataKamus.put("love", "Cinta");
        dataKamus.put("learn", "Belajar");
        dataKamus.put("language", "Bahasa");
        dataKamus.put("light", "Cahaya");
        dataKamus.put("long", "Panjang");
        dataKamus.put("little", "Kecil");
        dataKamus.put("listen", "Mendengarkan");
        dataKamus.put("laugh", "Tertawa");
        dataKamus.put("library", "Perpustakaan");
        dataKamus.put("lunch", "Makan siang");
    }

    // English ke Indonesia
    public String cariKata(String kata) {
        return dataKamus.get(kata.toLowerCase().trim());
    }

    // Indonesia ke English
    public String cariIndonesia(String kata) {

        kata = kata.trim();

        for (Map.Entry<String, String> entry : dataKamus.entrySet()) {

            if (entry.getValue().equalsIgnoreCase(kata)) {
                return entry.getKey();
            }
        }

        return null;
    }

    public int jumlahKata() {
        return dataKamus.size();
    }
}
