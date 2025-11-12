import java.util.Scanner;

public class SIAKAD14{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("");
        System.out.print("Masukan Banyak mahasiswa\t: ");
        int n = sc.nextInt();
        System.out.print("masukan Banyak mata kuliah\t: ");
        int h = sc.nextInt();
        int nilai[][] = new int[n][h] ;
        System.out.println("");

        for (int i =0; i<nilai.length; i++){
            System.out.println("Mahasiswa ke-"+(i+1));
            double totalPersiswa = 0;

            for(int j =0; j<nilai[i].length; j++){
                System.out.print("Nilai mata kuliah-"+(j+1)+"\t: ");
                nilai[i][j] =sc.nextInt();
                totalPersiswa+=nilai[i][j];
            }
            System.out.printf("Nilai rata rata %.2f", totalPersiswa/3);
            System.out.println("");
        }
        System.out.println("=============================");
        System.out.println("Rata rata Nilai setiap mata kuliah: ");

        for(int i=0; i<n ;i++){
            double totalPermatkul = 0;

            for (int j=0; j<h; j++){
                totalPermatkul+= nilai[i][j];
            }
            System.out.println("Mata Kuliah "+(i+1)+": "+ totalPermatkul/4);
        }
        System.out.println("");
        sc.nextLine();
        sc.close();
    }
    
}