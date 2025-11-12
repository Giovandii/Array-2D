import java.util.Scanner;
public class BioskowithScanner14 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int baris=0, kolom =0;
        String nama, next;
        String[][] Penonton = new String[4][2];

    while (true) {
    System.out.print("Masukan Nama: ");
    nama = sc.nextLine();

    // loop untuk memastikan kursi kosong
    while (true) {
        System.out.print("Masukan Baris: ");
        baris = sc.nextInt();
        System.out.print("Masukan Kolom: ");
        kolom = sc.nextInt();
        sc.nextLine(); // bersihkan enter

        // cek apakah indeks valid
        if (baris < 1 || baris > Penonton.length || kolom < 1 || kolom > Penonton[0].length) {
            System.out.println("Nomor baris/kolom tidak tersedia. Coba lagi!");
            continue; // kembali ke input baris & kolom
        }

        // cek apakah kursi sudah ditempati
        if (Penonton[baris - 1][kolom - 1] != null) {
            System.out.println("Kursi ini sudah ditempati oleh: " + Penonton[baris - 1][kolom - 1]);
            System.out.println("Silakan pilih kursi lain!");
        } else {
            // jika kursi kosong
            Penonton[baris - 1][kolom - 1] = nama;
            System.out.println("Data tersimpan di posisi [" + baris + "][" + kolom + "]");
            break; // keluar dari loop baris/kolom
        }
    }

    System.out.print("Apakah ingin menambah penonton lagi (y/n)? ");
    next = sc.nextLine();
    if (next.equalsIgnoreCase("n")) {
        break;
    }
}

        

       for (int i = 0; i < Penonton.length; i++) {
                for (int j = 0; j < Penonton[i].length; j++) {
                    if (Penonton[i][j] == null) {
                        System.out.print("[ *** ] "); // kursi kosong
                    } else {
                        System.out.print("[ " + Penonton[i][j] + " ] ");
                    }
                }
                System.out.println();
        }
        sc.close();
        }
    }

